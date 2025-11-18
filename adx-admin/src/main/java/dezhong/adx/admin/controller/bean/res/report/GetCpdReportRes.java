package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/10/8 11:15
 */
@Data
public class GetCpdReportRes {
    @ApiModelProperty("上游Id")
    private Integer dspId;
    @ApiModelProperty("预算广告位编号")
    private String dspSlotId;
    @ApiModelProperty("预算广告位名称")
    private String dspSlotName;
    @ApiModelProperty("cpc请求数")
    private BigInteger cpcReqSmt;
    @ApiModelProperty("app请求数")
    private BigInteger appReqSmt;
    @ApiModelProperty("所属上游")
    private String dspName;
    @ApiModelProperty("渠道ID")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("广告位ID")
    private Integer slotId;
    @ApiModelProperty("上报时间")
    private Integer timeHour;
    @ApiModelProperty("展示次数")
    private BigInteger uniShowSmt;
    @ApiModelProperty("下载开始次数")
    private BigInteger uniAdsSmt;
    @ApiModelProperty("下载完成")
    private BigInteger uniAdeSmt;
    @ApiModelProperty("安装次数")
    private BigInteger uniAieSmt;
    @ApiModelProperty("收入")
    private Double basePrice;
    @ApiModelProperty("收入单价")
    private Double receivePrice;
    @ApiModelProperty("支出")
    private Double realBidPrice;
    @ApiModelProperty("结算单价")
    private Double knotPrice;
}



