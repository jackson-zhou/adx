package com.adx.admin.domain.report.service;

import com.adx.admin.domain.report.dto.GetChannelReportRequest;
import com.adx.admin.domain.report.dto.GetChannelReportResponse;

import java.util.List;

/**
 * 渠道报表服务接口
 */
public interface ChannelReportService {
    /**
     * 获取渠道报表列表
     */
    List<GetChannelReportResponse> getChannelReportList(GetChannelReportRequest request, Integer accountId);
    
    /**
     * 获取渠道报表明细
     */
    List<GetChannelReportResponse> getChannelDetailReportList(GetChannelReportRequest request);
    
    /**
     * 下载渠道报表（CSV格式）
     */
    String downloadChannelReportList(GetChannelReportRequest request, Integer accountId);
    
    /**
     * 下载渠道报表明细（CSV格式）
     */
    String downloadChannelDetailReportList(GetChannelReportRequest request);
}

