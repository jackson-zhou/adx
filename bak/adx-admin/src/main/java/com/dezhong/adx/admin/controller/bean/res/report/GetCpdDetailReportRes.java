package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/8 11:15
 */
@Data
public class GetCpdDetailReportRes {
    @ApiModelProperty("上游Id")
    private Integer dspId;
    @ApiModelProperty("所属上游")
    private String dspName;
    @ApiModelProperty("渠道ID")
    private Integer channelId;
    @ApiModelProperty("预算广告位Code")
    private String dspSlotCode;
    @ApiModelProperty("预算广告位名称")
    private String dspSlotName;
    @ApiModelProperty("App请求数")
    private Integer appReqSmt;
    @ApiModelProperty("cpc请求数")
    private Integer cpcReqSmt;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("广告位ID")
    private Integer slotId;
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



