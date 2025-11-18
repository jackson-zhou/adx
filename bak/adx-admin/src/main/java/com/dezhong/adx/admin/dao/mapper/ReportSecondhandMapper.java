package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportSecondhandReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportSecondhandRes;
import org.apache.ibatis.annotations.Param;
import com.dezhong.adx.admin.dao.entity.ReportSecondhand;

/**
 * 秒针过滤统计表(ReportSecondhand)表数据库访问层
 *
 * @author Szl
 * @since 2022-08-11 16:42:52
 */
public interface ReportSecondhandMapper extends BaseMapper<ReportSecondhand> {
    List<ReportSecondhand> getAllSecondhandInfo(@Param("time") Integer time);

    List<ReportSecondhand> groupSecondhand(@Param("time") Integer time, @Param("mark") Integer mark);

    List<GetReportSecondhandRes> getReportSecondhand(Page<GetReportSecondhandRes> page, @Param("req") GetReportSecondhandReq req);
}

