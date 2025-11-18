package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetMediaCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.DistMergeRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdDetailReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportChannelRes;
import com.dezhong.adx.admin.dao.entity.ReportDist;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * Created by Szl on 2021/10/8 11:35
 * @author Hasee
 */

public interface ReportDistMapper extends BaseMapper<ReportDist> {
    /***
     * 查询后端 CPD报表
     * @param page getCpdReportList
     * @param getCpdReportReq getCpdReportList
     * @return GetCpdReportRes
     */
    List<GetCpdReportRes> getCpdReportList(Page<GetCpdReportRes> page , @Param("req")GetCpdReportReq getCpdReportReq);

    /**
     * 查询后端 CPD报表详情
     * @param getCpdReportReq
     * @return
     */
    List<GetCpdDetailReportRes> getCpdDetailReportList(@Param("req")GetCpdReportReq getCpdReportReq);


    /**
     * 查询媒体 CPD报表
     * @param page getMediaDspReportList
     * @param getMediaCpdReportReq getMediaDspReportList
     * @return GetMediaCpdReportRes
     */
    List<GetReportChannelRes> getMediaDspReportList(Page<GetReportChannelRes> page , @Param("req")GetMediaCpdReportReq getMediaCpdReportReq);

    /**
     * 获取数据Dist表
     * @param timeHour getDistList
     * @return DistMergeRes
     */
    List<DistMergeRes> getDistList(Integer timeHour);


    /**
     * 聚合 Dist 表中的数据
     * @param groupTime String
     * @param mark Integer
     * @return List<ReportDist>
     */
    List<ReportDist> groupReportDist(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<ReportDist> groupReportDistMinute(@Param("groupTime") String groupTime, @Param("mark") Integer mark);
}
