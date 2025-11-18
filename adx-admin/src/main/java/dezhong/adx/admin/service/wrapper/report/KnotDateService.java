package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.DeductionLedgerReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetKnotDataReq;
import com.dezhong.adx.admin.controller.bean.req.report.IsShowLedgerReq;
import com.dezhong.adx.admin.controller.bean.req.report.LedgerBatchImportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetKnotDataRes;
import com.dezhong.adx.admin.controller.bean.res.slot.PercentageInformationRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * Created by Szl on 2021/10/15 15:29
 */

public interface KnotDateService extends IService<ReportLedger> {
    /**
     * 查询 数据结算报表
     *
     * @param getKnotDataReq getLedgerList
     * @return GetKnotDataRes
     */
    Page<GetKnotDataRes> getLedgerList(GetKnotDataReq getKnotDataReq);

    /**
     * 扣量比例
     *
     * @param deductionLedgerReq deductionLedger
     */
    void deductionLedger(DeductionLedgerReq deductionLedgerReq);

    /**
     * 是否显示广告
     *
     * @param isShowLedgerReq isShowLedger
     */
    void isShowLedger(List<IsShowLedgerReq> isShowLedgerReq);

    /**
     * 查看批量展示百分比
     *
     * @return String
     */
    PercentageInformationRes showSchedule();

    /**
     * 下载数据结算报表
     *
     * @param getKnotDataReq downLedgerList
     */
    void downLedgerList(HttpServletResponse response, GetKnotDataReq getKnotDataReq);

    /**
     * 手动导入数据
     *
     * @param req importLedgerReportData
     * @return List<String>
     */
    void importLedgerReportData(LedgerBatchImportReq req);

}
