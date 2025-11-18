package com.dezhong.adx.admin.service.impl.report;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.report.DistMergeRes;
import com.dezhong.adx.admin.controller.bean.res.report.MatMergeRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.entity.SlotFlow;
import com.dezhong.adx.admin.dao.entity.SlotInfo;
import com.dezhong.adx.admin.dao.mapper.*;
import com.dezhong.adx.admin.service.wrapper.report.DistMatCoverDataService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Szl on 2021/10/15 9:58
 */
@Slf4j
@Service
public class DistMatCoverDataServiceImpl extends ServiceImpl<ReportLedgerMapper, ReportLedger> implements DistMatCoverDataService {
    @Resource
    private ReportMatMapper reportMatMapper;

    @Resource
    private ReportDistMapper reportDistMapper;

    @Resource
    private DistMatCoverDataService distMatCoverDataService;

    @Resource
    private SlotFlowMapper slotFlowMapper;

    @Resource
    private SlotInfoMapper slotInfoMapper;

    @Resource
    private KnotDateService knotDateService;


    /**
     * 每天合并一次数据Mat表到Ledger中
     *
     * @param timeHour getMatList
     */
    @Override
    @Transactional
    public void getMatList(Integer timeHour) {
        try {
            log.info("覆盖Mat表req:{}", JSON.toJSONString(timeHour));
            List<ReportLedger> list = new ArrayList<>();
            getBaseMapper().delete(new LambdaQueryWrapper<ReportLedger>()
                    .eq(ReportLedger::getSettleWay,1)
                    .eq(ReportLedger::getReportDate,timeHour));
            for (MatMergeRes r : reportMatMapper.getMatList(timeHour)) {
                QueryWrapper<SlotFlow> qw = new QueryWrapper<>();
                qw.eq("slot_id", r.getSlotId());
                qw.eq("dsp_slot_id", r.getDspSlotId());
                SlotFlow slotFlow = slotFlowMapper.selectOne(qw);

                ReportLedger reportLedger = ReportLedger.builder()
                        .reportDate(r.getTimeHour())
                        .channelId(r.getChannelId())
                        .dspId(r.getDspId())
                        .appId(r.getAppId())
                        .slotId(r.getSlotId())
                        .dspSlotId(r.getDspSlotId())
                        .showSmt(r.getUniShowSmt())
                        .clkSmt(r.getUniClkSmt())
//                        .downSmt(r.getAisSmt())
//                        .downSmtExpected(r.getAisSmt())
                        .income(r.getWinPrice())
                        .incomeExpected(r.getWinPrice())
                        .expenses(r.getAuctionPrice())
                        .channelId(r.getChannelId())
                        .settleWay(1)
                        .build();

                if (slotFlow != null) {
                    SlotInfo slotInfo = slotInfoMapper.selectOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId,slotFlow.getSlotId()));

                    reportLedger.setShowSmtExpected(new BigDecimal(slotFlow.getDeduction()).multiply(new BigDecimal(r.getUniShowSmt())).intValue());
                    reportLedger.setClkSmtExpected(new BigDecimal(slotFlow.getDeduction()).multiply(new BigDecimal(r.getUniClkSmt())).intValue());


                    if (slotInfo.getSettlementType() == null){
                        reportLedger.setExpensesExpected(new BigDecimal("1").multiply(new BigDecimal(r.getAuctionPrice())).toBigInteger());
                    }else {
                        if (slotInfo.getSettlementType() == 0) {
                            if (slotInfo.getLowPrice() != null && r.getUniShowSmt() != null){
                                BigDecimal number = new BigDecimal(new BigDecimal(slotFlow.getDeduction()).multiply(new BigDecimal(r.getUniShowSmt())).intValue());
//                                BigDecimal number = new BigDecimal(r.getUniShowSmt().toString());
                                BigDecimal sum = number.divide(new BigDecimal("1000"), 4, RoundingMode.DOWN);
                                //此处 为何只乘以 100000 因为在 前面 getLowPrice 乘以 100了是因为是分了，所以此处乘以100000 就对了
                                reportLedger.setExpensesExpected(new BigDecimal(sum.multiply(new BigDecimal(slotInfo.getLowPrice().toString())).toString()).multiply(new BigDecimal("100000")).toBigInteger());
                            }else {
                                reportLedger.setExpensesExpected(new BigDecimal("1").multiply(new BigDecimal(r.getAuctionPrice())).toBigInteger());
                            }
                        } else if (slotInfo.getSettlementType() == 1) {
                            reportLedger.setExpensesExpected(new BigDecimal(slotFlow.getDividedInto()).multiply(new BigDecimal(r.getAuctionPrice())).toBigInteger());
                        } else {
                            reportLedger.setExpensesExpected(new BigDecimal("1").multiply(new BigDecimal(r.getAuctionPrice())).toBigInteger());
                        }
                    }


                    reportLedger.setDividedInto(slotFlow.getDividedInto());
                    reportLedger.setDeduction(slotFlow.getDeduction());
                } else {
                    reportLedger.setShowSmtExpected(new BigDecimal("1").multiply(new BigDecimal(r.getUniShowSmt())).intValue());
                    reportLedger.setClkSmtExpected(new BigDecimal("1").multiply(new BigDecimal(r.getUniClkSmt())).intValue());
                    reportLedger.setExpensesExpected(new BigDecimal("1").multiply(new BigDecimal(r.getAuctionPrice())).toBigInteger());
                    reportLedger.setDividedInto("1");
                    reportLedger.setDeduction("1");
                }


                list.add(reportLedger);
            }
            distMatCoverDataService.saveBatch(list);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_MAT_LIST, e);
        }
    }


    /**
     * 每天合并一次数据Dist表到Ledger中
     *
     * @param timeHour getDistList
     */
    @Override
    @Transactional
    public void getDistList(Integer timeHour) {
        try {
            log.info("覆盖Dist表req:{}", JSON.toJSONString(timeHour));
            List<ReportLedger> list = new ArrayList<>();
            getBaseMapper().delete(new LambdaQueryWrapper<ReportLedger>()
                    .eq(ReportLedger::getSettleWay,2)
                    .eq(ReportLedger::getReportDate,timeHour));
            for (DistMergeRes d : reportDistMapper.getDistList(timeHour)) {
                QueryWrapper<SlotFlow> qw = new QueryWrapper<>();
                qw.eq("slot_id", d.getSlotId());
                qw.eq("dsp_slot_id", d.getDspSlotId());
                SlotFlow slotFlow = slotFlowMapper.selectOne(qw);

                ReportLedger reportLedger = ReportLedger.builder()
                        .reportDate(d.getTimeHour())
                        .channelId(d.getChannelId())
                        .dspId(d.getDspId())
                        .appId(d.getAppId())
                        .slotId(d.getSlotId())
                        .dspSlotId(d.getDspSlotId())
                        .showSmt(d.getUniShowSmt())
                        .clkSmt(d.getUniAdeSmt())
//                        .downSmt(d.getUniAisSmt())    去掉下载
//                        .downSmtExpected(d.getUniAisSmt())
                        .income(d.getBasePrice())
                        .incomeExpected(d.getBasePrice())
                        .expenses(d.getRealBidPrice())
                        .channelId(d.getChannelId())
                        .showSmtExpected(d.getUniShowSmt())
                        .clkSmtExpected(d.getUniAdeSmt())
                        .dividedInto(slotFlow != null ? slotFlow.getDividedInto() != null ? slotFlow.getDividedInto() : "1" : "1")
                        .deduction(slotFlow != null ? slotFlow.getDeduction() != null ? slotFlow.getDeduction() : "1" : "1")
                        .expensesExpected(new BigInteger(String.valueOf(d.getRealBidPrice())))
                        .settleWay(2)
                        .build();
                list.add(reportLedger);
            }
            distMatCoverDataService.saveBatch(list);
            //覆盖完数据之后 自动展示
            /**
            List<IsShowLedgerReq> ledgerReqs = new ArrayList<>();
            for (ReportLedger reportLedger : list){
                if (reportLedger != null){
                    ledgerReqs.add(
                            IsShowLedgerReq.builder()
                                    .reportId(reportLedger.getReportId())
                                    .reportDate(reportLedger.getReportDate())
                                    .appId(reportLedger.getAppId())
                                    .channelId(reportLedger.getChannelId())
                                    .dspId(reportLedger.getDspId())
                                    .dspSlotId(reportLedger.getDspSlotId())
                                    .slotId(reportLedger.getSlotId())
                                    .isShow(1)
                                    .token("")
                                    .build()
                    );
                }
            }
            if (CollectionUtil.isNotEmpty(ledgerReqs)){
                knotDateService.isShowLedger(ledgerReqs);
            }
             */
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_DIST_LIST, e);
        }
    }

}
