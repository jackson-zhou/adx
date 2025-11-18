package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * Created by Szl on 2021/10/14 19:27
 */
@Data
public class MatMergeRes {
    @ApiModelProperty("时间")
    private Integer timeHour;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("DSOID")
    private Integer dspId;

    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("广告ID")
    private Integer slotId;

    @ApiModelProperty("DSP 广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty("展示数")
    private Integer uniShowSmt;

    @ApiModelProperty("点击数")
    private Integer uniClkSmt;

    @ApiModelProperty("下载数")
    private Integer aisSmt;

    @ApiModelProperty("收入")
    private BigInteger winPrice;

    @ApiModelProperty("支出")
    private BigInteger auctionPrice;



















//    @ApiModelProperty("数据对应的上报请求时间(小时)")
//    private Integer timeHour;
//    @ApiModelProperty("Channel编号")
//    private Integer channelId;
//    @ApiModelProperty("DSP编号")
//    private Integer dspId;
//    @ApiModelProperty("应用编号")
//    private Integer appId;
//    @ApiModelProperty("广告位编号")
//    private Integer slotId;
//    @ApiModelProperty("DSP 广告位编号")
//    private Integer dspSlotId;
//    @ApiModelProperty("请求量")
//    private BigInteger reqSmt;
//    @ApiModelProperty("返回量")
//    private BigInteger resSmt;
//    @ApiModelProperty("竞价量")
//    private Integer winSmt;
//    @ApiModelProperty("有效竞价量")
//    private Integer uniWinSmt;
//    @ApiModelProperty("展示量")
//    private Integer showSmt;
//    @ApiModelProperty("有效展示量")
//    private Integer uniShowSmt;
//    @ApiModelProperty("点击量")
//    private Integer clkSmt;
//    @ApiModelProperty("有效点击量")
//    private Integer uniClkSmt;
//    @ApiModelProperty("dp点击量")
//    private Integer dpSmt;
//    @ApiModelProperty("应用开始下载")
//    private Integer adsSmt;
//    @ApiModelProperty("应用开始完成")
//    private Integer adeSmt;
//    @ApiModelProperty("应用开始安装")
//    private Integer aisSmt;
//    @ApiModelProperty("应用安装完成")
//    private Integer aieSmt;
//    @ApiModelProperty("请求时长")
//    private Integer reqDuration;
//    @ApiModelProperty("媒体竞价出价,单位0.0000001rmb")
//    private BigInteger bidPrice;
//    @ApiModelProperty("dsp的基础出价,单位0.0000001rmb")
//    private BigInteger basePrice;
//    @ApiModelProperty("我们出价给媒体的,单位0.0000001rmb")
//    private BigInteger realBidPrice;
//    @ApiModelProperty("最终拍卖价格,单位0.0000001rmb")
//    private BigInteger auctionPrice;
//    @ApiModelProperty("ADX竞价出价,单位0.0000001rmb")
//    private BigInteger bidDspPrice;
//    @ApiModelProperty("媒体获胜竞价,单位0.0000001rmb")
//    private BigInteger winPrice;
//    @ApiModelProperty("标记")
//    private Integer mark;

}
