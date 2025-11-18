package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.SummaryReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryReportRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportService;
import com.dezhong.adx.admin.service.wrapper.report.SummaryReportService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;

/**
 * @author by cjf on 2024/05/17.
 */
@Slf4j
@RequestMapping("report")
@RestController
@Api(value = "报表管理", tags = "报表管理")
public class SummaryReportController {

    @Resource
    private SummaryReportService reportService;


    @GetMapping("/summary")
    @ApiOperation(value = "时段汇总", httpMethod = "GET")
    public R<Page<SummaryReportRes>> summaryReport(SummaryReportReq req) {
        return R.ok(reportService.summaryReport(req));
    }

    @GetMapping("download/summary")
    @ApiOperation(value = "下载时段汇总", httpMethod = "GET")
    public void downSummaryReport(SummaryReportReq req, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = reportService.downSummaryReport(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("时段报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }


}
