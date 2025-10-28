package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.bean.AbnormalData;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotSumListReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectMatDataReq;
import com.dezhong.adx.admin.controller.bean.res.report.*;
import com.dezhong.adx.admin.controller.bean.res.subject.DownSubjectMatDataRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectMatDataRes;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ReportMatMapper extends BaseMapper<ReportMat> {
    Integer sumMatShowNumber(Integer slotId, Integer dspSlotId, Integer onTheDayOfTheDate);

    List<GetChannelReportRes> getChannelReportList(Page<GetChannelReportRes> page, @Param("req") GetChannelReportReq reportReq,@Param("accountId")  Integer accountId, @Param("year") String year);

    List<GetChannelReportRes> getChannelReportBudgetList(Page<GetChannelReportRes> page, @Param("req") GetChannelReportReq reportReq, @Param("year") String year);

    List<ReportMat> groupCpmReport(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<ReportMat> groupCpmReportA(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<GetChannelDetailReportRes> getChannelDetailReportList(@Param("req") GetChannelReportReq reportReq, @Param("year") String year);

    List<GetChannelDetailReportRes> getChannelDetailReportBudgetList(@Param("req") GetChannelReportReq reportReq, @Param("year") String year);

    List<GetChannelDashboardDetailRes> getChannelDashboard(@Param("channelId") Integer accountTypeId, @Param("startTime") String startTime, @Param("endTime") String endTime);

    List<GetAdminMatDashboardDetailRes> getAdminMatDashboard(@Param("startTime") String startTime, @Param("endTime") String endTime);

    BigDecimal getChannelTotalIncome(Integer accountTypeId);

    BigDecimal getAdminMatTotalIncome();

    List<BaseChannelReportRes> getChannelReportTimePeriod(Page<BaseChannelReportRes> page, @Param("req") GetChannelReportTimePeriodReq req, @Param("channelId") Integer accountTypeId);

    List<GetDspReportRes> getDspReportList(Page<GetDspReportRes> page, @Param("req") GetDspReportReq reportReq,@Param("accountId") Integer accountId, @Param("year") String year);

    List<GetDspReportRes> getDspReportBudgetList(Page<GetDspReportRes> page, @Param("req") GetDspReportReq reportReq, @Param("year") String year);

    List<GetTimeReportRes> getTimeReport(Page<GetTimeReportRes> page, @Param("req") GetTimeReportReq getReportMatReq, @Param("accountId") Integer accountId, @Param("year") String year);

    List<GetTimeReportRes> getTimeReportBudget(Page<GetTimeReportRes> page, @Param("req") GetTimeReportReq getReportMatReq, @Param("year") String year);

    List<FillTheStatisticalRes> countFillTheNotice(@Param("startTime") Integer startTime, @Param("endTime") Integer endTime, @Param("createTime") String createTime);

    /**
     * 获取合并数据
     *
     * @param timeHour getMatList
     * @return MatMergeRes
     */
    List<MatMergeRes> getMatList(@Param("timeHour") Integer timeHour);

    /**
     * 获取dsp广告位 和 slot 广告的关联数据
     *
     * @param req DspSlotSumListReq
     * @return GetTimeReportRes
     */
    List<GetTimeReportRes> getDsList(Page<GetTimeReportRes> page,@Param("req") DspSlotSumListReq req, @Param("year") String year);

    /**
     * 清空历史数据
     */
    void deleteBidLog();

    /**
     * 拷贝历史数据
     *
     * @param time 小时
     */
    void copyBidLog(@Param("time") String time,@Param("type")Integer type);

    /**
     * 查询异常上报顺序数据
     *
     * @return AbnormalData
     */
    List<AbnormalData> abnormalEscalationOrder(@Param("day") String day);

    /**
     * 查询异常上报时间监控数据
     *
     * @param slotTypeId 广告位类型
     * @param interval   间隔
     * @return AbnormalData
     */
    List<AbnormalData> abnormalTimeInterval(@Param("slotTypeId") Integer slotTypeId, @Param("interval")Integer interval);

    /**
     * 合并已经标记的数据。 查询出来。
     * @param groupTime
     * @param mark
     * @return
     */
    List<ReportMat> groupCpmReportMinute(@Param("groupTime") String groupTime,@Param("mark") Integer mark);

    /**
     * 删除合并数据
     * @param groupTime
     * @return
     */
    Long delGroupCpmReportMinute(@Param("groupTime") String groupTime);

    /**
     * 获取下载渠道报表的数据
     * @param reportReq
     * @return
     */
    List<DownChannelReportRes> getDownChannelReportBudgetList(@Param("req")GetChannelReportReq reportReq, @Param("year") String year);

    /**
     * 获取下载报表的数据
     * @param reportReq
     * @return
     */
    List<DownChannelReportRes> getDownChannelReportList( @Param("req")GetChannelReportReq reportReq, @Param("year") String year);

    /**
     * 获取下载DSP报表的数据
     * @param reportReq
     * @return
     */
    List<DownDspReportRes> getDownDspReportBudgetList(@Param("req")GetDspReportReq reportReq, @Param("year") String year);

    /**
     * 获取下载DSP报表的数据
     * @param reportReq
     * @return
     */
    List<DownDspReportRes> getDownDspReportList(@Param("req") GetDspReportReq reportReq, @Param("year") String year);

    /**
     * 获取下载渠道报表详情数据
     * @param req
     * @return
     */
    List<DownChannelDetailReportRes> getDownChannelDetailReportBudgetList(@Param("req") GetChannelReportReq req, @Param("year") String year);

    /**
     * 获取下载渠道报表详情数据
     * @param req
     * @return
     */
    List<DownChannelDetailReportRes> getDownChannelDetailReportList(@Param("req") GetChannelReportReq req, @Param("year") String year);


    /**
     * 获取指定时段(小时)报表数据.
     * @param time
     * @return
     */
    ReportMat getReportOne(@Param("req") String time);

    /**
     * 根据广告主主体获取列表
     * @param req GetSubjectMatDataReq
     * @return List<GetSubjectMatDataRes>
     */
    List<GetSubjectMatDataRes> getSubjectMatData(@Param("page") Page<GetSubjectMatDataRes> page, @Param("req") GetSubjectMatDataReq req, @Param("year") String year);

    List<DownSubjectMatDataRes> downSubjectMatData(@Param("page") Page<DownSubjectMatDataRes> page, @Param("req") GetSubjectMatDataReq req, @Param("year") String year);
}
