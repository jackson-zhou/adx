package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.SummaryReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryReportRes;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.dao.entity.ReportNtMat;

/**
 * @author by cjf on 2024/05/16.
 */
public interface SummaryReportService extends IService<ReportNtMat> {
    /**
     * 每1分钟聚合一次数据  // 时间随意
     *
     * @param groupTime 日期
     * @param mark      标记  0 代表原始数据   1 代表合并后数据   2 表示待合并数据
     */
    void groupReportMinute(String groupTime, Integer mark);

    /**
     * 合并mat报表
     *
     * @param groupTime 合并时间
     * @param mark      标记值
     */
    void groupReport(String groupTime, int mark);

    /**
     * 获取时段报表
     *
     * @param req SummaryReportReq
     * @return SummaryReportRes
     */
    Page<SummaryReportRes> summaryReport(SummaryReportReq req);

    /**
     * 下载时段报表
     *
     * @param req SummaryReportReq
     * @return SummaryReportRes
     */
    String downSummaryReport(SummaryReportReq req);
}
