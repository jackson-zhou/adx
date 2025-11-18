package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetConfluenceListReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateConfluenceAccountReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetConfluenceListRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportConfluenceService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/24 10:04
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "月度结算表(汇总)", tags = "月度结算表(总汇)")
public class ConfluenceController {
    @Resource
    private ReportConfluenceService reportConfluenceService;

    @GetMapping(value = "/confluence/select")
    @ApiOperation(value = "列表（汇总）", httpMethod = "GET")
    public R<Page<GetConfluenceListRes>> getConfluenceList(GetConfluenceListReq req) {
        return R.ok(reportConfluenceService.getConfluenceList(req));
    }

    @PutMapping(value = "/confluence/account")
    @ApiOperation(value = "更改结算状态", httpMethod = "PUT")
    public R<Object> updateAccount(@RequestBody UpdateConfluenceAccountReq req) {
        reportConfluenceService.updateAccount(req);
        return R.ok();
    }
}