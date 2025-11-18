package com.adx.admin.api;

import com.adx.admin.domain.report.dto.SummaryReportRequest;
import com.adx.admin.domain.report.dto.SummaryReportResponse;
import com.adx.admin.domain.report.service.SummaryReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 汇总报表控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/reports/summary")
@Tag(name = "汇总报表", description = "汇总报表相关接口")
public class SummaryReportController {

    private final SummaryReportService summaryReportService;

    public SummaryReportController(SummaryReportService summaryReportService) {
        this.summaryReportService = summaryReportService;
    }

    @GetMapping("/list")
    @Operation(summary = "获取汇总报表列表")
    public Map<String, Object> getSummaryReportList(@ModelAttribute SummaryReportRequest request) {
        List<SummaryReportResponse> data = summaryReportService.getSummaryReportList(request);
        Map<String, Object> result = new HashMap<>();
        result.put("content", data);
        result.put("totalElements", data.size());
        return result;
    }

    @GetMapping("/download")
    @Operation(summary = "下载汇总报表")
    public void downloadSummaryReport(
        @ModelAttribute SummaryReportRequest request,
        HttpServletResponse response
    ) {
        try {
            String csv = summaryReportService.downloadSummaryReport(request);
            response.setCharacterEncoding("GBK");
            response.setContentType("application/csv;charset=GBK");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment;filename=\"" + new String("汇总报表.csv".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + "\"");
            response.getWriter().print(csv);
        } catch (Exception e) {
            log.error("下载汇总报表失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}

