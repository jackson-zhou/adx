package com.dezhong.adx.admin.support.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.admin.bean.ChannelSlotExcel;
import com.dezhong.adx.admin.controller.bean.req.slot.AddChannelSlotReq;
import com.dezhong.adx.admin.dao.entity.AppInfo;
import com.dezhong.adx.admin.dao.mapper.UserChannelMapper;
import com.dezhong.adx.admin.service.wrapper.slot.AppInfoService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ApplicationUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ChannelSlotDataListener extends AnalysisEventListener<ChannelSlotExcel> {

    // 存放excel中的数据集合。
    List<ChannelSlotExcel> list = new ArrayList<ChannelSlotExcel>();


    // 保存数据的服务。 存放解析信息的集合。
    public List<String> message = new ArrayList<>();

    // 服务操作数据库。
    private final AppInfoService appInfoService;
    private final SlotInfoService slotInfoService;
    private final UserChannelMapper userChannelMapper;
    private final List<Integer> channelIds;

    // 构造给属性赋值。
    public ChannelSlotDataListener() {
        appInfoService = ApplicationUtil.getBean(AppInfoService.class);
        slotInfoService = ApplicationUtil.getBean(SlotInfoService.class);
        userChannelMapper = ApplicationUtil.getBean(UserChannelMapper.class);
        channelIds = userChannelMapper.selectIdList();
    }

    /**
     * 这个每一条数据解析都会来调用
     */
    @Override
    public void invoke(ChannelSlotExcel data, AnalysisContext context) {
        if (channelIds.contains(data.getChannelId()) && StringUtils.hasText(data.getAppBundle())) {
            list.add(data);
        }else {
            throw new ServiceException("第"+context.readRowHolder().getRowIndex()+"行渠道不存在或包名未填写");
        }
    }

    /**
     * 所有数据解析完成了 都会来调用
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        for (ChannelSlotExcel item : list) {
            // 判断应用是否存在。
            AppInfo appTarget;
            List<AppInfo> list = appInfoService.list(new LambdaQueryWrapper<AppInfo>()
                    .eq(AppInfo::getChannelId, item.getChannelId())
                    .eq(AppInfo::getAppType, matchAppType(item.getAdType()))
                    .eq(AppInfo::getAppBundle, item.getAppBundle())); // 根据 包+渠道+类型
            if (list.size() == 0) {
                // 新增
                AppInfo app = AppInfo.builder()
                        .channelId(item.getChannelId())
                        .appBundle(item.getAppBundle())
                        .appName(item.getAppName())
                        .appUrl(StringUtils.hasText(item.getAppUrl()) ? item.getAppUrl() : " ")
                        .appType(matchAppType(item.getAdType()))
                        .isEnable(0)
                        .build();
                appInfoService.save(app);
                appTarget = app;
            } else {
                appTarget = list.stream().findFirst().get();
            }
            // 创建广告位对象
            AddChannelSlotReq addChannelSlotReq = AddChannelSlotReq.builder()
                    .channelId(appTarget.getChannelId())
                    .appId(appTarget.getAppId())
                    .slotName(item.getSlotName())
                    .slotTypeId(matchSlotType(item.getSlotType()))
                    .billingType(matchBillingType(item.getBillingType()))
                    .settlementType(matchSettlementType(item.getSettlementType()))
                    .lowPrice(StringUtils.hasText(item.getLowPrice()) ? Double.parseDouble(item.getLowPrice()) : 0)
                    .isDp(matchWhether(item.getDp()))
                    .isDownload(matchWhether(item.getDown()))
                    .mapSlotId(item.getMapSlotId())
                    .build();
            // 新增广告位
            Integer slotId = slotInfoService.addChannelSlot(addChannelSlotReq, 2, item.getChannelId());
        }
    }

    // 解析异常被调用。
    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        log.error("解析失败:{}", exception.getMessage(), exception);
        if (exception instanceof ExcelDataConvertException) {
            ExcelDataConvertException excelDataConvertException = (ExcelDataConvertException) exception;
            log.error("第{}行，第{}列解析异常", excelDataConvertException.getRowIndex(), excelDataConvertException.getColumnIndex());
            message.add("第{"+excelDataConvertException.getRowIndex()+"}行，第{"+excelDataConvertException.getColumnIndex()+"}列解析异常，可能存在空格，或者数据格式不合法！");
        }else {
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

    // 匹配计费方式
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

    // 匹配结算方式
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

    // 匹配是否
    private Integer matchWhether(String whether) {
        if ("否".equals(whether)) {
            return 1;
        }
        return 0;
    }

    // 匹配应用类型
    private Integer matchAppType(String adType) {
        if ("IOS".equals(adType)) {
            return 2;
        }
        return 1;
    }


}
