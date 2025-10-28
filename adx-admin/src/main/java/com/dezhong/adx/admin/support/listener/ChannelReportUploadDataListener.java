package com.dezhong.adx.admin.support.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.dezhong.adx.admin.bean.ChannelReportUploadData;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.service.wrapper.report.ReportService;
import com.dezhong.adx.admin.util.ApplicationUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 模板的读取类
 *
 * @author cjf on 2019/12/04.
 */
@Slf4j
public class ChannelReportUploadDataListener extends AnalysisEventListener<ChannelReportUploadData> {

    public List<String> message = new ArrayList<>();
    private final List<ReportMat> list = new ArrayList<>();
    private final ReportService reportService;

    public ChannelReportUploadDataListener() {
        reportService = ApplicationUtil.getBean(ReportService.class);
    }


    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data one row value. Is is same as {@link AnalysisContext#readRowHolder()}
     */
    @Override
    public void invoke(ChannelReportUploadData data, AnalysisContext context) {
        list.add(createEntity(data));
    }

    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        try {
            log.info("所有数据解析完成,数据：{}", JSON.toJSONString(list));
            reportService.saveBatch(list);
            log.info("存储数据库成功！");
        } catch (Exception e) {
            log.error("渠道数据导入失败:{}", e.getMessage(), e);
            message.add(context.readSheetHolder().getSheetName() + "导入失败");
        } finally {
            list.clear();
        }
    }

    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        log.error("解析失败:{}", exception.getMessage(), exception);
        if (exception instanceof ExcelDataConvertException) {
            ExcelDataConvertException excelDataConvertException = (ExcelDataConvertException) exception;
            log.error("第{}行，第{}列解析异常", excelDataConvertException.getRowIndex(),
                    excelDataConvertException.getColumnIndex());
        }
        message.add(context.readSheetHolder().getSheetName() + "导入失败，异常：" + exception.getMessage());
        throw exception;
    }


    private ReportMat createEntity(ChannelReportUploadData data) {
        int showSmt = StringUtils.hasText(data.getShowSmt()) ? Integer.parseInt(data.getShowSmt()) : 0;
        int clkSmt = StringUtils.hasText(data.getClkSmt()) ? Integer.parseInt(data.getClkSmt()) : 0;
        BigDecimal winPrice = StringUtils.hasText(data.getIncome()) ? new BigDecimal(data.getIncome()) : new BigDecimal("0");
        BigDecimal auctionPrice = StringUtils.hasText(data.getExpenditure()) ? new BigDecimal(data.getExpenditure()) : new BigDecimal("0");
        winPrice = winPrice.multiply(new BigDecimal("10000000"));
        auctionPrice = auctionPrice.multiply(new BigDecimal("10000000"));
        int timeHour = Integer.parseInt(data.getDate() + "00");
        reportService.update(new LambdaUpdateWrapper<ReportMat>()
                .set(ReportMat::getBidPrice, 0)
                .set(ReportMat::getBasePrice, 0)
                .set(ReportMat::getWinPrice, 0)
                .set(ReportMat::getRealBidPrice, 0)
                .set(ReportMat::getAuctionPrice, 0)
                .set(ReportMat::getBidDspPrice, 0)
                .eq(ReportMat::getChannelId, data.getChannelId())
                .eq(ReportMat::getDspId, data.getDspId())
                .eq(ReportMat::getAppId, data.getAppId())
                .eq(ReportMat::getSlotId, data.getSlotId())
                .eq(ReportMat::getDspSlotId, data.getDspSlotId())
                .between(ReportMat::getTimeHour, data.getDate() + "00", data.getDate() + "23")
        );
        log.info("添加广告位数据日期：{},slotid:{},dspSlotId:{}", data.getDate(), data.getSlotId(), data.getDspSlotId());
        return ReportMat.builder()
                .timeHour(timeHour)
                //.uniShowSmt(showSmt)
                //.showSmt(showSmt)
                //.clkSmt(clkSmt)
                //.uniClkSmt(clkSmt)
                .channelId(data.getChannelId())
                .dspId(data.getDspId())
                .appId(data.getAppId())
                .slotId(data.getSlotId())
                .dspSlotId(data.getDspSlotId())
                .mark(1)
                .winPrice(winPrice.toBigInteger())
                .auctionPrice(auctionPrice.toBigInteger())
                .build();
    }
}
