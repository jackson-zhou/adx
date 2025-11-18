package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.report.GetMediaReportCollectListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetMediaReportCollectRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportCollectListRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportCollectService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * (ReportCollect)表控制层
 *
 * @author Szl
 * @since 2022-03-17 11:53:04
 */
@Slf4j
@RequestMapping("reportCollect")
@RestController
@Api(value = "汇总报表", tags = "汇总报表")
public class ReportCollectController {
    /**
     * 服务对象
     */
    @Resource
    private ReportCollectService reportCollectService;

    /**
     * 下载明细
     *
     * @param response downDetailList
     * @param reportId Integer
     */
    @GetMapping("/detail/collect/list/xlsx")
    @ApiOperation(value = "下载明细", httpMethod = "GET")
    public void downDetailReport(HttpServletResponse response, Integer reportId) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        // 设置输出格式头信息
        response.setContentType("application/xlsx");
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("汇总明细报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        reportCollectService.downDetailReport(response, reportId);
    }


    @PutMapping(value = "/add/bill/file/url")
    @ApiOperation(value = "添加/修改发票", httpMethod = "PUT")
    public R<Object> addBillFile(@RequestBody AddBillUrlReq req) {
        reportCollectService.addBillFile(req);
        return R.ok();
    }

    /**
     * 下载对账报表
     *
     * @param response downDetailList
     * @param req      void
     */
    @GetMapping("/media/collect/list/xlsx")
    @ApiOperation(value = "媒体端下载对账报表", httpMethod = "GET")
    public void downMediaReportCollectList(HttpServletResponse response, DownMediaReportCollectListReq req) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        // 设置输出格式头信息
        response.setContentType("application/xlsx");
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("明细下载".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        reportCollectService.downMediaReportCollectList(response, req);
    }

    @GetMapping(value = "/media/collect/list")
    @ApiOperation(value = "媒体端获取汇总报表", httpMethod = "GET")
    public R<GetMediaReportCollectRes> getMediaReportCollectList(GetMediaReportCollectListReq req) {
        return R.ok(reportCollectService.getMediaReportCollectList(req));
    }

    /**
     * 下载结算报表
     *
     * @param response downDetailList
     * @param req      void
     */
    @GetMapping("/collect/list/xlsx")
    @ApiOperation(value = "下载数据结算报表", httpMethod = "GET")
    public void downReportCollectList(HttpServletResponse response, DownReportCollectListReq req) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("汇总报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        reportCollectService.downReportCollectList(response, req);
    }

    @GetMapping(value = "/collect/list")
    @ApiOperation(value = "获取汇总报表", httpMethod = "GET")
    public R<Page<GetReportCollectListRes>> getReportCollectList(GetReportCollectListReq req) {
        return R.ok(reportCollectService.getReportCollectList(req));
    }

    @PutMapping(value = "/update/modify/display")
    @ApiOperation(value = "汇总数据展示", httpMethod = "PUT")
    public R<Object> updateModifyTheDisplay(@RequestBody UpdateModifyTheDisplayReq req) {
        reportCollectService.updateModifyTheDisplay(req);
        return R.ok();
    }

    @PutMapping(value = "/modify/reconciliation")
    @ApiOperation(value = "结算/审核", httpMethod = "PUT")
    public R<Object> modifyTheReconciliation(@RequestBody ModifyTheReconciliationReq req) {
        reportCollectService.modifyTheReconciliation(req);
        return R.ok();
    }

    @PutMapping(value = "/modify/remark")
    @ApiOperation(value = "备注", httpMethod = "PUT")
    public R<Object> modifyRemark(@RequestBody ModifyRemarkReq req) {
        reportCollectService.modifyRemark(req);
        return R.ok();
    }

    @PutMapping(value = "/modify/update/image/url")
    @ApiOperation(value = "媒体修改图片路径", httpMethod = "PUT")
    public R<Object> modifyUpdateImageUrl(@RequestBody UpdateModifyImageUrlReq req) {
        reportCollectService.modifyUpdateImageUrl(req);
        return R.ok();
    }

    @PutMapping(value = "/modify/update/odd")
    @ApiOperation(value = "添加修改快递单号", httpMethod = "PUT")
    public R<Object> modifyUpdateOdd(@RequestBody UpdateModifyOddReq req) {
        reportCollectService.modifyUpdateOdd(req);
        return R.ok();
    }
}

