package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetTimeReportReq;
import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotSumListReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetTimeReportRes;
import com.dezhong.adx.admin.dao.entity.ReportMat;

import java.util.List;

/**
 * @author by cjf on 2021/04/23.
 */
public interface ReportService extends IService<ReportMat> {


    /**
     * 获取渠道报表
     */
    List<GetChannelReportRes> findChannelReportList(Page<GetChannelReportRes> page, GetChannelReportReq reportReq);

    /**
     * 合并mat报表
     *
     * @param groupTime 合并时间
     * @param mark      标记值
     */
    void groupCpmReport(String groupTime, int mark);

    /**
     * 每十分钟聚合一次mat报表
     *
     * @param groupTime 合并时间
     * @param mark      标记值
     */
    void groupCpmReportA(String groupTime, int mark);

    /**
     * 时段报表
     * @param req GetTimeReportReq
     * @return GetTimeReportRes
     */
    Page<GetTimeReportRes> getTimeReport(GetTimeReportReq req);

    /**
     * 下载时段报表
     * @param reportReq GetTimeReportReq
     * @return GetTimeReportRes
     */
    String downTimeReport(GetTimeReportReq reportReq);

    /**
     * 下载时段报表
     * @param reportReq GetTimeReportReq
     * @return GetTimeReportRes
     */
    String downTimeReport2(GetTimeReportReq reportReq);

    /**
     * 获取dsp广告位 和 slot 广告的关联数据
     * @param req DspSlotSumListReq
     * @return GetTimeReportRes
     */
    List<GetTimeReportRes> getDsList(DspSlotSumListReq req);

    /**
     * 每10分钟聚合一次数据  // 时间随意
     * @param groupTime 日期
     * @param mark 标记  0 代表原始数据   1 代表合并后数据   2 表示待合并数据
     */
    void groupCpmReportMinute(String groupTime, Integer mark);
}
