package com.dezhong.adx.admin.service.helper;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.controller.bean.req.report.IsShowLedgerReq;
import com.dezhong.adx.admin.dao.entity.*;
import com.dezhong.adx.admin.dao.mapper.*;
import com.dezhong.adx.admin.service.wrapper.report.ReportConfluenceService;
import com.dezhong.adx.admin.service.wrapper.report.ReportDetailService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

/**
 * Created by Szl on 2021/10/19 10:00
 */

@Slf4j
@Component
public class IsShow {
    @Resource
    private ReportLedgerMapper reportLedgerMapper;

    @Resource
    private ReportDetailMapper reportDetailMapper;

    @Resource
    private ReportDetailService reportDetailService;

    @Resource
    private ReportConfluenceService reportConfluenceService;

    @Resource
    private SlotInfoMapper slotInfoMapper;

    @Resource
    private UserDspMapper userDspMapper;

    @Resource
    private SlotDspMapper slotDspMapper;

    @Resource
    private ReportDistMapper reportDistMapper;

    @Resource
    private ReportMatMapper reportMatMapper;

    public void updateMatAndDistData(IsShowLedgerReq isShowList, ReportLedger reportLedgers){

        QueryWrapper<ReportDist> distQw = new QueryWrapper<>();
        distQw.eq("slot_id", isShowList.getSlotId());
        distQw.eq("dsp_slot_id", isShowList.getDspSlotId());
        distQw.ge("time_hour", isShowList.getReportDate() + "00");
        distQw.le("time_hour", isShowList.getReportDate() + "23");

        List<ReportDist> reportDistList = reportDistMapper.selectList(distQw);

        QueryWrapper<ReportMat> matQw = new QueryWrapper<>();
        matQw.eq("slot_id", isShowList.getSlotId());
        matQw.eq("dsp_slot_id", isShowList.getDspSlotId());
        matQw.ge("time_hour", isShowList.getReportDate() + "00");
        matQw.le("time_hour", isShowList.getReportDate() + "23");

        List<ReportMat> reportMatList = reportMatMapper.selectList(matQw);

        if (CollectionUtils.isNotEmpty(reportDistList)) {
            ReportDist reportDist = ReportDist.builder()
                    .basePrice(new BigInteger("0"))
                    .realBidPrice(new BigInteger("0"))
                    .build();

            reportDistMapper.update(reportDist, distQw);

            ReportDist reportDistSet = ReportDist.builder()
                    .timeHour(Integer.parseInt(isShowList.getReportDate() + "00"))
                    .channelId(isShowList.getChannelId())
                    .dspId(isShowList.getDspId())
                    .appId(isShowList.getAppId())
                    .slotId(isShowList.getSlotId())
                    .dspSlotId(isShowList.getDspSlotId())
                    .mark(2)
                    .basePrice(reportLedgers.getIncomeExpected())
                    .realBidPrice(reportLedgers.getExpensesExpected())
                    .build();
            reportDistMapper.insert(reportDistSet);

            log.info("添加 Dist 表数据 条件：{}，支出：{}，收入：{}", JSON.toJSONString(isShowList), reportLedgers.getExpensesExpected(), reportLedgers.getIncomeExpected());
        } else if (CollectionUtils.isNotEmpty(reportMatList)) {
            ReportMat reportMat = ReportMat.builder()
                    .auctionPrice(new BigInteger("0"))
                    .winPrice(new BigInteger("0"))
                    .build();

            reportMatMapper.update(reportMat, matQw);

            ReportMat reportMatSet = ReportMat.builder()
                    .timeHour(Integer.parseInt(isShowList.getReportDate() + "00"))
                    .channelId(isShowList.getChannelId())
                    .dspId(isShowList.getDspId())
                    .appId(isShowList.getAppId())
                    .slotId(isShowList.getSlotId())
                    .dspSlotId(isShowList.getDspSlotId())
                    .mark(2)
                    .winPrice(reportLedgers.getIncomeExpected())
                    .auctionPrice(reportLedgers.getExpensesExpected())
                    .build();
            reportMatMapper.insert(reportMatSet);

            log.info("添加 Mat 表数据 条件：{}，支出：{}，收入：{}", JSON.toJSONString(isShowList), reportLedgers.getExpensesExpected(), reportLedgers.getIncomeExpected());
        }
    }

