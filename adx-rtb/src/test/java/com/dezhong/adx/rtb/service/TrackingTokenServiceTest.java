package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.config.properties.TrackingProxyProperties;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.service.TrackingTokenService.TrackingTokenContext;
import com.dezhong.adx.rtb.service.TrackingTokenService.TrackingTokenPayload;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TrackingTokenServiceTest {

    private TrackingTokenService service;
    private TrackingProxyProperties properties;

    @BeforeEach
    void setUp() {
        properties = new TrackingProxyProperties();
        properties.setBaseUrl("https://adx.example.com/trk/proxy");
        properties.setSecret("UHJveHlTZWNyZXRLZXkwMQ==");
        properties.setTtlSeconds(7200L);
        properties.setFallbackUrl("https://adx.example.com/trk/error");
        service = new TrackingTokenService(properties);
        service.init();
    }

    @Test
    void shouldEncodeAndDecodePayload() throws Exception {
        TrackingTokenContext context = TrackingTokenContext.builder()
                .event(EventTypeEnum.IMP)
                .urls(Collections.singletonList("https://dsp.example.com/imp?p=__AUCTION_PRICE__"))
                .requestId("req-1")
                .impId("imp-1")
                .bidId("bid-1")
                .build();

        List<String> proxy = service.buildProxyUrls(context);
        assertEquals(1, proxy.size());
        URI uri = URI.create(proxy.get(0));
        String tokenParam = extractToken(uri);

        TrackingTokenPayload payload = service.decode(tokenParam);
        assertEquals("req-1", payload.getRequestId());
        assertEquals("imp-1", payload.getImpId());
        assertEquals("bid-1", payload.getBidId());
        assertEquals("https://dsp.example.com/imp?p=__AUCTION_PRICE__", payload.getDspUrl());
        assertEquals("IMP", payload.getEvent());
        assertNotNull(payload.getTimestamp());
    }

    @Test
    void shouldRejectExpiredToken() throws Exception {
        properties.setTtlSeconds(7200L);
        service.init();

        TrackingTokenContext context = TrackingTokenContext.builder()
                .event(EventTypeEnum.CLICK)
                .urls(Collections.singletonList("https://dsp.example.com/click?x=1"))
                .requestId("req")
                .impId("imp")
                .bidId("bid")
                .build();
        List<String> proxy = service.buildProxyUrls(context);
        String token = extractToken(URI.create(proxy.get(0)));

        properties.setTtlSeconds(0L);
        assertThrows(IllegalStateException.class, () -> service.decode(token));
    }

    private String extractToken(URI uri) throws Exception {
        String query = uri.getRawQuery();
        assertNotNull(query);
        for (String kv : query.split("&")) {
            String[] pair = kv.split("=");
            if (pair.length == 2 && "token".equals(pair[0])) {
                return URLDecoder.decode(pair[1], StandardCharsets.UTF_8.name());
            }
        }
        fail("token not found");
        return null;
    }
}

