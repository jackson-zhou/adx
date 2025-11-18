package com.dezhong.adx.admin.support.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.admin.bean.ChannelAdSlotCreation;
import com.dezhong.adx.admin.controller.bean.req.slot.AddChannelSlotReq;
import com.dezhong.adx.admin.dao.entity.AppInfo;
import com.dezhong.adx.admin.service.wrapper.slot.AppInfoService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.util.ApplicationUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author by cjf on 2022/01/05.
 */
@Slf4j
public class ChannelAdSlotCreationListener extends AnalysisEventListener<ChannelAdSlotCreation> {

    public List<String> message = new ArrayList<>();
    private final List<ChannelAdSlotCreation> list = new ArrayList<>();
    private final AppInfoService appInfoService;
    private final SlotInfoService slotInfoService;

    public ChannelAdSlotCreationListener() {
        appInfoService = ApplicationUtil.getBean(AppInfoService.class);
        slotInfoService = ApplicationUtil.getBean(SlotInfoService.class);
    }

    /**
     * 这个每一条数据解析都会来调用
     *
     * @param data one row value. Is is same as {@link AnalysisContext#readRowHolder()}
     */
    @Override
    public void invoke(ChannelAdSlotCreation data, AnalysisContext context) {
        list.add(data);
    }

    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        try {
            log.info("所有数据解析完成,数据：{}", JSON.toJSONString(list));

            for (ChannelAdSlotCreation item : list) {
                AppInfo appTarget;
                AppInfo checkApp = appInfoService.getOne(new LambdaQueryWrapper<AppInfo>()
                        .eq(AppInfo::getChannelId, item.getChannelId())
                        .eq(AppInfo::getAppType, matchAdType(item.getAdType()))
                        .eq(AppInfo::getAppName, item.getAppName()));
                if (checkApp == null) {
                    // 新增
                    AppInfo app = AppInfo.builder()
                            .channelId(item.getChannelId())
                            .appBundle(StringUtils.hasText(item.getAppBundle()) ? item.getAppBundle() : " ")
                            .appName(item.getAppName())
                            .appUrl(StringUtils.hasText(item.getAppUrl()) ? item.getAppUrl() : " ")
                            .appType(matchAdType(item.getAdType()))
                            .isEnable(0)
                            .build();
                    appInfoService.save(app);
                    appTarget = app;
                } else {
                    appTarget = checkApp;
                }

                AddChannelSlotReq addChannelSlotReq = AddChannelSlotReq.builder()
                        .appId(appTarget.getAppId())
                        .slotName(item.getSlotName())
                        .slotTypeId(matchSlotType(item.getSlotType()))
                        .billingType(matchBillingType(item.getBillingType()))
                        .settlementType(matchSettlementType(item.getSettlementType()))
                        .lowPrice(StringUtils.hasText(item.getLowPrice()) ? Double.parseDouble(item.getLowPrice()) : 0)
                        .isDp(matchWhether(item.getDp()))
                        .isDownload(matchWhether(item.getDown()))
                        .build();
                // 新增广告位
                Integer slotId = slotInfoService.addChannelSlot(addChannelSlotReq, 0, item.getChannelId());
                message.add(String.format("应用编号：%s,广告位编号：%s,广告位名称：%s", appTarget.getAppId(), slotId, item.getSlotName()));
            }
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
        message.clear();
        message.add(context.readSheetHolder().getSheetName() + "导入失败，异常：" + exception.getMessage());
        throw exception;
    }

    private Integer matchSlotType(String slotType) {
        switch (slotType) {
            case "开屏":
                return 2;
            case "原生":
                return 4;
            case "插屏":
                return 3;
            case "Banner":
                return 1;
            case "激励视频":
                return 5;
            default:
                return 0;
        }
    }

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

    private Integer matchWhether(String whether) {
        if ("否".equals(whether)) {
            return 1;
        }
        return 0;
    }

    private Integer matchAdType(String adType) {
        if ("IOS".equals(adType)) {
            return 2;
        }
        return 1;
    }
}
