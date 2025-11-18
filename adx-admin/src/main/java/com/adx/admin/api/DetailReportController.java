package com.adx.admin.api;

import com.adx.admin.domain.report.dto.DetailReportRequest;
import com.adx.admin.domain.report.dto.DetailReportResponse;
import com.adx.admin.domain.report.service.DetailReportService;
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
 * 明细报表控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/reports/detail")
@Tag(name = "明细报表", description = "明细报表相关接口")
public class DetailReportController {

    private final DetailReportService detailReportService;

    public DetailReportController(DetailReportService detailReportService) {
        this.detailReportService = detailReportService;
    }

    @GetMapping("/list")
    @Operation(summary = "获取明细报表列表")
    public Map<String, Object> getDetailReportList(@ModelAttribute DetailReportRequest request) {
        List<DetailReportResponse> data = detailReportService.getDetailReportList(request);
        Map<String, Object> result = new HashMap<>();
        result.put("content", data);
        result.put("totalElements", data.size());
        return result;
    }

    @GetMapping("/download")
    @Operation(summary = "下载明细报表")
    public void downloadDetailReport(
        @ModelAttribute DetailReportRequest request,
        HttpServletResponse response
    ) {
        try {
            String csv = detailReportService.downloadDetailReport(request);
            response.setCharacterEncoding("GBK");
            response.setContentType("application/csv;charset=GBK");
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment;filename=\"" + new String("明细报表.csv".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + "\"");
            response.getWriter().print(csv);
        } catch (Exception e) {
            log.error("下载明细报表失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/reconcile")
    @Operation(summary = "数据对账")
    public Map<String, Object> markAsReconciled(@RequestBody List<Integer> detailIds) {
        detailReportService.markAsReconciled(detailIds);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "对账成功");
        return result;
    }

    @PostMapping("/remark")
    @Operation(summary = "添加备注")
    public Map<String, Object> addRemark(@RequestParam Integer detailId, @RequestParam String remark) {
        detailReportService.addRemark(detailId, remark);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "备注添加成功");
        return result;
    }
}

