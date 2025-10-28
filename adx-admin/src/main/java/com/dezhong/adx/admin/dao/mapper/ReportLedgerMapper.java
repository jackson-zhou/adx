package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DeductionLedgerReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownLedgerListRes;
import com.dezhong.adx.admin.controller.bean.req.report.GetKnotDataReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetKnotDataRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportLedgerListRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.entity.WebAutoClear;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by Szl on 2021/10/15 13:19
 */
public interface ReportLedgerMapper extends BaseMapper<ReportLedger> {
    List<GetKnotDataRes> getLedgerList(Page<GetKnotDataRes> page, @Param("req") GetKnotDataReq getKnotDataReq,@Param("accountId") Integer accountId);

    void deductionLedger(@Param("req") DeductionLedgerReq req);

    List<DownLedgerListRes> downLedgerList(Page<DownLedgerListRes> page, @Param("req")GetKnotDataReq getKnotDataReq);

    ReportLedger isShow(@Param("slotId") Integer slotId , @Param("reportData") Integer reportData, @Param("dspSlotId") Integer dspSlotId);

    ReportLedger slotShowSum(@Param("slotId") Integer slotId, @Param("reportData") Integer reportData);

    List<GetReportLedgerListRes> getAutoClearLedgerList(@Param("req") WebAutoClear webAutoClear);

//    /**
//     * 统计上个月的结算数据明细
//     * @param reportData Integer
//     * @return List<ReportLedger>
//     */
//    List<ReportLedger> listTheAggregationDetail(@Param("reportData") Integer reportData);
}
