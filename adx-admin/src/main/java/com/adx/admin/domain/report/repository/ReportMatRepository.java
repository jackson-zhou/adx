package com.adx.admin.domain.report.repository;

import com.adx.admin.domain.report.dto.GetChannelReportRequest;
import com.adx.admin.domain.report.dto.GetChannelReportResponse;

import java.util.List;

/**
 * 报表数据访问接口
 */
public interface ReportMatRepository {
    /**
     * 获取渠道报表列表
     */
    List<GetChannelReportResponse> getChannelReportList(
        GetChannelReportRequest request,
        Integer accountId,
        String year,
        Integer offset,
        Integer limit
    );
    
    /**
     * 获取渠道报表总数
     */
    Long getChannelReportCount(GetChannelReportRequest request, Integer accountId, String year);
    
    /**
     * 获取渠道报表明细
     */
    List<GetChannelReportResponse> getChannelDetailReportList(GetChannelReportRequest request, String year);
}

