package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.SummaryReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryReportRes;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.dao.entity.ReportNtMat;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SummaryReportMatMapper extends BaseMapper<ReportNtMat> {

    List<ReportNtMat> groupReportMinute(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    void deleteReportMatTemp(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<ReportNtMat> groupReport(@Param("groupTime") String groupTime, @Param("mark") Integer mark);

    List<SummaryReportRes> summaryReport(Page<SummaryReportRes> page, @Param("req") SummaryReportReq req);
}
