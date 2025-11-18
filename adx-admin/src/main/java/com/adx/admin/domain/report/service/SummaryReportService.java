package com.adx.admin.domain.report.service;

import com.adx.admin.domain.report.dto.SummaryReportRequest;
import com.adx.admin.domain.report.dto.SummaryReportResponse;

import java.util.List;

/**
 * 汇总报表服务接口
 */
public interface SummaryReportService {
    /**
     * 获取汇总报表列表
     */
    List<SummaryReportResponse> getSummaryReportList(SummaryReportRequest request);
    
    /**
     * 下载汇总报表（CSV格式）
     */
    String downloadSummaryReport(SummaryReportRequest request);
}

