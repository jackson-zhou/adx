package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.bean.*;
import com.dezhong.adx.rtb.controller.req.ReportReq;
import com.dezhong.adx.rtb.dao.entity.ReportRule;

import jakarta.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;

public interface ReportService {

    void handleEvent(ReportReq reportReq, HttpServletRequest request, Map<String, Object> header) throws UnsupportedEncodingException;

    void addReport(List<LogData> datas);

    void addBaseReport(List<LogData> datas);

    void addUserInfo(List<CounterUserInfo> datas);

    // 记录渠道真实请求数。
    void addChannelRealReqReport(List<LogData> datas);

    void addClkReport(List<LogData> datas);

    /**
     * 添加点击行为数据
     */
    void addClkBehavior(List<ClkBehavior> datas);

    void addReportRule(List<ReportRule> reportRules);


    void addFeedback(List<CpaLogData> datas);

    void addCallback(List<CpaLogData> datas);

}
