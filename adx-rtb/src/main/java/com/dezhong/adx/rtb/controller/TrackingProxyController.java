package com.dezhong.adx.rtb.controller;

import com.dezhong.adx.rtb.service.TrackingTokenService;
import com.dezhong.adx.rtb.service.TrackingTokenService.TrackingTokenPayload;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Proxy DSP tracking requests through ADX to hide upstream endpoints.
 *
 * @author jackson
 */
@RestController
@RequestMapping("/trk")
@RequiredArgsConstructor
@Slf4j
public class TrackingProxyController {

    private static final String TOKEN_PARAM = "token";
    private static final String STATUS_PARAM = "status";
    private static final String DSP_URL_PARAM = "dspUrl";

    private static final String STATUS_EXPIRED = "expired";
    private static final String STATUS_INVALID = "invalid";
    private static final String STATUS_MISSING = "missing";

    private final TrackingTokenService trackingTokenService;

    @GetMapping("/proxy")
    public ResponseEntity<Void> proxy(@RequestParam(value = TOKEN_PARAM, required = false) String token) {
        if (!StringUtils.hasText(token)) {
            return redirectForError("Missing token", STATUS_MISSING);
        }
        try {
            TrackingTokenPayload payload = trackingTokenService.decode(token);
            String dspUrl = payload.getDspUrl();
            if (dspUrl == null) {
                return redirectForError("Empty dsp url", STATUS_INVALID);
            }
            URI redirectUri = UriComponentsBuilder.fromUriString(dspUrl).build(true).toUri();
            HttpHeaders headers = new HttpHeaders();
            headers.setLocation(redirectUri);
            if (log.isDebugEnabled()) {
                log.debug("tracking proxy redirect -> event:{}, seq:{}, bidId:{}, requestId:{}",
                        payload.getEvent(), payload.getSeq(), payload.getBidId(), payload.getRequestId());
            }
            return new ResponseEntity<>(headers, HttpStatus.FOUND);
        } catch (IllegalStateException ex) {
            log.warn("tracking proxy token invalid: {}", ex.getMessage());
            return redirectForError(ex.getMessage(), STATUS_EXPIRED);
        } catch (Exception ex) {
            log.error("tracking proxy error", ex);
            return redirectForError("Internal error", STATUS_INVALID);
        }
    }

    private ResponseEntity<Void> redirectForError(String message, String status) {
        String base = trackingTokenService.getFallbackUrl();
        if (!StringUtils.hasText(base)) {
            return ResponseEntity.status(HttpStatus.GONE).build();
        }
        String url = UriComponentsBuilder.fromUriString(base)
                .queryParam(STATUS_PARAM, status)
                .queryParam("message", encode(message))
                .build(true)
                .toUriString();
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url));
        return new ResponseEntity<>(headers, HttpStatus.SEE_OTHER);
    }

    private String encode(String message) {
        try {
            return URLEncoder.encode(message, StandardCharsets.UTF_8.name());
        } catch (Exception e) {
            return "error";
        }
    }

    @GetMapping("/error")
    public ResponseEntity<String> errorPage(@RequestParam(value = STATUS_PARAM, required = false) String status,
                                            @RequestParam(value = "message", required = false) String message) {
        String body = "tracking token invalid";
        if (StringUtils.hasText(status)) {
            body += " (" + status + ")";
        }
        if (StringUtils.hasText(message)) {
            body += ": " + message;
        }
        return ResponseEntity.status(HttpStatus.GONE).body(body);
    }
}

