package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class GetCpdAppReportRes {

    @ApiModelProperty("日期")
    private Integer reportTime;

    @ApiModelProperty("渠道ID")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("广告位ID")
    private Integer slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;

    @ApiModelProperty("上游Id")
    private Integer dspId;
    @ApiModelProperty("所属上游")
    private String dspName;
    @ApiModelProperty("DSP广告位ID")
    private Integer dspSlotId;
    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;

    @ApiModelProperty("应用名称")
    private String  appName;
    @ApiModelProperty("应用包名")
    private String appBundle;


    @ApiModelProperty("上报时间")
    private Integer timeHour;
    @ApiModelProperty("展示次数")
    private Integer uniShowSmt;
    @ApiModelProperty("下载开始次数")
    private Integer uniAdsSmt;
    @ApiModelProperty("下载完成")
    private Integer uniAdeSmt;
    @ApiModelProperty("安装次数")
    private Integer uniAieSmt;
    @ApiModelProperty("收入")
    private Double basePrice;
    @ApiModelProperty("收入单价")
    private Double receivePrice;
    @ApiModelProperty("支出")
    private Double realBidPrice;
    @ApiModelProperty("结算单价")
    private Double knotPrice;
}
