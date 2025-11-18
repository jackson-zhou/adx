package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.report.SummaryReportCpaReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryReportCpaRes;
import com.dezhong.adx.admin.dao.entity.ReportMatCpa;
import com.dezhong.adx.admin.dao.mapper.ReportMatCpaMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ReportServiceCpa;
import com.dezhong.adx.admin.util.CSVUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2024/05/16.
 */
@Slf4j
@Service
public class ReportServiceCpaImpl extends ServiceImpl<ReportMatCpaMapper, ReportMatCpa> implements ReportServiceCpa {

    @Resource
    private TokenService tokenService;

    @Override
    @Transactional
    public void groupReportMinute(String groupTime, Integer mark) {
        // 查询指定时间前零散数据合并结果。
        List<ReportMatCpa> reportMats = getBaseMapper().groupReportMinute(groupTime, mark);
        if (CollectionUtils.isEmpty(reportMats)) {
            return;
        }
        log.info("groupReportMinute size:{}", reportMats.size());
        // 删除最新一个小时的零散数据数据。(time_minute)
        getBaseMapper().deleteReportMatTemp(groupTime, mark);
        // 保存合并结果。
        saveBatch(reportMats);
    }

    @Override
    @Transactional
    public void groupReport(String groupTime, int mark) {
        List<ReportMatCpa> reportMats = getBaseMapper().groupReport(groupTime, mark);
        if (CollectionUtil.isNotEmpty(reportMats)) {
            LambdaUpdateWrapper<ReportMatCpa> lq = Wrappers.lambdaUpdate();
            remove(lq.eq(ReportMatCpa::getMark, mark).le(ReportMatCpa::getTimeHour, groupTime));
            saveBatch(reportMats);
        }
    }

    @Override
    public Page<SummaryReportCpaRes> summaryReport(SummaryReportCpaReq req) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (2 == loginRes.getUser().getAccountType()) {
            req.setDspId(tokenService.getAccountTypeId());
        }
        Page<SummaryReportCpaRes> page = req.getPage(new Page<>(), "reportTime");
        return page.setRecords(getBaseMapper().summaryReport(page, req));
    }

    @Override
    public String downSummaryReport(SummaryReportCpaReq req) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (2 == loginRes.getUser().getAccountType()) {
            req.setDspId(tokenService.getAccountTypeId());
        }
        List<SummaryReportCpaRes> data = getBaseMapper().summaryReport(null, req);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, SummaryReportCpaRes.class);
    }
}
