package com.dezhong.adx.rtb.config;

import com.dezhong.adx.rtb.support.filter.GzipFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.servlet.Filter;
import java.util.ArrayList;
import java.util.List;


@Configuration
public class FilterConfiguration {
    /**
     * 注册 HttpServletFilter
     */
    @Bean
    public FilterRegistrationBean<Filter> filterRegistrationBean() {
        FilterRegistrationBean<Filter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new GzipFilter());

        List<String> urlPatterns = new ArrayList<>();
        urlPatterns.add("/alliance/gzip");
        registrationBean.setUrlPatterns(urlPatterns);
        return registrationBean;
    }
}
