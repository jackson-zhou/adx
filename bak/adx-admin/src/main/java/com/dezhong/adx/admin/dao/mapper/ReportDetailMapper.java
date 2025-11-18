package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DownDetailDataReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetDetailListReq;
import com.dezhong.adx.admin.controller.bean.req.report.SynchronizationDetailsReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetDetailListRes;
import com.dezhong.adx.admin.dao.entity.ReportConfluence;
import com.dezhong.adx.admin.dao.entity.ReportDetail;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by Szl on 2021/10/18 20:21
 */
public interface ReportDetailMapper extends BaseMapper<ReportDetail> {
    /**
     * 下载Detail表格
     * @param downDetailDataReq downDetailList
     * @return DownDetailListRes
     */
    List<DownDetailListRes> downDetailList(@Param("req") DownDetailDataReq downDetailDataReq);

    /**
     * 查询Detail列表
     * @param getDetailListReq getDetailList
     * @return GetDetailListReq
     */
    List<GetDetailListRes> getDetailList(Page<GetDetailListRes> page , @Param("req") GetDetailListReq getDetailListReq);

    /**
     * 统计上个月的结算数据明细
     * @param req Integer
     * @return List<ReportLedger>
     */
    List<ReportLedger> listTheAggregationDetail(@Param("req") SynchronizationDetailsReq req, @Param("reportDate") Integer reportDate);


    /**
     * 合并数据并更新web_report_confluence表
     * @return ReportConfluence
     */
    ReportConfluence mergeDetailData(@Param("channelId") Integer channelId , @Param("reportDate") Integer reportDate);

    /**
     * 修改明细的队长状态
     */
    Integer updateIsRight(@Param("isRight") Integer isRight, @Param("reportIds") String reportIds);
}

