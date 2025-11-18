package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DauInspectionReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportTimePeriodReq;
import com.dezhong.adx.admin.controller.bean.req.report.ImportChannelReportDataReq;
import com.dezhong.adx.admin.controller.bean.res.report.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
public interface ChannelReportService {
    /**
     * 获取渠道报表
     *
     * @param reportReq GetChannelReportReq
     * @return GetChannelReportRes
     */
    Page<GetChannelReportRes> getChannelReportList(GetChannelReportReq reportReq);

    /**
     * 获取渠道报表明细
     *
     * @param reportReq GetChannelReportReq
     * @return GetChannelReportRes
     */
    List<GetChannelDetailReportRes> getChannelDetailReportList(GetChannelReportReq reportReq);

    /**
     * 下载渠道报表
     *
     * @param reportReq GetChannelReportReq
     * @return GetChannelReportRes
     */
    String downChannelReportList(GetChannelReportReq reportReq);

    /**
     * 获取渠道用户首页仪表板
     *
     * @return GetChannelDashboardRes
     */
    GetChannelDashboardRes getChannelDashboard();

    /**
     * 获取管理端用户首页仪表板
     *
     * @return GetAdminMatDashboardRes
     */
    GetAdminMatDashboardRes getAdminMatDashboard();

    /**
     * 获取渠道时段报表
     *
     * @param req GetChannelReportTimePeriodReq
     * @return GetChannelReportTimePeriodRes
     */
    Page<BaseChannelReportRes> getChannelReportTimePeriod(GetChannelReportTimePeriodReq req);

    /**
     * 下载渠道时段报表
     *
     * @param req GetChannelReportTimePeriodReq
     * @return GetChannelReportTimePeriodRes
     */
    String downChannelReportTimePeriod(GetChannelReportTimePeriodReq req);

    List<String> importChannelReportData(ImportChannelReportDataReq req);

    String downChannelDetailReportList(GetChannelReportReq reportReq);

    /**
     * 查询指定广告位的DAU数。
     * @param req
     * @return
     */
    DauInspectionRes dauInspect(DauInspectionReq req);

}
