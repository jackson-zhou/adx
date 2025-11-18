package com.adx.rtb.domain.track.service;

import com.adx.rtb.config.TrackingProxyProperties;
import com.adx.rtb.constant.enums.EventTypeEnum;
import com.adx.rtb.domain.track.model.TrackingTokenPayload;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/**
 * 追踪Token服务
 * 迁移自旧代码的 TrackingTokenService
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TrackingTokenService {

    private static final String AES_ALGORITHM = "AES";
    private static final String CIPHER_ALGORITHM = "AES/GCM/NoPadding";
    private static final int GCM_TAG_LENGTH = 128;
    private static final int IV_LENGTH = 12;

    private final SecureRandom secureRandom = new SecureRandom();
    private final TrackingProxyProperties properties;
    private final ObjectMapper objectMapper;

    private SecretKey secretKey;
    private String fallbackUrl;

    @PostConstruct
    public void init() {
        if (!StringUtils.hasText(properties.getSecret())) {
            log.warn("adx.tracking-proxy.secret not configured, tracking proxy will be disabled");
            return;
        }
        try {
            byte[] secretBytes = Base64.getDecoder().decode(properties.getSecret());
            if (secretBytes.length != 16 && secretBytes.length != 24 && secretBytes.length != 32) {
                throw new IllegalArgumentException("tracking proxy secret length must be 16/24/32 bytes");
            }
            this.secretKey = new SecretKeySpec(secretBytes, AES_ALGORITHM);

            if (properties.getTtlSeconds() == null || properties.getTtlSeconds() <= 0) {
                properties.setTtlSeconds(7200L);
            }
            if (!StringUtils.hasText(properties.getBaseUrl())) {
                log.warn("adx.tracking-proxy.base-url not configured");
            }
            this.fallbackUrl = properties.getFallbackUrl();
            if (!StringUtils.hasText(this.fallbackUrl)) {
                this.fallbackUrl = properties.getBaseUrl();
            }
        } catch (Exception e) {
            log.error("Failed to initialize tracking token service", e);
        }
    }

    /**
     * 构建代理URL列表
     */
    public List<String> buildProxyUrls(TrackingTokenContext context) {
        if (context == null || context.getUrls() == null || secretKey == null) {
            return new ArrayList<>();
        }
        List<String> proxyUrls = new ArrayList<>(context.getUrls().size());
        int index = 0;
        for (String url : context.getUrls()) {
            if (!StringUtils.hasText(url)) {
                index++;
                continue;
            }
            try {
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
            } catch (Exception e) {
                log.warn("Failed to build proxy URL for index {}: {}", index, e.getMessage());
            }
            index++;
        }
        return proxyUrls;
    }

    /**
     * 解码Token并验证TTL
     */
    public TrackingTokenPayload decode(String token) {
        if (secretKey == null) {
            throw new IllegalStateException("tracking token service not initialized");
        }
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
        if (!StringUtils.hasText(baseUrl)) {
            throw new IllegalStateException("baseUrl not configured");
        }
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
            String json = objectMapper.writeValueAsString(payload);
            byte[] plain = json.getBytes(StandardCharsets.UTF_8);
            byte[] encrypted = cipher.doFinal(plain);
            byte[] tokenBytes = new byte[1 + IV_LENGTH + encrypted.length];
            tokenBytes[0] = 1; // version
            System.arraycopy(iv, 0, tokenBytes, 1, IV_LENGTH);
            System.arraycopy(encrypted, 0, tokenBytes, 1 + IV_LENGTH, encrypted.length);
            return Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
        } catch (Exception e) {
            throw new IllegalStateException("encrypt tracking token failed", e);
        }
    }

    private TrackingTokenPayload decrypt(String token) {
        try {
            byte[] tokenBytes = Base64.getUrlDecoder().decode(token);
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
            String json = new String(plain, StandardCharsets.UTF_8);
            return objectMapper.readValue(json, TrackingTokenPayload.class);
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException("invalid tracking token", e);
        }
    }

    /**
     * 追踪Token上下文
     */
    @lombok.Data
    @lombok.Builder
    public static class TrackingTokenContext {
        private EventTypeEnum event;
        private List<String> urls;
        private String requestId;
        private String impId;
        private String bidId;
    }
}

