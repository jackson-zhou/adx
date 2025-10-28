package com.dezhong.adx.rtb.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 竞价配置信息
 *
 * @author by cjf on 2022/10/14.
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "bid")
public class BidConfig {

    private String rofit;
    private String minimal;
    private User user;
    private Executor executor;
    private Buried buried;

    @Data
    @Configuration
    @ConfigurationProperties("bid.user")
    public static class User {
        private Integer count;
    }

    /**
     * Executor属性配置
     */
    @Data
    @Configuration
    @ConfigurationProperties("bid.executor")
    public static class Executor {
        private Integer timeout;
    }

    /**
     * 监控属性配置
     */
    @Data
    @Configuration
    @ConfigurationProperties("bid.buried")
    public static class Buried {
        private Integer timeout;
    }


}
