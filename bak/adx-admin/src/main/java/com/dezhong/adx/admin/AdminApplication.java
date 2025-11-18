package com.dezhong.adx.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableAsync;

//@EnableScheduling
@EnableAsync
@EnableConfigurationProperties
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class},scanBasePackages = "com.dezhong.adx.admin")
public class AdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdminApplication.class, args);
    }
}
