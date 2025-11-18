package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdAppReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdAppReportRes;
import com.dezhong.adx.admin.dao.entity.LogDistBid;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * LogDistBid表数据库访问层
 */
public interface LogDistBidMapper extends BaseMapper<LogDistBid> {
    // 获取cpd列表
    List<GetCpdAppReportRes> getCpdAppReportList(Page<GetCpdAppReportRes> page, @Param("req") GetCpdAppReportReq req);
}

