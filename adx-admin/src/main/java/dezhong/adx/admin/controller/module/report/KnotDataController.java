package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.report.GetKnotDataRes;
import com.dezhong.adx.admin.controller.bean.res.slot.PercentageInformationRes;
import com.dezhong.adx.admin.service.wrapper.report.DistMatCoverDataService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.service.wrapper.report.ReportDetailService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static com.alibaba.druid.sql.parser.Token.LOCK;

/**
 * Created by Szl on 2021/10/15 15:05
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "结算数据管理", tags = "结算数据管理")
public class KnotDataController {
    @Resource
    private KnotDateService knotDateService;

    @Resource
    private ReportDetailService reportDetailService;
    @Resource
    private DistMatCoverDataService distMatCoverDataService;

    @GetMapping("/list")
    @ApiOperation(value = "结算数据管理列表", httpMethod = "GET")
    public R<Page<GetKnotDataRes>> getLedgerList(GetKnotDataReq getKnotDataReq) {
        return R.ok(knotDateService.getLedgerList(getKnotDataReq));
    }

    @PutMapping("/deduction")
    @ApiOperation(value = "分成比例", httpMethod = "PUT")
    public R<Object> deductionLedger(@RequestBody DeductionLedgerReq deductionLedgerReq) {
        knotDateService.deductionLedger(deductionLedgerReq);
        return R.ok();
    }

    @PutMapping("/show")
    @ApiOperation(value = "是否展示", httpMethod = "PUT")
    public R<Object> isShowLedger(@RequestBody List<IsShowLedgerReq> isShowLedgerReq) {
        synchronized (LOCK) {
            knotDateService.isShowLedger(isShowLedgerReq);
        }
        return R.ok();
    }

    @GetMapping("/show/schedule")
    @ApiOperation(value = "展示进度", httpMethod = "GET")
    public R<PercentageInformationRes> showSchedule() {
        return R.ok(knotDateService.showSchedule());
    }

    @PutMapping("/synchronization/data")
    @ApiOperation(value = "手动同步明细和汇总数据", httpMethod = "PUT")
    public R<Object> synchronizationData(@RequestBody SynchronizationDetailsReq condition) {
        reportDetailService.listTheAggregationDetail(condition);
        return R.ok();
    }

    @GetMapping("/ledger/list/xlsx")
    @ApiOperation(value = "下载数据结算报表", httpMethod = "GET")
    public void downLedgerList(GetKnotDataReq getKnotDataReq, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("数据结算报表(模板)".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        knotDateService.downLedgerList(response, getKnotDataReq);
    }


    @PostMapping(value = "/ledger/import/data")
    @ApiOperation(value = "手动导入结算报表数据", httpMethod = "POST")
    public R<Object> importLedgerReportData(LedgerBatchImportReq req) {
        knotDateService.importLedgerReportData(req);
        return R.ok();
    }

    @GetMapping("/manually/sync/billing")
    @ApiOperation(value = "手动同步结算报表数据", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "timeHour", value = "开始日期 yyyyMMdd", dataType = "Integer"),
            @ApiImplicitParam(name = "type", value = "结算方式(1:CPM,2:CPC3:CPD)", dataType = "Integer")
    })
    public R<Object> manuallySyncBilling(@RequestParam("timeHour") Integer timeHour, @RequestParam("type") Integer type) {
        if (1 == type) {
            distMatCoverDataService.getMatList(timeHour);
        } else if (2 == type) {
            distMatCoverDataService.getDistList(timeHour);
        }
        return R.ok();
    }


}
