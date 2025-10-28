package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.SummaryReportCpaReq;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryReportCpaRes;
import com.dezhong.adx.admin.dao.entity.ReportMatCpa;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ReportMatCpaMapper extends BaseMapper<ReportMatCpa> {

    List<ReportMatCpa> groupReportMinute(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    void deleteReportMatTemp(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<ReportMatCpa> groupReport(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<SummaryReportCpaRes> summaryReport(Page<SummaryReportCpaRes> page, @Param("req") SummaryReportCpaReq req);
}
