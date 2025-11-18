package com.dezhong.adx.admin.controller.bean.res.report;

import com.dezhong.adx.admin.annotation.CsvFieldMeta;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
public class DownChannelDetailReportRes{

    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("DSP名称")
    private String dspName;
    @ApiModelProperty("广告位编号")
    private String slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("DSP广告位Code")
    private String dspSlotCode;
    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;
    @ApiModelProperty("广告位类型")
    private String slotType;
    @ApiModelProperty("系统类型")
    private String appType;
    @ApiModelProperty(value = "报告时间")
    private String reportTime;
    @ApiModelProperty(value = "请求数")
    private BigInteger reqSmt;
    @ApiModelProperty(value = "填充数")
    private BigInteger resSmt;
    @ApiModelProperty(value = "填充率")
    private String fillingRate;
    @ApiModelProperty(value = "展示数")
    private BigInteger showSmt;
    @ApiModelProperty(value = "去重展示数")
    private BigInteger uniShowSmt;
    @ApiModelProperty("展示率")
    private String  showRat;
    @ApiModelProperty(value = "点击数")
    private BigInteger clkSmt;
    @ApiModelProperty(value = "去重点击数")
    private BigInteger uniClkSmt;
    @ApiModelProperty(value = "点击率")
    private String clickRate;
    @ApiModelProperty(value = "唤起数")
    private BigInteger dpSmt;
    @ApiModelProperty(value = "唤起率")
    private String dpRate;
    @ApiModelProperty(value = "ecpm均价")
    private Double ecpmAverage;
    //    @ApiModelProperty(value = "ecpc均价")
//    private Double cpcAverage;
    @ApiModelProperty("渠道Ecpm")
    private BigDecimal channelEcpm;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("媒体竞价出价")
    private BigDecimal bidPrice;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("dsp的基础出价")
    private BigDecimal basePrice;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("ADX竞价出价")
    private BigDecimal bidDspPrice;
    @ApiModelProperty("收入")
    private BigDecimal winPrice;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("我们出价给媒体的出价")
    private BigDecimal realBidPrice;
    @ApiModelProperty("支出")
    private BigDecimal auctionPrice;
    @ApiModelProperty("利润")
    private Double profit;
    @ApiModelProperty("请求时长")
    private String time;
    @ApiModelProperty("dp连接填充率")
    private String deeplinkNumberProportion;
    @ApiModelProperty("超时率")
    private String timeoutNumberProportion;

    @ApiModelProperty("CPC单价")
    private Double cpcPrice;

    @ApiModelProperty("展示/请求限制值")
    private Integer flowSize;

    @ApiModelProperty("DAU数量")
    private Integer dauReqSmt;  // 某个 slot --> dspSlot 对应的DAU数量。 （

    @ApiModelProperty("有效的填充数") // 有效的填充。 DSP金额 > 渠道金额 + 利润
    private Integer effectiveResSmt;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;
    @ApiModelProperty("竞得数")
    private BigDecimal winSmt;
    @ApiModelProperty("有效竞得数")
    private BigDecimal uniWinSmt;
    @ApiModelProperty("竞得率")
    private String bidRate;
}
