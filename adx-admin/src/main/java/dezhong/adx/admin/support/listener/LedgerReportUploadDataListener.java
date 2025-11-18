package com.dezhong.adx.admin.support.listener;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.dezhong.adx.admin.bean.LedgerReportUploadData;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.entity.SlotInfo;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ApplicationUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Szl on 2021/10/17 9:28
 *
 * @author Hasee
 */
@Slf4j
public class LedgerReportUploadDataListener extends AnalysisEventListener<LedgerReportUploadData> {
    public List<String> message = new ArrayList<>();
    public List<String> testMessage = new ArrayList<>();
    private final List<ReportLedger> list = new ArrayList<>();
    private final KnotDateService knotDateService;
    private final SlotInfoService slotInfoService;
    private final TokenService tokenService;

    public LedgerReportUploadDataListener() {
        knotDateService = ApplicationUtil.getBean(KnotDateService.class);
        slotInfoService = ApplicationUtil.getBean(SlotInfoService.class);
        tokenService = ApplicationUtil.getBean(TokenService.class);
    }


    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data one row value. Is is same as {@link AnalysisContext#readRowHolder()}
     */
    @Override
    public void invoke(LedgerReportUploadData data, AnalysisContext context) {
        list.add(createEntity(data));
    }

    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        try {
            log.info("所有数据解析完成,数据：{}", JSON.toJSONString(list));
            List<ReportLedger> updateListData = new ArrayList<>();


//            // 格式化时间
//            SimpleDateFormat sdf = new SimpleDateFormat();
//            // a为am/pm的标记
//            sdf.applyPattern("yyyy-MM-dd HH:mm:ss");
//            // 获取当前时间
//            Date date = new Date();
//
//            String time = sdf.format(date);

            String time = LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS));

            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());

            for (ReportLedger rl : list) {
                ReportLedger reportLedger = knotDateService.getBaseMapper().selectById(rl.getReportId());
                if (rl.getSlotId().equals(reportLedger.getSlotId()) && rl.getDspId().equals(reportLedger.getDspId()) && rl.getDspSlotId().equals(reportLedger.getDspSlotId()) && rl.getChannelId().equals(reportLedger.getChannelId())) {
                    log.info("结算编号为：{},未展示的数据执行修改！修改前数据：{}\n,修改者：{},时间{}", rl.getReportId(), JSON.toJSONString(reportLedger), loginRes.getUser().getAccountName(), time);
                    if (reportLedger.getIsShow() == 0) {
                        rl.setImporterName(loginRes.getUser().getAccountName());
                        rl.setImporterTime(time);
                        rl.setSlotId(null);
                        rl.setDspId(null);
                        rl.setDspSlotId(null);
                        rl.setChannelId(null);
                        updateListData.add(rl);
                    } else {
                        log.info("结算编号为：{},的数据已展示，未执行修改！\n", rl.getReportId());
                        message.add("结算广告名称为：{" + slotInfoService.getBaseMapper()
                                .selectOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId,rl.getSlotId())).getSlotName() + "}，的数据已展示，未执行修改！<br />");
                    }
                }else {
                    testMessage.add("分类账报表编号：{"+rl.getReportId()+"} 校验有误，请检查后重试，广告名称为：{" + slotInfoService.getBaseMapper()
                            .selectOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId,rl.getSlotId())).getSlotName() + "}，请注意检查对应的渠道编号，Dsp编号，Dsp广告位编号，渠道广告位编号是否匹配！ <br />");
                }
//                QueryWrapper<ReportLedger> wrapper= new QueryWrapper<>();
//                wrapper.eq("slot_id", rl.getSlotId());
//                wrapper.eq("report_date", rl.getReportDate());
//
//                List<ReportLedger> reportLedgers = knotDateService.list(wrapper);
//                for (ReportLedger rl2 : reportLedgers){
//                    if(rl2.getSlotId().equals(rl.getSlotId()) && rl2.getReportDate().equals(rl.getReportDate()) && !rl2.getIsShow().equals(1)){
//                        log.info("广告编号为：{},时间为:{},未展示的数据执行修改！修改前数据：{}", rl2.getSlotId() , rl2.getReportDate() , rl2);
//                        updateListData.add(rl);
//                    }else {
//                        message.add("广告编号为：{"+rl2.getSlotId()+"}，时间为:{"+rl2.getReportDate()+"}，的数据已经展示，此数据无法导入修改！程序将继续执行未展示的数据！");
//                        log.info("广告编号为：{},时间为:{},的数据已经展示，此数据无法导入修改！程序将继续执行未展示的数据！", rl2.getSlotId() , rl2.getReportDate());
//                    }
//                }
            }

            log.info("存储数据库成功！");

            knotDateService.updateBatchById(updateListData);


            if (CollectionUtils.isNotEmpty(message)) {
                throw new ServiceException(SystemErrorEnum.IMPORT_DATE_ERROR, String.join("__", message));
            }

            if (CollectionUtils.isNotEmpty(testMessage)){
                throw new ServiceException(SystemErrorEnum.DATA_VERIFICATION_FAILED, String.join("__", testMessage));
            }

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("结算报表数据导入失败:{}", e.getMessage(), e);
            message.add(context.readSheetHolder().getSheetName() + "导入失败");
        } finally {
            list.clear();
        }
    }

    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        log.error("结算报表解析失败:{}", exception.getMessage(), exception);
        if (exception instanceof ExcelDataConvertException) {
            ExcelDataConvertException excelDataConvertException = (ExcelDataConvertException) exception;
            log.error("第{}行，第{}列解析异常", excelDataConvertException.getRowIndex(),
                    excelDataConvertException.getColumnIndex());
            message.add("第{"+excelDataConvertException.getRowIndex()+"}行，第{"+excelDataConvertException.getColumnIndex()+"}列解析异常，可能存在空格，或者数据格式不合法！");
        }
        message.add(context.readSheetHolder().getSheetName() + "导入失败，请检查你的表格数据是否合法，异常：" + exception.getMessage());
        throw exception;
    }


    private ReportLedger createEntity(LedgerReportUploadData data) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        log.info("导入修改数据为：{},导入者：{}", JSON.toJSONString(data), loginRes.getUser().getAccountName());
        BigDecimal expensesExpected = new BigDecimal(data.getExpenses().getData());
        expensesExpected = expensesExpected.multiply(new BigDecimal(10000000));


        BigDecimal incomeExpected = new BigDecimal(data.getIncome());
        incomeExpected = incomeExpected.multiply(new BigDecimal(10000000));

        return ReportLedger.builder()
                .reportId(data.getReportId())
//                .reportDate(data.getReportDate())
//                .slotId(data.getSlotId())
                .slotId(data.getSlotId())
                .dspId(data.getDspId())
                .dspSlotId(data.getDspSlotId())
                .channelId(data.getChannelId())
                .showSmtExpected(new BigDecimal(data.getShowSmtExpected().getData()).intValue())
                .clkSmtExpected(new BigDecimal(data.getClkSmtExpected().getData()).intValue())
//                不丢失精度算法，但是小数点后两位数不得超出四位以上
//                .expensesExpected(new BigInteger(expensesExpected.stripTrailingZeros().toPlainString()))
//                .incomeExpected(new BigInteger(incomeExpected.stripTrailingZeros().toPlainString()))
//              会被四舍五入，小数点后八位
                .expensesExpected(expensesExpected.toBigInteger())
                .incomeExpected(incomeExpected.toBigInteger())

                .dividedInto(data.getDividedInto())
                .deduction(data.getDeduction())
                .build();
    }
}
