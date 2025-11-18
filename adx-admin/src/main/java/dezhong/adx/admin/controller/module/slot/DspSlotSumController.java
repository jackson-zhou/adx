package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotSumListReq;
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
import jakarta.validation.Valid;
import java.util.List;

/**
 * @author Szl
 * @date 2021/11/19 15:23
 */
@Slf4j
@RestController
@RequestMapping("dsp/slot")
@Api(value = "缩展dsp与slot关联", tags = "缩展dsp与slot关联")
public class DspSlotSumController {
    @Resource
    private ReportService reportService;

    @GetMapping(value = "/get/ds/list")
    @ApiOperation(value = "根据dspSlotId获取dsp与slot关联", httpMethod = "GET")
    public R<List<GetTimeReportRes>> getDsList(@Valid DspSlotSumListReq req) {
        return R.ok(reportService.getDsList(req));
    }
}
