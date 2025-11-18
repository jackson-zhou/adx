package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * @author by cjf on 2022/01/05.
 */
@Data
public class ChannelSlotExcel {
    @ExcelProperty("渠道编号")
    private Integer channelId;
    @ExcelProperty("应用包名")
    private String appBundle;
    @ExcelProperty("应用名称")
    private String appName;
    @ExcelProperty("平台")
    private String adType;
    @ExcelProperty("下载地址")
    private String appUrl;
    @ExcelProperty("广告位名称")
    private String slotName;
    @ExcelProperty("广告位类型")
    private String slotType;
    @ExcelProperty("计费方式")
    private String billingType;
    @ExcelProperty("结算方式")
    private String settlementType;
    @ExcelProperty("底价(单位：分)")
    @NumberFormat("#.##")
    private String lowPrice;
    @ExcelProperty("是否支持dp上报")
    private String dp;
    @ExcelProperty("是否支持下载")
    private String down;

    @ExcelProperty("映射ID")
    private String mapSlotId;
}