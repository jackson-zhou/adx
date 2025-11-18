package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetTimeReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetTimeReportRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportService;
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
 * Created by Szl on 2021/9/28 14:45
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "报表管理", tags = "报表管理")
public class ReportManageController {
    @Resource
    private ReportService reportService;

    @GetMapping(value = "/time/list")
    @ApiOperation(value = "获取时段报表", httpMethod = "GET")
    public R<Page<GetTimeReportRes>> getTimeReport(GetTimeReportReq req) {
        return R.ok(reportService.getTimeReport(req));
    }

    @GetMapping("/time/list/csv")
    @ApiOperation(value = "下载获取时段报表", httpMethod = "GET")
    public void downTimeReport(GetTimeReportReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = reportService.downTimeReport(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("时段报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    @GetMapping("/time/list/csv2")
    @ApiOperation(value = "下载获取时段报表", httpMethod = "GET")
    public void downTimeReport2(GetTimeReportReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = reportService.downTimeReport2(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("时段报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }



}






