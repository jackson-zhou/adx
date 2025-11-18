package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DauInspectionReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportTimePeriodReq;
import com.dezhong.adx.admin.controller.bean.req.report.ImportChannelReportDataReq;
import com.dezhong.adx.admin.controller.bean.res.report.*;
import com.dezhong.adx.admin.service.wrapper.report.ChannelReportService;
import com.dezhong.adx.admin.service.wrapper.slot.WebDauConfigService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "渠道报表", tags = "渠道报表")
public class ChannelReportController {

    @Resource
    private ChannelReportService channelReportService;

    @GetMapping("/channel/list")
    @ApiOperation(value = "获取渠道报表", httpMethod = "GET")
    public R<Page<GetChannelReportRes>> getChannelReportList(GetChannelReportReq reportReq) {
        return R.ok(channelReportService.getChannelReportList(reportReq));
    }

    @GetMapping("/channel/detail/list")
    @ApiOperation(value = "获取渠道报表明细", httpMethod = "GET")
    public R<List<GetChannelDetailReportRes>> getChannelDetailReportList(GetChannelReportReq reportReq) {
        return R.ok(channelReportService.getChannelDetailReportList(reportReq));
    }

    @GetMapping("/channel/detail/list/csv")
    @ApiOperation(value = "下载渠道报表明细", httpMethod = "GET")
    public void downChannelDetailReportList(GetChannelReportReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = channelReportService.downChannelDetailReportList(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("渠道明细报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    @GetMapping("/channel/list/csv")
    @ApiOperation(value = "下载渠道报表", httpMethod = "GET")
    public void downChannelReportList(GetChannelReportReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = channelReportService.downChannelReportList(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("渠道报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    @GetMapping("/media/channel/dashboard")
    @ApiOperation(value = "获取渠道用户首页仪表板", httpMethod = "GET")
    public R<GetChannelDashboardRes> getChannelDashboard() {
        return R.ok(channelReportService.getChannelDashboard());
    }

    @GetMapping("/admin/mat/dashboard")
    @ApiOperation(value = "获取管理用户首页仪表板", httpMethod = "GET")
    public R<GetAdminMatDashboardRes> getAdminMatDashboard() {
        return R.ok(channelReportService.getAdminMatDashboard());
    }

    @GetMapping("/media/channel/time")
    @ApiOperation(value = "获取渠道时段报表", httpMethod = "GET")
    public R<Page<BaseChannelReportRes>> getChannelReportTimePeriod(GetChannelReportTimePeriodReq req) {
        return R.ok(channelReportService.getChannelReportTimePeriod(req));
    }

    @GetMapping("/media/channel/time/csv")
    @ApiOperation(value = "下载渠道时段报表", httpMethod = "GET")
    public void downChannelReportTimePeriod(GetChannelReportTimePeriodReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = channelReportService.downChannelReportTimePeriod(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("时段报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    @PostMapping(value = "/channel/import/data")
    @ApiOperation(value = "手动导入渠道报表数据", httpMethod = "POST")
    public R<List<String>> importChannelReportData(ImportChannelReportDataReq req) {
        return R.ok(channelReportService.importChannelReportData(req));
    }

    @GetMapping("/dau/inspect")
    @ApiOperation(value = "DAU检查", httpMethod = "GET")
    public R<DauInspectionRes> dauInspect(DauInspectionReq req) {
        try {
            return R.ok(channelReportService.dauInspect(req));
        } catch (Exception e) {
            e.printStackTrace();
            return R.failed(-1,e.getMessage());
        }
    }



}
