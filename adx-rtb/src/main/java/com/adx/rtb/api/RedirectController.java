package com.adx.rtb.api;

import com.adx.rtb.domain.bid.manager.RequestServiceManager;
import com.adx.rtb.util.NetUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.HashMap;
import java.util.Map;

/**
 * 重定向控制器
 * 负责上报给预算，或重定向素材
 * 迁移自旧代码的 RedirectController
 */
@Slf4j
@RestController
@RequestMapping("/rd")
public class RedirectController {

    private static final String DOMAIN_NAME_CODE_MAP = "domain:name:code:map";
    private final StringRedisTemplate redis;
    private static final org.slf4j.Logger otherlog = org.slf4j.LoggerFactory.getLogger("other");

    public RedirectController(StringRedisTemplate redis) {
        this.redis = redis;
    }

    /**
     * 处理预算上报
     */
    @GetMapping(value = "/rep/{domainCode}/**")
    public void handleBudgetReport(
        @PathVariable("domainCode") String domainCode,
        @RequestHeader Map<String, String> headers,
        HttpServletRequest request
    ) {
        try {
            String domainName = getDomainNameMap(domainCode);
            if (!StringUtils.hasText(domainName)) {
                otherlog.info("handleBudgetReport domainName is null code:{},uri:{},query:{}", 
                    domainCode, request.getRequestURI(), request.getQueryString());
            } else {
                String uri = request.getRequestURI().replaceFirst("/rd/rep/" + domainCode, "");
                String queryParam = request.getQueryString();
                String url = domainName + uri;
                if (StringUtils.hasText(queryParam)) {
                    url = url + "?" + queryParam;
                }
                
                String repIp = getIpAddr(request);
                String ua = request.getHeader("User-Agent");
                Map<String, Object> header = new HashMap<>();
                if (StringUtils.hasText(ua)) {
                    header.put("user-agent", ua);
                }
                if (StringUtils.hasText(repIp)) {
                    header.put("x-forwarded-for", repIp);
                }
                RequestServiceManager.notifyReport(url, header);
            }
        } catch (Exception e) {
            otherlog.error("handleBudgetReport error:{},param:{}", e.getMessage(), request.getQueryString(), e);
        }
    }

    /**
     * 处理素材重定向
     */
    @GetMapping(value = "/mat/{domainCode}/**")
    public RedirectView handleBudgetMaterialRedirect(
        @PathVariable("domainCode") String domainCode,
        HttpServletRequest request
    ) {
        String domainName = getDomainNameMap(domainCode);
        if (!StringUtils.hasText(domainName)) {
            otherlog.info("handleBudgetMaterialRedirect domainName is null code:{},uri:{},query:{}", 
                domainCode, request.getRequestURI(), request.getQueryString());
            return new RedirectView("");
        } else {
            String uri = request.getRequestURI().replaceFirst("/rd/mat/" + domainCode, "");
            String queryParam = request.getQueryString();
            String url = domainName + uri;
            if (StringUtils.hasText(queryParam)) {
                url = url + "?" + queryParam;
            }
            return new RedirectView(url);
        }
    }

    /**
     * 从 Redis 获取域名映射
     */
    private String getDomainNameMap(String domainCode) {
        if (!StringUtils.hasText(domainCode)) {
            return null;
        }
        try {
            Object domainNameObj = redis.opsForHash().get(DOMAIN_NAME_CODE_MAP, domainCode);
            return domainNameObj != null ? domainNameObj.toString() : null;
        } catch (Exception e) {
            log.error("getDomainNameMap error code:{}", domainCode, e);
            return null;
        }
    }

    /**
     * 获取客户端IP地址
     */
    private String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}

