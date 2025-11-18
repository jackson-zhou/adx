package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.report.SummaryReportReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryReportRes;
import com.dezhong.adx.admin.dao.entity.ReportNtMat;
import com.dezhong.adx.admin.dao.entity.ReportNtMat;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.dao.mapper.SummaryReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ReportService;
import com.dezhong.adx.admin.service.wrapper.report.SummaryReportService;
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
public class SummaryReportServiceImpl extends ServiceImpl<SummaryReportMatMapper, ReportNtMat> implements SummaryReportService {

    @Resource
    private TokenService tokenService;

    
    @Override
    @Transactional
    public void groupReportMinute(String groupTime, Integer mark) {
        // 查询指定时间前零散数据合并结果。
        List<ReportNtMat> reportMats = getBaseMapper().groupReportMinute(groupTime, mark);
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
        List<ReportNtMat> reportMats = getBaseMapper().groupReport(groupTime, mark);
        if (CollectionUtil.isNotEmpty(reportMats)) {
            LambdaUpdateWrapper<ReportNtMat> lq = Wrappers.lambdaUpdate();
            remove(lq.eq(ReportNtMat::getMark, mark).le(ReportNtMat::getTimeHour, groupTime));
            saveBatch(reportMats);
        }
    }

    @Override
    public Page<SummaryReportRes> summaryReport(SummaryReportReq req) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (2 == loginRes.getUser().getAccountType()) {
            req.setDspId(tokenService.getAccountTypeId());
        }
        Page<SummaryReportRes> page = req.getPage(new Page<>(), "reportTime");
        return page.setRecords(getBaseMapper().summaryReport(page, req));
    }

    @Override
    public String downSummaryReport(SummaryReportReq req) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (2 == loginRes.getUser().getAccountType()) {
            req.setDspId(tokenService.getAccountTypeId());
        }
        List<SummaryReportRes> data = getBaseMapper().summaryReport(null, req);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, SummaryReportRes.class);
    }
}
