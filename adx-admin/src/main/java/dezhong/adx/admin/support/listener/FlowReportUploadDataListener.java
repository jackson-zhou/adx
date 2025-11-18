package com.dezhong.adx.admin.support.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.dezhong.adx.admin.bean.ConfigureTrafficInBatchesData;
import com.dezhong.adx.admin.bean.LedgerReportUploadData;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.entity.SlotFlow;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ApplicationUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Created by Szl on 2021/10/17 9:28
 *
 * @author Hasee
 */
@Slf4j
public class FlowReportUploadDataListener extends AnalysisEventListener<ConfigureTrafficInBatchesData> {
    public List<String> message = new ArrayList<>();
    private final List<SlotFlow> list = new ArrayList<>();
    private final SlotFlowService slotFlowService;
    private final TokenService tokenService;

    public FlowReportUploadDataListener() {
        slotFlowService = ApplicationUtil.getBean(SlotFlowService.class);
        tokenService = ApplicationUtil.getBean(TokenService.class);
    }


    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data one row value. Is is same as {@link AnalysisContext#readRowHolder()}
     */
    @Override
    public void invoke(ConfigureTrafficInBatchesData data, AnalysisContext context) {
        list.add(createEntity(data));
    }

    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        try {
            log.info("所有数据解析完成,数据：{}", JSON.toJSONString(list));


            // 格式化时间
            SimpleDateFormat sdf = new SimpleDateFormat();
            // a为am/pm的标记
            sdf.applyPattern("yyyy-MM-dd HH:mm:ss");
            // 获取当前时间
            Date date = new Date();

            String time = sdf.format(date);

            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            List<SlotFlow> slotFlowList = new ArrayList<>();
            for (SlotFlow slotFlow : list){
                slotFlowList.add(
                        SlotFlow.builder()
                                .slotId(slotFlow.getSlotId())
                                .dspSlotId(slotFlow.getDspSlotId())
                                .flowSize(slotFlow.getFlowSize())
                                .flowType(slotFlow.getFlowType())
                                .channelBidfloor(slotFlow.getChannelBidfloor())
                                .startTime(slotFlow.getStartTime())
                                .endTime(slotFlow.getEndTime())
                                .profitRate(slotFlow.getProfitRate())
                                .dspBidfloor(0)
                                .putTime("0(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)|1(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)|2(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)|3(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)|4(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)|5(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)|6(00|01|02|03|04|05|06|07|08|09|10|11|12|13|14|15|16|17|18|19|20|21|22|23)")

                                .build()
                );
            }


            System.out.println(JSON.toJSONString(slotFlowList));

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


    private SlotFlow createEntity(ConfigureTrafficInBatchesData data) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        log.info("导入批量配置流量数据为：{},导入者：{}", JSON.toJSONString(data), loginRes.getUser().getAccountName());

        return SlotFlow.builder()
                .flowType(data.getFlowType())
                .flowSize(data.getFlowSize())
                .slotId(data.getSlotId())
                .dspSlotId(data.getDspSlotId())
                .channelBidfloor(data.getChannelBidfloor())
                .startTime(data.getStartTime())
                .endTime(data.getEndTime())
                .build();
    }
}
