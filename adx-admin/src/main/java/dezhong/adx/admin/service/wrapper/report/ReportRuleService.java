package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportRuleReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportRuleListRes;
import com.dezhong.adx.admin.dao.entity.ReportRule;

import jakarta.servlet.http.HttpServletResponse;

/**
 * (ReportRule)表服务接口
 *
 * @author szl
 * @since 2023-05-30 17:06:29
 */
public interface ReportRuleService extends IService<ReportRule> {
    /**
     * 获取
     * @param req GetReportRuleReq
     * @return Page<GetKnotDataRes>
     */
    Page<GetReportRuleListRes> getRuleList(GetReportRuleReq req);

    /**
     * 下载规则报表
     * @param req GetReportRuleReq
     * @param response HttpServletResponse
     */
    void downRuleList(GetReportRuleReq req, HttpServletResponse response);

    /**
     * 聚合规则报表
     * @param groupTime String
     * @param mark Integer
     */
    void groupReportRule(String groupTime, Integer mark);

    /**
     * 聚合规则报表(第二段：全部)
     * @param groupTime String
     * @param mark Integer
     */
    void groupReportRuleAll(String groupTime, Integer mark);
}

