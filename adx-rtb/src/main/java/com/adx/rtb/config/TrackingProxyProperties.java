package com.adx.rtb.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 追踪代理配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "adx.tracking-proxy")
public class TrackingProxyProperties {
    /** 基础重定向URL */
    private String baseUrl;
    /** Base64编码的密钥，用于AES加密 */
    private String secret;
    /** Token有效期（秒） */
    private Long ttlSeconds = 7200L;
    /** 错误回退URL */
    private String fallbackUrl;
}

