package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.report.GetDetailListRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportDetailService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Created by Szl on 2021/10/19 16:04
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "对账明细报表", tags = "对账明细报表")
public class DetailReportController {

    @Resource
    private ReportDetailService reportDetailService;

    /**
     * 下载结算报表
     * @param response downDetailList
     * @param downDetailDataReq void
     */
    @GetMapping("/detail/list/xlsx")
    @ApiOperation(value = "下载数据结算报表", httpMethod = "GET")
    public void downDetailList(HttpServletResponse response , DownDetailDataReq downDetailDataReq){
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" +new String("对账明细报表(模板)".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)+ ".xlsx");
        reportDetailService.downDetailList(response , downDetailDataReq);
    }

    /**
     * 明细报表列表
     * @param getDetailListReq getDetailList
     * @return GetDetailListRes
     */
    @GetMapping(value = "/detail/select")
    @ApiOperation(value = "明细报表列表", httpMethod = "GET")
    public R<Page<GetDetailListRes>> getDetailList(GetDetailListReq getDetailListReq){
        return R.ok(reportDetailService.getDetailList(getDetailListReq));
    }

    /**
     * 对账状态
     * @param isRightReq isRight
     * @return Object
     */
    @PutMapping(value = "/detail/is/right")
    @ApiOperation(value = "对账状态" , httpMethod = "PUT")
    private R<Object> isRight(@RequestBody List<IsRightReq> isRightReq){
        reportDetailService.isRight(isRightReq);
        return R.ok();
    }

    /**
     *
     * @param detailRemarkReq buckle
     * @return Object
     */
    @PutMapping(value = "/detail/buckle")
    @ApiOperation(value = "扣量" , httpMethod = "PUT")
    private R<Object> buckle(@RequestBody DetailBuckleReq detailRemarkReq){
        reportDetailService.buckle(detailRemarkReq);
        return R.ok();
    }

    /**
     *
     * @param detailRemarkReq remark
     * @return Object
     */
    @PutMapping(value = "/detail/remark")
    @ApiOperation(value = "备注" , httpMethod = "PUT")
    private R<Object> remark(@RequestBody DetailRemarkReq detailRemarkReq){
        reportDetailService.remark(detailRemarkReq);
        return R.ok();
    }

    /**
     * 手动导入渠道报表数据
     * @param req importDetailReportData
     * @return Object
     */
    @PostMapping(value = "/detail/import/data")
    @ApiOperation(value = "手动导入明细报表数据", httpMethod = "POST")
    public R<List<String>> importDetailReportData(DetailBatchImportReq req){
        return R.ok(reportDetailService.importDetailReportData(req));
    }
}
