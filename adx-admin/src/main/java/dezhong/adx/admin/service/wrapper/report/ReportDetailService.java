package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.report.GetDetailListRes;
import com.dezhong.adx.admin.dao.entity.ReportDetail;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * Created by Szl on 2021/10/20 12:06
 */
public interface ReportDetailService extends IService<ReportDetail> {
    /**
     * 下载 Detail 明细报表
     *
     * @param response          downDetailList
     * @param downDetailDataReq void
     */
    void downDetailList(HttpServletResponse response, DownDetailDataReq downDetailDataReq);

    /**
     * 查询Detail 明细报表
     *
     * @param getDetailListReq getDetailList
     * @return GetDetailListReq
     */
    Page<GetDetailListRes> getDetailList(GetDetailListReq getDetailListReq);

    /**
     * 系统自动统计上个月的结算数据明细，或手动调用
     */
    void listTheAggregationDetail(SynchronizationDetailsReq condition);


    /**
     * 手动导入数据
     *
     * @param req importDetailReportData
     * @return String
     */
    List<String> importDetailReportData(DetailBatchImportReq req);

    /**
     * 数据是否对账
     *
     * @param isRightReq isRight
     */
    void isRight(List<IsRightReq> isRightReq);

    /**
     * 给明细数据添加备注
     *
     * @param detailRemarkReq remark
     */
    void remark(DetailRemarkReq detailRemarkReq);

    /**
     * 扣量比例
     *
     * @param detailBuckleReq buckle
     */
    void buckle(DetailBuckleReq detailBuckleReq);

    /**
     * 手动导入数据是 同步 Confluence表
     */
    void Synchronize(List<SynchronizeReq> synchronizeReqList);
}
