package com.dezhong.adx.rtb.controller;

import com.dezhong.adx.rtb.manager.RequestServiceManager;
import com.dezhong.adx.rtb.service.helper.RedisServiceHelper;
import com.dezhong.adx.rtb.util.IpUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * 重定向控制器
 * 负责上报给预算，或重定向素材
 *
 * @author by cjf on 2023/01/09.
 */
@RestController
@RequestMapping(value = "rd")
public class RedirectController {

    @Resource
    private RedisServiceHelper redisService;
    private static final Logger otherlog = LoggerFactory.getLogger("other");

    @GetMapping(value = "rep/{domainCode}/**")
    public void handleBudgetReport(@PathVariable("domainCode") String domainCode,
                                   @RequestHeader Map<String, Object> headers,
                                   HttpServletRequest request) {
        try {
            String domainNameMap = redisService.getDomainNameMap(domainCode);
            if (StringUtil.isEmpty(domainNameMap)) {
                otherlog.info("handleBudgetReport domainName is null code:{},uri:{},query:{}", domainCode, request.getRequestURI(), request.getQueryString());
            } else {
                String uri = request.getRequestURI().replaceFirst("/rd/rep/" + domainCode, "");

                String queryParam = request.getQueryString();
                String url = domainNameMap + uri;
                if (!StringUtil.isEmpty(queryParam)) {
                    url = url + "?" + queryParam;
                }
                String repIp = IpUtil.getIpAddr(request);
                String ua = IpUtil.getUserAgent(request);
                Map<String, Object> header = new HashMap<>();
                header.put("user-agent", ua);
                header.put("x-forwarded-for", repIp);
                RequestServiceManager.notifyReport(url, header);
            }
        } catch (Exception e) {
            otherlog.error("handleBudgetReport error:{},param:{}", e.getMessage(), request.getQueryString());
        }
    }

    @GetMapping(value = "mat/{domainCode}/**")
    public RedirectView handleBudgetMaterialRedirect(@PathVariable("domainCode") String domainCode,
                                                     HttpServletRequest request) {
        String domainNameMap = redisService.getDomainNameMap(domainCode);
        if (StringUtil.isEmpty(domainNameMap)) {
            otherlog.info("handleBudgetMaterialRedirect domainName is null code:{},uri:{},query:{}", domainCode, request.getRequestURI(), request.getQueryString());
            return new RedirectView("");
        } else {
            String uri = request.getRequestURI().replaceFirst("/rd/mat/" + domainCode, "");
            String queryParam = request.getQueryString();
            String url = domainNameMap + uri;
            if (!StringUtil.isEmpty(queryParam)) {
                url = url + "?" + queryParam;
            }
            return new RedirectView(url);
        }
    }

}
