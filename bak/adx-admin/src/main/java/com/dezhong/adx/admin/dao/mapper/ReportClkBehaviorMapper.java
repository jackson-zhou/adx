package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListReq;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListRes;
import com.dezhong.adx.admin.dao.entity.ReportClkBehavior;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 点击行为报表(ReportClkBehavior)表数据库访问层
 *
 * @author cjf
 * @since 2023-04-19 16:15:18
 */
public interface ReportClkBehaviorMapper extends BaseMapper<ReportClkBehavior> {


    List<ClkBehaviorListRes> getClkBehaviorList(@Param("page") Page<ClkBehaviorListRes> page, @Param("req")ClkBehaviorListReq req);
}

