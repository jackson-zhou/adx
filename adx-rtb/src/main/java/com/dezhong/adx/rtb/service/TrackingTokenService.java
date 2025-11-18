package com.dezhong.adx.rtb.service;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.lang.Assert;
import com.dezhong.adx.rtb.config.properties.TrackingProxyProperties;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.PostConstruct;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Build encrypted tracking tokens and resolve them on callback.
 *
 * @author jackson
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class TrackingTokenService {

    private static final String AES_ALGORITHM = "AES";
    private static final String CIPHER_ALGORITHM = "AES/GCM/NoPadding";
    private static final int GCM_TAG_LENGTH = 128;
    private static final int IV_LENGTH = 12;

    private final SecureRandom secureRandom = new SecureRandom();
    private final TrackingProxyProperties properties;

    private SecretKey secretKey;

    /**
     * Error fallback URL in case token validation fails.
     * Defaults to baseUrl if not provided.
     */
    private String fallbackUrl;

    @PostConstruct
    public void init() {
        Assert.isTrue(StringUtils.hasText(properties.getSecret()), "adx.tracking-proxy.secret must be configured");
        byte[] secretBytes = Base64.decode(properties.getSecret());
        Assert.isTrue(secretBytes.length == 16 || secretBytes.length == 24 || secretBytes.length == 32,
                "tracking proxy secret length must be 16/24/32 bytes");
        this.secretKey = new SecretKeySpec(secretBytes, AES_ALGORITHM);

        if (properties.getTtlSeconds() == null || properties.getTtlSeconds() <= 0) {
            properties.setTtlSeconds(7200L);
        }
        if (!StringUtils.hasText(properties.getBaseUrl())) {
            throw new IllegalArgumentException("adx.tracking-proxy.base-url must be configured");
        }
        this.fallbackUrl = properties.getFallbackUrl();
        if (!StringUtils.hasText(this.fallbackUrl)) {
            this.fallbackUrl = properties.getBaseUrl();
        }
    }

    /**
     * Build proxy URLs that hide the original DSP tracking address.
     */
    public List<String> buildProxyUrls(TrackingTokenContext context) {
        if (context == null || context.getUrls() == null) {
            return new ArrayList<>();
        }
        List<String> proxyUrls = new ArrayList<>(context.getUrls().size());
        int index = 0;
        for (String url : context.getUrls()) {
            if (!StringUtils.hasText(url)) {
                index++;
                continue;
            }
            TrackingTokenPayload payload = TrackingTokenPayload.builder()
                    .requestId(context.getRequestId())
                    .bidId(context.getBidId())
                    .impId(context.getImpId())
                    .event(context.getEvent() != null ? context.getEvent().getKey() : null)
                    .seq(index)
                    .dspUrl(url)
                    .timestamp(Instant.now().toEpochMilli())
                    .build();
            String token = encrypt(payload);
            String proxyUrl = appendToken(token);
            proxyUrls.add(proxyUrl);
            index++;
        }
        return proxyUrls;
    }

    /**
     * Decode token into payload and validate TTL.
     */
    public TrackingTokenPayload decode(String token) {
        TrackingTokenPayload payload = decrypt(token);
        long ttlMillis = properties.getTtlSeconds() * 1000L;
        long now = Instant.now().toEpochMilli();
        if (payload.getTimestamp() == null || now - payload.getTimestamp() > ttlMillis) {
            throw new IllegalStateException("tracking token expired");
        }
        return payload;
    }

    public String getFallbackUrl() {
        return fallbackUrl;
    }

    private String appendToken(String token) {
        String baseUrl = properties.getBaseUrl();
        String separator = baseUrl.contains("?") ? "&" : "?";
        try {
            return baseUrl + separator + "token=" + URLEncoder.encode(token, StandardCharsets.UTF_8.name());
        } catch (Exception e) {
            throw new IllegalStateException("encode tracking token failed", e);
        }
    }

    private String encrypt(TrackingTokenPayload payload) {
        try {
            byte[] iv = new byte[IV_LENGTH];
            secureRandom.nextBytes(iv);
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));
            byte[] plain = payload.toJson().getBytes(StandardCharsets.UTF_8);
            byte[] encrypted = cipher.doFinal(plain);
            byte[] tokenBytes = new byte[1 + IV_LENGTH + encrypted.length];
            tokenBytes[0] = 1; // version
            System.arraycopy(iv, 0, tokenBytes, 1, IV_LENGTH);
            System.arraycopy(encrypted, 0, tokenBytes, 1 + IV_LENGTH, encrypted.length);
            return Base64.encode(tokenBytes);
        } catch (Exception e) {
            throw new IllegalStateException("encrypt tracking token failed", e);
        }
    }

    private TrackingTokenPayload decrypt(String token) {
        try {
            byte[] tokenBytes = Base64.decode(token);
            if (tokenBytes.length <= 1 + IV_LENGTH) {
                throw new IllegalStateException("invalid tracking token");
            }
            byte version = tokenBytes[0];
            if (version != 1) {
                throw new IllegalStateException("unsupported token version");
            }
            byte[] iv = new byte[IV_LENGTH];
            System.arraycopy(tokenBytes, 1, iv, 0, IV_LENGTH);
            byte[] ciphertext = new byte[tokenBytes.length - 1 - IV_LENGTH];
            System.arraycopy(tokenBytes, 1 + IV_LENGTH, ciphertext, 0, ciphertext.length);
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));
            byte[] plain = cipher.doFinal(ciphertext);
            return TrackingTokenPayload.fromJson(new String(plain, StandardCharsets.UTF_8));
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException("invalid tracking token", e);
        }
    }

    /**
     * Payload context used when building proxy URLs.
     */
    @Data
    @Builder
    public static class TrackingTokenContext {
        private EventTypeEnum event;
        private List<String> urls;
        private String requestId;
        private String impId;
        private String bidId;
    }

    @Data
    @Builder
    public static class TrackingTokenPayload {
        private String requestId;
        private String impId;
        private String bidId;
        private String event;
        private Integer seq;
        private String dspUrl;
        private Long timestamp;

        public String toJson() {
            StringBuilder builder = new StringBuilder();
            builder.append('{');
            append(builder, "requestId", requestId);
            append(builder, "impId", impId);
            append(builder, "bidId", bidId);
            append(builder, "event", event);
            append(builder, "seq", seq);
            append(builder, "dspUrl", dspUrl);
            append(builder, "ts", timestamp);
            if (builder.charAt(builder.length() - 1) == ',') {
                builder.deleteCharAt(builder.length() - 1);
            }
            builder.append('}');
            return builder.toString();
        }

        private static void append(StringBuilder builder, String key, Object value) {
            if (value == null) {
                return;
            }
            builder.append('"').append(key).append('"').append(':');
            if (value instanceof Number) {
                builder.append(value);
            } else {
                builder.append('"').append(escape(value.toString())).append('"');
            }
            builder.append(',');
        }

        private static String escape(String value) {
            return value.replace("\\", "\\\\").replace("\"", "\\\"");
        }

        public static TrackingTokenPayload fromJson(String json) {
            PayloadJsonParser parser = new PayloadJsonParser(json);
            TrackingTokenPayloadBuilder builder = TrackingTokenPayload.builder();
            builder.requestId(parser.getString("requestId"));
            builder.impId(parser.getString("impId"));
            builder.bidId(parser.getString("bidId"));
            builder.event(parser.getString("event"));
            builder.seq(parser.getInt("seq"));
            builder.dspUrl(parser.getString("dspUrl"));
            builder.timestamp(parser.getLong("ts"));
            return builder.build();
        }
    }

    /**
     * Simple JSON parser tailored for token payload.
     */
    private static class PayloadJsonParser {
        private final String json;

        PayloadJsonParser(String json) {
            this.json = json;
        }

        String getString(String key) {
            String pattern = "\"" + key + "\":\"";
            int start = json.indexOf(pattern);
            if (start < 0) {
                return null;
            }
            start += pattern.length();
            StringBuilder result = new StringBuilder();
            for (int i = start; i < json.length(); i++) {
                char c = json.charAt(i);
                if (c == '\\') {
                    if (i + 1 < json.length()) {
                        char next = json.charAt(i + 1);
                        result.append(next);
                        i++;
                    }
                } else if (c == '"') {
                    break;
                } else {
                    result.append(c);
                }
            }
            return result.toString();
        }

        Integer getInt(String key) {
            Long value = getNumber(key);
            return value == null ? null : value.intValue();
            }

        Long getLong(String key) {
            return getNumber(key);
        }

        private Long getNumber(String key) {
            String pattern = "\"" + key + "\":";
            int start = json.indexOf(pattern);
            if (start < 0) {
                return null;
            }
            start += pattern.length();
            int end = start;
            while (end < json.length()) {
                char c = json.charAt(end);
                if (c == ',' || c == '}') {
                    break;
                }
                end++;
            }
            if (end <= start) {
                return null;
            }
            String number = json.substring(start, end);
            try {
                return Long.parseLong(number);
            } catch (NumberFormatException e) {
                return null;
            }
        }
    }
}

