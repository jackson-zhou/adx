package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportRuleReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportRuleListRes;
import com.dezhong.adx.admin.dao.entity.ReportRule;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (ReportRule)表数据库访问层
 *
 * @author szl
 * @since 2023-05-30 17:06:28
 */
public interface ReportRuleMapper extends BaseMapper<ReportRule> {
    /**
     * 查询 规则数据，下载规则数据
     * @param page Page<GetReportRuleListRes>
     * @param req GetReportRuleReq
     * @return List<GetReportRuleListRes>
     */
    List<GetReportRuleListRes> getRuleList(@Param("req") Page<GetReportRuleListRes> page, @Param("req") GetReportRuleReq req);

    /**
     * 聚合规则表数据
     * @param groupTime String
     * @param mark Integer
     * @return List<ReportRule>
     */
    List<ReportRule> groupReportRule(@Param("groupTime") String groupTime,@Param("mark") Integer mark);

    /**
     * 聚合规则报表(第二段：全部)
     * @param groupTime String
     * @param mark Integer
     * @return List<ReportRule>
     */
    List<ReportRule> groupReportRuleAll(@Param("groupTime") String groupTime,@Param("mark") Integer mark);
}

