package com.dezhong.adx.admin.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "oss.aliyun")
public class OssProperties {
    private String imgSavePath;
    private String bucket;
    private String endpoint;
    private String accessKeyId;
    private String accessKeySecret;
}
