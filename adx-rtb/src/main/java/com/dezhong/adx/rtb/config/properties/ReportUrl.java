package com.dezhong.adx.rtb.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author by cjf on 2022/01/24.
 */
@Data
@Component
@ConfigurationProperties(prefix = "report")
public class ReportUrl {

    private String win;
    private String imp;
    private String clk;
    private String other;

}
