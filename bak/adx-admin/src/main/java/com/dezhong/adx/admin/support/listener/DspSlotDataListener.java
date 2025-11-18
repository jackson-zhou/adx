package com.dezhong.adx.admin.support.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.dezhong.adx.admin.bean.DspSlotExcel;
import com.dezhong.adx.admin.controller.bean.req.slot.AddDspSlotInfoReq;
import com.dezhong.adx.admin.dao.mapper.UserDspMapper;
import com.dezhong.adx.admin.service.wrapper.slot.DspService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ApplicationUtil;
import com.dezhong.adx.admin.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class DspSlotDataListener extends AnalysisEventListener<DspSlotExcel> {

    // 存放excel中的数据集合。
    List<DspSlotExcel> list = new ArrayList<>();


    // 保存数据的服务。 存放解析信息的集合。
    public List<String> message = new ArrayList<>();

    // 服务操作数据库。
    private final UserDspMapper userDspMapper;
    private final List<Integer> dspIds;
    private final DspService dspService;

    // 构造给属性赋值。
    public DspSlotDataListener() {
        userDspMapper = ApplicationUtil.getBean(UserDspMapper.class);
        dspIds = userDspMapper.selectIdList();
        dspService = ApplicationUtil.getBean(DspService.class);
    }

    /**
     * 这个每一条数据解析都会来调用
     */
    @Override
    public void invoke(DspSlotExcel data, AnalysisContext context) {
        if ( StringUtils.hasText(data.getDspId().toString()) && dspIds.contains(data.getDspId())
                && StringUtils.hasText(data.getDspSlotName())
                && StringUtil.hasText(data.getSlotType())
                && StringUtils.hasText(data.getBillingType())
                && StringUtils.hasText(data.getSettlementType())
                && StringUtils.hasText(data.getTag())
                && StringUtils.hasText(data.getAppName())
                && StringUtils.hasText(data.getAppBundle())
                && StringUtils.hasText(data.getAppVer())
        ) {
            list.add(data);
        }else {
            throw new ServiceException("第"+context.readRowHolder().getRowIndex()+"行数据异常");
        }
    }

    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        for (DspSlotExcel data : list) {
            AddDspSlotInfoReq addDspSlotInfoReq = AddDspSlotInfoReq.builder()
                    .dspSlotName(data.getDspSlotName())
                    .dspSlotCode(data.getDspSlotCode())
                    .dspId(data.getDspId())
                    .slotTypeId(matchSlotType(data.getSlotType()))
                    .billingType(matchBillingType(data.getBillingType()))
                    .settlementType(matchSettlementType(data.getSettlementType()))
                    .tag(data.getTag())
                    .appName(data.getAppName())
                    .appBundle(data.getAppBundle())
                    .appVer(data.getAppVer())
                    .build();
            if (StringUtils.hasText(data.getCpmPrice()) && isNumeric(data.getCpmPrice())){
                addDspSlotInfoReq.setCpmPrice(Double.parseDouble(data.getCpmPrice()));
            }
            if (StringUtils.hasText(data.getDspSlotExt())){
                addDspSlotInfoReq.setDspSlotExt(data.getDspSlotExt());
            }
            dspService.addDspSlotInfo(addDspSlotInfoReq);
        }
    }

    public static boolean isNumeric(String str) {
        try {
            new BigDecimal(str);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    // 解析异常被调用。
    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        log.error("解析失败:{}", exception.getMessage(), exception);
        if (exception instanceof ExcelDataConvertException) {
            ExcelDataConvertException excelDataConvertException = (ExcelDataConvertException) exception;
            log.error("第{}行，第{}列解析异常", excelDataConvertException.getRowIndex(), excelDataConvertException.getColumnIndex());
            message.add("第{"+excelDataConvertException.getRowIndex()+"}行，第{"+excelDataConvertException.getColumnIndex()+"}列解析异常，可能存在空格，或者数据格式不合法！");
        } else {
            message.add(context.readSheetHolder().getSheetName() + "导入失败，异常：" + exception.getMessage());
        }
        throw exception;
    }

    // 匹配广告类型
    private Integer matchSlotType(String slotType) {
        switch (slotType) {
            case "横幅":
                return 1;
            case "开屏":   // 信息流
                return 2;
            case "插屏":
                return 3;
            case "原生":
                return 4;
            default:
                return 5;
        }
    }

    // 匹配预算类型(计费方式）
    private Integer matchBillingType(String billingType) {
        switch (billingType) {
            case "CPD":
                return 1;
            case "CPA":
                return 2;
            default:
                return 0;
        }
    }

    // 匹配合作模式(结算方式)
    private Integer matchSettlementType(String settlementType) {
        switch (settlementType) {
            case "分成":
                return 1;
            case "RTB":
                return 2;
            default:
                return 0;
        }
    }

    // 匹配应用类型
    private Integer matchAppType(String adType) {
        if ("IOS".equals(adType)) {
            return 2;
        }
        return 1;
    }


}
