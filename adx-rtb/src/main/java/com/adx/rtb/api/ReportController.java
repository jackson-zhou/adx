package com.adx.rtb.api;

import com.adx.rtb.api.report.dto.ReportRequest;
import com.adx.rtb.domain.report.service.ReportService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;

/**
 * 广告投放监控
 * 迁移自旧代码的 ReportController
 */
@Slf4j
@RestController
@Tag(name = "事件上报")
@RequestMapping(value = {"report", "trk"})
public class ReportController {

    private final ReportService reportService;
    private final ObjectMapper objectMapper;
    private static final org.slf4j.Logger elog = org.slf4j.LoggerFactory.getLogger("error");
    private static final org.slf4j.Logger other = org.slf4j.LoggerFactory.getLogger("other");

    public ReportController(ReportService reportService, ObjectMapper objectMapper) {
        this.reportService = reportService;
        this.objectMapper = objectMapper;
    }

    @GetMapping(value = {"event", "rep"}, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "处理事件上报", description = "处理展示、点击、竞价成功等事件上报")
    public String handleEvent(ReportRequest reportReq, HttpServletRequest request, 
                             @RequestHeader Map<String, Object> headers) {
        try {
            reportService.handleEvent(reportReq, request, headers);
        } catch (Exception e) {
            elog.error("handleEvent error:{},param:{}", e.getMessage(), 
                    reportReq != null ? reportReq.toString() : "null", e);
            return "{\"code\":1,\"msg\":\"error\"}";
        }
        return "{\"code\":0,\"msg\":\"sucess\"}";
    }

    @GetMapping(value = "report/callback", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "回调接口")
    public String callbackByDaHangHai(@RequestBody(required = false) Object res) {
        try {
            log.info("dahanghai callback:{}", objectMapper.writeValueAsString(res));
        } catch (Exception e) {
            log.warn("callbackByDaHangHai error", e);
        }
        return "{\"code\":0,\"message\":\"sucess\",\"data\":\"\"}";
    }

    @GetMapping(value = "redirect")
    @Operation(summary = "落地页重定向")
    public RedirectView redirectLandingPage(@RequestParam(value = "url", required = false) String url,
                                           @RequestParam(value = "slot", required = false) String slot,
                                           @RequestParam(value = "u", required = false) String u,
                                           @RequestHeader Map<String, String> headers,
                                           HttpServletRequest request) {
        log.info("redirectLandingPage url:{},slot:{},u:{}", url, slot, u);
        
        // 检查请求头和Cookie中是否包含域名信息
        headers.remove("host");
        try {
            String headerJson = objectMapper.writeValueAsString(headers);
            if (headerJson.contains(".com") || headerJson.contains("com.") 
                    || headerJson.contains("domain") || headerJson.contains(".cn") 
                    || headerJson.contains("cn.")) {
                other.info("redirect domain slotId:{},u:{},h:{}", slot, u, headerJson);
                // TODO: 存储到Redis
                return null;
            }
        } catch (Exception e) {
            log.warn("redirectLandingPage header check error", e);
        }

        if (url != null) {
            return new RedirectView(url);
        }
        return null;
    }
}

