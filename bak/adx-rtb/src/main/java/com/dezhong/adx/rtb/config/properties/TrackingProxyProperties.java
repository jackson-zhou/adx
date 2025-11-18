package com.dezhong.adx.rtb.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Tracking proxy related configuration.
 *
 * @author jackson
 */
@Data
@Component
@ConfigurationProperties(prefix = "adx.tracking-proxy")
public class TrackingProxyProperties {

    /**
     * Base redirect URL exposed to SSP/SDK, e.g. https://adx.xxx.com/trk/proxy
     */
    private String baseUrl;

    /**
     * Base64 encoded secret used for AES encryption of the token payload.
     */
    private String secret;

    /**
     * Token validity duration, seconds.
     */
    private Long ttlSeconds = 7200L;

    /**
     * Fallback URL used when token is invalid or expired.
     */
    private String fallbackUrl;
}

