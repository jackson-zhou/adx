package com.adx.rtb.domain.report.service;

import com.adx.rtb.api.report.dto.ReportRequest;
import com.adx.rtb.domain.report.model.LogData;
import jakarta.servlet.http.HttpServletRequest;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

/**
 * 事件上报服务接口
 * 迁移自旧代码的 ReportService
 */
public interface ReportService {
    /**
     * 处理事件上报
     */
    void handleEvent(ReportRequest reportReq, HttpServletRequest request, Map<String, Object> header) throws UnsupportedEncodingException;

    /**
     * 添加报表数据
     */
    void addReport(List<LogData> datas);
}

