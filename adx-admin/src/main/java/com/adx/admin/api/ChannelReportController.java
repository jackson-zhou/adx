package com.adx.admin.api;

import com.adx.admin.domain.report.dto.GetChannelReportRequest;
import com.adx.admin.domain.report.dto.GetChannelReportResponse;
import com.adx.admin.domain.report.service.ChannelReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 渠道报表控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/reports/channel")
@Tag(name = "渠道报表", description = "渠道报表相关接口")
public class ChannelReportController {

    private final ChannelReportService channelReportService;

    public ChannelReportController(ChannelReportService channelReportService) {
        this.channelReportService = channelReportService;
    }

    @GetMapping("/list")
    @Operation(summary = "获取渠道报表列表")
    public Map<String, Object> getChannelReportList(
        @ModelAttribute GetChannelReportRequest request,
        @RequestParam(required = false) Integer accountId
    ) {
        List<GetChannelReportResponse> data = channelReportService.getChannelReportList(request, accountId);
        Map<String, Object> result = new HashMap<>();
        result.put("content", data);
        result.put("totalElements", data.size());
        return result;
    }

    @GetMapping("/detail/list")
    @Operation(summary = "获取渠道报表明细")
    public Map<String, Object> getChannelDetailReportList(@ModelAttribute GetChannelReportRequest request) {
        List<GetChannelReportResponse> data = channelReportService.getChannelDetailReportList(request);
        Map<String, Object> result = new HashMap<>();
        result.put("content", data);
        result.put("totalElements", data.size());
        return result;
    }

    @GetMapping("/list/download")
    @Operation(summary = "下载渠道报表")
    public void downloadChannelReportList(
        @ModelAttribute GetChannelReportRequest request,
        @RequestParam(required = false) Integer accountId,
        HttpServletResponse response
    ) {
        try {
            String csv = channelReportService.downloadChannelReportList(request, accountId);
            response.setCharacterEncoding("GBK");
            response.setContentType("application/csv;charset=GBK");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, 
                "attachment;filename=\"" + new String("渠道报表.csv".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + "\"");
            response.getWriter().print(csv);
        } catch (Exception e) {
            log.error("下载渠道报表失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/detail/list/download")
    @Operation(summary = "下载渠道报表明细")
    public void downloadChannelDetailReportList(
        @ModelAttribute GetChannelReportRequest request,
        HttpServletResponse response
    ) {
        try {
            String csv = channelReportService.downloadChannelDetailReportList(request);
            response.setCharacterEncoding("GBK");
            response.setContentType("application/csv;charset=GBK");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment;filename=\"" + new String("渠道明细报表.csv".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + "\"");
            response.getWriter().print(csv);
        } catch (Exception e) {
            log.error("下载渠道报表明细失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}

