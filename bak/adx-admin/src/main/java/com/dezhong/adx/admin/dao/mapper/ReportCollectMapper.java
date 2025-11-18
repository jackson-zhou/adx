package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DownReportCollectListReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetMediaReportCollectListReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportCollectListReq;
import com.dezhong.adx.admin.controller.bean.req.report.SynchronizationDetailsReq;
import com.dezhong.adx.admin.controller.bean.res.report.*;
import org.apache.ibatis.annotations.Param;
import com.dezhong.adx.admin.dao.entity.ReportCollect;

/**
 * (ReportCollect)表数据库访问层
 *
 * @author Szl
 * @since 2022-03-17 11:53:04
 */
public interface ReportCollectMapper extends BaseMapper<ReportCollect> {
    /**
     * 同步汇总报表
     * @param req Integer
     * @return List<SummaryDetailRes>
     */
    List<SummaryDetailRes> listTheAggregation(@Param("req") SynchronizationDetailsReq req, @Param("reportDate") Integer reportDate);

    /**
     * 查询汇总报表
     * @param req GetReportCollectListReq
     * @return List<ReportCollect>
     */
    List<GetReportCollectListRes> getReportCollectList(@Param("page") Page<GetReportCollectListRes> page, @Param("req") GetReportCollectListReq req);

    /**
     * 媒体端查询汇总报表
     * @param page GetMediaReportCollectListRes
     * @param req GetMediaReportCollectListReq
     * @return List<GetMediaReportCollectListRes>
     */
    List<GetMediaReportCollectListRes> getMediaReportCollectList(@Param("page") Page<GetMediaReportCollectListRes> page, @Param("req") GetMediaReportCollectListReq req, @Param("channelId") Integer channelId);
    /**
     * 查询某媒体未展示数据
     * @param page
     * @param req
     * @param accountTypeId
     * @return
     */
    List<GetMediaReportCollectListRes> getMediaReportCollectListNotShow(@Param("page") Page<GetMediaReportCollectListRes> page,@Param("req")  GetMediaReportCollectListReq req, @Param("channelId") Integer accountTypeId);

    /**
     * 下载汇总报表
     * @param req GetReportCollectListReq
     * @return List<ReportCollect>
     */
    List<DownReportCollectListRes> downReportCollectList(@Param("req") DownReportCollectListReq req);

    /**
     * 明细表对账时，可以使用此方法同步汇总表数据
     * @param time String
     * @param channelId Integer
     * @return Integer
     */
    SynchronizeCollectRes synchronizeCollectList(@Param("time") Integer time, @Param("channelId") Integer channelId, @Param("settleWay") Integer settleWay);
}

