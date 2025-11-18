package com.dezhong.adx.rtb;

import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRule;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRuleManager;
import com.dezhong.adx.rtb.manager.RequestService;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableAsync
@EnableConfigurationProperties
@MapperScan(basePackages = "com.dezhong.adx.rtb.dao.mapper")
@SpringBootApplication(scanBasePackages = "com.dezhong.adx.rtb")
public class AdxRtbApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdxRtbApplication.class, args);
    }
}
