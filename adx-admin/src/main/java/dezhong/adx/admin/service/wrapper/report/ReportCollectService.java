package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.report.GetMediaReportCollectListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetMediaReportCollectRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportCollectListRes;
import com.dezhong.adx.admin.dao.entity.ReportCollect;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.servlet.http.HttpServletResponse;

/**
 * (ReportCollect)表服务接口
 *
 * @author Szl
 * @since 2022-03-17 11:53:04
 */
public interface ReportCollectService extends IService<ReportCollect> {

    /**
     * 下载明细报表
     *
     * @param response HttpServletResponse
     * @param reportId Integer
     */
    void downDetailReport(HttpServletResponse response, Integer reportId);

    /**
     * 上传发票
     *
     * @param req AddBillUrlReq
     */
    void addBillFile(AddBillUrlReq req);

    /**
     * 下载对账报表
     *
     * @param response          HttpServletResponse
     * @param downDetailDataReq DownMediaReportCollectListReq
     */
    void downMediaReportCollectList(HttpServletResponse response, DownMediaReportCollectListReq downDetailDataReq);

    /**
     * 查询媒体端对账单
     *
     * @param req GetMediaReportCollectListReq
     * @return Page<GetReportCollectListRes>
     */
    GetMediaReportCollectRes getMediaReportCollectList(GetMediaReportCollectListReq req);

    /**
     * 下载汇总报表
     *
     * @param response                 HttpServletResponse
     * @param downReportCollectListReq DownReportCollectListReq
     */
    void downReportCollectList(HttpServletResponse response, DownReportCollectListReq downReportCollectListReq);

    /**
     * 查询汇总报表
     *
     * @param req GetReportCollectListReq
     * @return List<ReportCollect>
     */
    Page<GetReportCollectListRes> getReportCollectList(GetReportCollectListReq req);

    /**
     * 修改汇总数据是否展示
     *
     * @param req UpdateModifyTheDisplayReq
     */
    void updateModifyTheDisplay(UpdateModifyTheDisplayReq req);

    /**
     * 结算/审核
     *
     * @param req UpdateModifyTheDisplayReq
     */
    void modifyTheReconciliation(ModifyTheReconciliationReq req);

    /**
     * 审核
     *
     * @param req ModifyRemarkReq
     */
    void modifyRemark(ModifyRemarkReq req);

    /**
     * 修改媒体端路径
     *
     * @param req UpdateModifyImageUrlReq
     */
    void modifyUpdateImageUrl(UpdateModifyImageUrlReq req);

    /**
     * 修改媒体快递单号
     *
     * @param req UpdateModifyOddReq
     */
    void modifyUpdateOdd(UpdateModifyOddReq req);
}