    public void queryEligible(Integer reportId , Integer slotId , Integer channelId , Integer reportDate){
        //设置时间 应为 前端传入的日期条件是到天，在 Detail 表中日期是到月 所以截掉 后两位
        String date = reportDate.toString().substring(0, reportDate.toString().length() - 2);

        QueryWrapper<ReportDetail> qw = new QueryWrapper<>();
        qw.eq("slot_id" , slotId);
        qw.eq("report_date" , date);

        QueryWrapper<ReportConfluence> qwrc = new QueryWrapper<>();
        qwrc.eq("channel_id" , channelId);
        qwrc.eq("report_date" , date);

        ReportDetail reportDetail = reportDetailMapper.selectOne(qw);
        ReportConfluence reportConfluence = reportConfluenceService.getBaseMapper().selectOne(qwrc);

        if (!(reportDetail == null || reportDetail.getIsRight() == 2) && !(reportConfluence == null || reportConfluence.getIsRight() == 2 && reportConfluence.getIsAccount() == 1) ){
            String slotName = slotInfoMapper.selectOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId,slotId)).getSlotName();
            String dspName = userDspMapper.selectById(reportLedgerMapper.selectById(reportId).getDspId()).getDspName();
            String dspSlotName = slotDspMapper.selectById(reportLedgerMapper.selectById(reportId).getDspSlotId()).getDspSlotName();
            log.info("结算数据管理 DSP名称：{}、DSP广告位：{}、广告编号：{}、广告名称：{} 非未对账状态或已结算状态，不执行修改！",dspName , dspSlotName , slotId , slotName);
            throw new ServiceException("结算数据管理 DSP名称：{"+dspName+"}、DSP广告位：{"+dspSlotName+"}、广告编号：{"+slotId+"}、广告名称：{"+slotName+"} 的数据非未对账状态或已结算状态，不执行修改！");
        }
    }

    public static void main(String[] args) {
//        String date = "2022022202".toString().substring(0, "2022022202".toString().length() - 2);
//        System.out.println(date);

        System.out.println(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MONTHS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR))));

    }

