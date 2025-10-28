package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/10/15 10:58
 */
@Data
public class DistMergeRes {
    @ApiModelProperty("时间")
    private Integer timeHour;

    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("广告位Id")
    private Integer slotId;

    @ApiModelProperty("DSP广告位Id")
    private Integer dspSlotId;

    @ApiModelProperty("渠道Id")
    private Integer channelId;

    @ApiModelProperty("DSP ID")
    private Integer dspId;

    @ApiModelProperty("展示数")
    private Integer uniShowSmt;

    @ApiModelProperty("点击数")
    private Integer uniAdsSmt;

    @ApiModelProperty("下载数")
    private Integer uniAisSmt;

    @ApiModelProperty("有效下载完成")
    private Integer uniAdeSmt;

    @ApiModelProperty("收入")
    private BigInteger basePrice;

    @ApiModelProperty("支出")
    private BigInteger realBidPrice;
}
