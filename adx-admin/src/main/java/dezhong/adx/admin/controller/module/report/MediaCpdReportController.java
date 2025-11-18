package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetMediaCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportChannelRes;
import com.dezhong.adx.admin.service.wrapper.report.GetMediaCpdReportService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/8 19:45
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "媒体CPD 报表", tags = "媒体CPD 报表")
public class MediaCpdReportController {
    @Resource
    private GetMediaCpdReportService getMediaCpdReportService;

    @GetMapping("/MediaDsp/list")
    @ApiOperation(value = "获取媒体CPD报表", httpMethod = "GET")
    public R<Page<GetReportChannelRes>> getMediaDspReportList(GetMediaCpdReportReq getMediaCpdReportReq) {
        return R.ok(getMediaCpdReportService.getMediaDspReportList(getMediaCpdReportReq));
    }
}