//    public void saveTheAggregationDetail(){
//        Integer reportData = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MONTHS)
//                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR)));
//
//        List<ReportDetail> reportDetails = new ArrayList<>();
//        for (ReportLedger reportLedger : reportLedgerMapper.listTheAggregationDetail(reportData)){
//            reportDetails.add(
//                    ReportDetail.builder()
//                            .reportDate(reportLedger.getReportDate())
//                            .slotId(reportLedger.getSlotId())
//                            .dspSlotId(reportLedger.getDspSlotId())
//                            .channelId(reportLedger.getChannelId())
//                            .dspId(reportLedger.getDspId())
//                            .clkSmt(reportLedger.getClkSmtExpected())
//                            .clkSmtExpected(reportLedger.getClkSmtExpected())
//                            .showSmt(reportLedger.getShowSmtExpected())
//                            .showSmtExpected(reportLedger.getShowSmtExpected())
//                            .settleWay(reportLedger.getSettleWay())
//                            .expenses(reportLedger.getExpensesExpected())
//                            .expensesExpected(reportLedger.getExpensesExpected())
//                            .channelId(reportLedger.getChannelId())
//                            //默认未对账
//                            .isRight(1)
//                            .build()
//            );
//        }
//        reportDetailService.saveBatch(reportDetails);
//
//
//    }
    @Deprecated
    public void coverDetailData(Integer slotId, Integer reportDate){
        //设置时间 应为 前端传入的日期条件是到天，在 Detail 表中日期是到月 所以截掉 后两位
        String date = reportDate.toString().substring(0, reportDate.toString().length() - 2);

        QueryWrapper<ReportDetail> qw = new QueryWrapper<>();
        qw.eq("slot_id" , slotId);
        qw.eq("report_date" , date);

        //无论执行展示或者取消展示 都先删除的方法
        reportDetailMapper.delete(qw);

        ReportLedger reportLedger = reportLedgerMapper.slotShowSum(slotId, Integer.parseInt(date));

        if (Objects.nonNull(reportLedger)){
            log.info("结算数据管理 ”添加展示/修改（add）“ ,数据：{}", JSON.toJSONString(reportLedger));
            ReportDetail addRD = ReportDetail.builder()
                    //截取掉后两位数  变成月份添加
                    .reportDate(reportLedger.getReportDate())
                    .slotId(reportLedger.getSlotId())
                    .clkSmt(reportLedger.getClkSmtExpected())
                    .clkSmtExpected(reportLedger.getClkSmtExpected())
                    .showSmt(reportLedger.getShowSmtExpected())
                    .showSmtExpected(reportLedger.getShowSmtExpected())
                    .settleWay(reportLedger.getSettleWay())
                    .expenses(reportLedger.getExpensesExpected())
                    .expensesExpected(reportLedger.getExpensesExpected())
                    .channelId(reportLedger.getChannelId())
                    //默认未结算
                    .isRight(2)
                    .build();
            reportDetailMapper.insert(addRD);
        }

//        if (Objects.nonNull(reportLedger) && Objects.nonNull(reportDetail)){
//            log.info("结算数据管理 ”添加展示/修改（add）“ ,数据：{}", JSON.toJSONString(reportLedger));
//            ReportDetail addRD = ReportDetail.builder()
//                    //截取掉后两位数  变成月份添加
//                    .reportDate(Integer.parseInt(reportLedger.getReportDate().toString().substring(0, reportLedger.getReportDate().toString().length() - 2)))
//                    .slotId(reportLedger.getSlotId())
//                    .clkSmt(reportLedger.getClkSmtExpected() + reportDetail.getClkSmtExpected())
//                    .clkSmtExpected(reportLedger.getClkSmtExpected() + reportDetail.getClkSmtExpected())
//                    .showSmt(reportLedger.getShowSmtExpected() + reportDetail.getShowSmtExpected())
//                    .showSmtExpected(reportLedger.getShowSmtExpected() + reportDetail.getShowSmtExpected())
//                    .settleWay(reportLedger.getSettleWay())
//                    .expenses(reportLedger.getExpensesExpected().add(reportDetail.getExpensesExpected()))
//                    .expensesExpected(reportLedger.getExpensesExpected().add(reportDetail.getExpensesExpected()))
//                    .channelId(reportLedger.getChannelId())
//                    //默认未结算
//                    .isRight(2)
//                    .build();
//            reportDetailMapper.update(addRD, qw);
//        }else if (Objects.nonNull(reportLedger)){
//            log.info("结算数据管理 ”添加展示/修改（add）“ ,数据：{}", JSON.toJSONString(reportLedger));
//            ReportDetail addRD = ReportDetail.builder()
//                    //截取掉后两位数  变成月份添加
//                    .reportDate(Integer.parseInt(reportLedger.getReportDate().toString().substring(0, reportLedger.getReportDate().toString().length() - 2)))
//                    .slotId(reportLedger.getSlotId())
//                    .clkSmt(reportLedger.getClkSmtExpected())
//                    .clkSmtExpected(reportLedger.getClkSmtExpected())
//                    .showSmt(reportLedger.getShowSmtExpected())
//                    .showSmtExpected(reportLedger.getShowSmtExpected())
//                    .settleWay(reportLedger.getSettleWay())
//                    .expenses(reportLedger.getExpensesExpected())
//                    .expensesExpected(reportLedger.getExpensesExpected())
//                    .channelId(reportLedger.getChannelId())
//                    //默认未结算
//                    .isRight(2)
//                    .build();
//            reportDetailMapper.insert(addRD);
//        }
    }


    @Deprecated
    public void coverData(String reportDates , Integer channelId) {

        String reportDate = reportDates.substring(0, reportDates.length() - 2);

        QueryWrapper<ReportConfluence> qw = new QueryWrapper<>();
        qw.eq("channel_id", channelId);
        qw.eq("report_date", reportDate);

        reportConfluenceService.getBaseMapper().delete(qw);

        ReportConfluence reportConfluence = reportDetailMapper.mergeDetailData(channelId , Integer.parseInt(reportDate));

        if (Objects.nonNull(reportConfluence)){
            ReportConfluence reportConfluenceData = ReportConfluence.builder()
                    .channelId(reportConfluence.getChannelId())
                    .channelName(reportConfluence.getChannelName())
                    .reportDate(reportConfluence.getReportDate())
                    .showSmt(reportConfluence.getShowSmtExpected())
                    .showSmtExpected(reportConfluence.getShowSmtExpected())
                    .clkSmt(reportConfluence.getClkSmtExpected())
                    .clkSmtExpected(reportConfluence.getClkSmtExpected())
                    .expenses(reportConfluence.getExpensesExpected())
                    .expensesExpected(reportConfluence.getExpensesExpected())
                    .isRight(reportConfluence.getIsRight() == 0 || reportConfluence.getIsRight() == 2 ? reportConfluence.getIsRight() : 1)
                    .isTicket(1)
                    .isAccount(1)
                    .build();
            reportConfluenceService.getBaseMapper().insert(reportConfluenceData);
        }
    }




}
