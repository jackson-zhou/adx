package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetFinanceReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownFinanceRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetFinanceRes;
import com.dezhong.adx.admin.dao.entity.ReportFinance;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (ReportFinance)表数据库访问层
 *
 * @author szl
 * @since 2023-08-10 10:37:22
 */
public interface ReportFinanceMapper extends BaseMapper<ReportFinance> {
    List<GetFinanceRes> getFinance(@Param("page") Page<GetFinanceRes> page, @Param("req") GetFinanceReq req);
    List<DownFinanceRes> downFinance(@Param("page") Page<DownFinanceRes> page, @Param("req") GetFinanceReq req);

}

