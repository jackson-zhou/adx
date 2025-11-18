package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetTimeReportReq;
import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotSumListReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.BaseReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetTimeReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetTimeReportRes2;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.dao.entity.ReportMatTemp;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ReportMatTempService;
import com.dezhong.adx.admin.service.wrapper.report.ReportService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.CSVUtil;
import com.dezhong.adx.admin.util.QueryFilterUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author by cjf on 2021/04/23.
 */
@Slf4j
@Service
public class ReportServiceImpl extends ServiceImpl<ReportMatMapper, ReportMat> implements ReportService {

    @Resource
    private ReportMatMapper reportMatMapper;

    @Resource
    private ReportMatTempService reportMatTempService;

    @Override
    public List<GetChannelReportRes> findChannelReportList(Page<GetChannelReportRes> page, GetChannelReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST);
            }
            return getBaseMapper().getChannelReportList(page, reportReq, null, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST, e);
        }
    }

    @Override
    @Transactional
    public void groupCpmReport(String groupTime, int mark) {
        List<ReportMat> reportMats = getBaseMapper().groupCpmReport(groupTime, mark);
        if (CollectionUtil.isNotEmpty(reportMats)) {
            LambdaUpdateWrapper<ReportMat> lq = Wrappers.lambdaUpdate();
            remove(lq.eq(ReportMat::getMark, mark).le(ReportMat::getTimeHour, groupTime));
            saveBatch(reportMats);
        }
    }

    /**
     * 100 标识为每分钟覆盖之前的标识，10则是被覆盖之后写的标识
     *
     * @param groupTime 合并时间
     * @param mark      标记值
     */
    @Override
    @Transactional
    public void groupCpmReportA(String groupTime, int mark) {
//        List<ReportMat> reportMatsUpdate = getBaseMapper().groupCpmReportA(groupTime, mark);
//        if (CollectionUtil.isNotEmpty(reportMatsUpdate)){
//            update(lq.eq(ReportMat::getMark, mark).le(ReportMat::getTimeHour, groupTime).set(ReportMat::getMark, 10));
//        }

        QueryWrapper<ReportMat> qw = new QueryWrapper<>();
        qw.eq("mark", mark);
        qw.le("time_hour", groupTime);
        getBaseMapper().update(ReportMat.builder().mark(100).build(), qw);
        //修改成功之后将进行聚合
        List<ReportMat> reportMats = getBaseMapper().groupCpmReportA(groupTime, 100);
        if (CollectionUtil.isNotEmpty(reportMats)) {
            LambdaUpdateWrapper<ReportMat> lq = Wrappers.lambdaUpdate();
            remove(lq.eq(ReportMat::getMark, 100).le(ReportMat::getTimeHour, groupTime));
            saveBatch(reportMats);
        }
    }

    @Resource
    private TokenService tokenService;

    @Override
    public Page<GetTimeReportRes> getTimeReport(GetTimeReportReq req) {
        try {
            if (QueryFilterUtil.queryCrossYear(req.getStartTime(), req.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.GET_TIME_REPORT);
            }
            LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());
            Page<GetTimeReportRes> page = req.getPage(new Page<>(), "reportTime");
            if (StringUtils.hasText(req.getBudget())) {
                return page.setRecords(reportMatMapper.getTimeReportBudget(page, req, QueryFilterUtil.queryThenYear(req.getStartTime(), req.getEndTime())));
            } else {
                return page.setRecords(reportMatMapper.getTimeReport(page, req, loginUser.getUser().getAccountId(), QueryFilterUtil.queryThenYear(req.getStartTime(), req.getEndTime())));

            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_TIME_REPORT, e);
        }
    }

    @Override
    public String downTimeReport(GetTimeReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.DOWN_TIME_REPORT);
            }
            List<GetTimeReportRes> data;
            if (StringUtils.hasText(reportReq.getBudget())) {
                data = reportMatMapper.getTimeReportBudget(null, reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                data = reportMatMapper.getTimeReport(null, reportReq, null, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }
            if (CollectionUtils.isEmpty(data)) {
                return "";
            }
            return CSVUtil.generateCsvContent(data, BaseReportRes.class);

        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_TIME_REPORT, e);
        }
    }

    @Override
    public String downTimeReport2(GetTimeReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.DOWN_TIME_REPORT);
            }
            List<GetTimeReportRes> data;
            List<GetTimeReportRes2> data2 = new ArrayList<>();
            if (StringUtils.hasText(reportReq.getBudget())) {
                data = reportMatMapper.getTimeReportBudget(null, reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                data = reportMatMapper.getTimeReport(null, reportReq, null, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }
            if (CollectionUtils.isEmpty(data)) {
                return "";
            }
            if (!CollectionUtils.isEmpty(data)) {
                data2 = JSON.parseArray(JSON.toJSONString(data), GetTimeReportRes2.class);
            }
            return CSVUtil.generateCsvContent(data2, GetTimeReportRes2.class);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_TIME_REPORT, e);
        }
    }

    /**
     * 获取dsp广告位 和 slot 广告的关联数据
     *
     * @param req DspSlotSumListReq
     * @return GetTimeReportRes
     * 1 　asc  2 desc
     */
    @Override
    public List<GetTimeReportRes> getDsList(DspSlotSumListReq req) {
        try {
            if (QueryFilterUtil.queryCrossYear(String.valueOf(req.getStartTime()), String.valueOf(req.getFinishTime()))) {
                throw new ServiceException(SystemErrorEnum.GET_DS_LIST);
            }
            Page<GetTimeReportRes> page = req.getPage(new Page<>(), "uniShowSmt");
            page.setSize(-1);
            return reportMatMapper.getDsList(page, req, QueryFilterUtil.queryThenYear(String.valueOf(req.getStartTime()), String.valueOf(req.getFinishTime())));
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_DS_LIST, e);
        }
    }

    @Override
    @Transactional
    public void groupCpmReportMinute(String groupTime, Integer mark) {   // i = 0
        // 查询指定时间前零散数据合并结果。
        List<ReportMat> reportMats = getBaseMapper().groupCpmReportMinute(groupTime, mark);
        if (CollectionUtils.isEmpty(reportMats)) {
            return;
        }
        log.info("groupCpmReportMinute size:{}", reportMats.size());
        // 删除最新一个小时的零散数据数据。(time_minute)
        QueryWrapper<ReportMatTemp> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("mark", 0);
        queryWrapper.le("create_time", groupTime);
        reportMatTempService.remove(queryWrapper);
        // 保存合并结果。
        saveBatch(reportMats);
    }


}
