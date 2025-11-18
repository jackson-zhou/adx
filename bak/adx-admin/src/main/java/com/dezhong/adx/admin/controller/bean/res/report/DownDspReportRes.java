package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.dezhong.adx.admin.annotation.CsvFieldMeta;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by cjf on 2021/09/01.
 */
@Data
public class DownDspReportRes{

    @ApiModelProperty("DSP名称")
    @ExcelProperty("DSP名称")
    @ColumnWidth(20)
    private String dspName;
    @ApiModelProperty("广告位名称")
    @ExcelProperty("广告位名称")
    @ColumnWidth(20)
    private String dspSlotName;
    @ApiModelProperty("广告位Code")
    @ExcelProperty("广告位Code")
    @ColumnWidth(20)
    private String dspSlotCode;
    @ApiModelProperty("广告位类型")
    @ExcelProperty("广告位类型")
    @ColumnWidth(20)
    private String slotType;
    @ApiModelProperty("系统类型")
    @ExcelProperty("系统类型")
    @ColumnWidth(20)
    private String appType;

    @ApiModelProperty(value = "报告时间")
    @ExcelProperty("报告时间")
    @ColumnWidth(20)
    private String reportTime;
    @ApiModelProperty(value = "请求数")
    @ExcelProperty("请求数")
    @ColumnWidth(20)
    private BigInteger reqSmt;
    @ApiModelProperty(value = "填充数")
    @ExcelProperty("填充数")
    @ColumnWidth(20)
    private BigInteger resSmt;
    @ApiModelProperty(value = "填充率")
    @ExcelProperty("填充率")
    @ColumnWidth(20)
    private String fillingRate;
    @ApiModelProperty(value = "展示数")
    @ExcelProperty("展示数")
    @ColumnWidth(20)
    private BigInteger showSmt;
    @ApiModelProperty(value = "去重展示数")
    @ExcelProperty("去重展示数")
    @ColumnWidth(20)
    private BigInteger uniShowSmt;
    @ApiModelProperty("展示率")
    @ExcelProperty("展示率")
    @ColumnWidth(20)
    private String  showRat;
    @ApiModelProperty(value = "点击数")
    @ExcelProperty("点击数")
    @ColumnWidth(20)
    private BigInteger clkSmt;
    @ApiModelProperty(value = "去重点击数")
    @ExcelProperty("去重点击数")
    @ColumnWidth(20)
    private BigInteger uniClkSmt;
    @ApiModelProperty(value = "点击率")
    @ExcelProperty("点击率")
    @ColumnWidth(20)
    private String clickRate;
    @ApiModelProperty(value = "唤起数")
    @ExcelProperty("唤起数")
    @ColumnWidth(20)
    private BigInteger dpSmt;
    @ApiModelProperty(value = "唤起率")
    @ExcelProperty("唤起率")
    @ColumnWidth(20)
    private String dpRate;
    @ApiModelProperty(value = "ecpm均价")
    @ExcelProperty("ecpm均价")
    @ColumnWidth(20)
    private Double ecpmAverage;
    //    @ApiModelProperty(value = "ecpc均价")
//    private Double cpcAverage;
    @ApiModelProperty("渠道Ecpm")
    @ExcelProperty("渠道Ecpm")
    @ColumnWidth(20)
    private BigDecimal channelEcpm;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("媒体竞价出价")
    @ExcelProperty("媒体竞价出价")
    @ColumnWidth(20)
    private BigDecimal bidPrice;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("dsp的基础出价")
    @ExcelProperty("dsp的基础出价")
    @ColumnWidth(20)
    private BigDecimal basePrice;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("ADX竞价出价")
    @ExcelProperty("ADX竞价出价")
    @ColumnWidth(20)
    private BigDecimal bidDspPrice;
    @ApiModelProperty("收入")
    @ExcelProperty("收入")
    @ColumnWidth(20)
    private BigDecimal winPrice;
    @CsvFieldMeta(required = false)
    @ApiModelProperty("我们出价给媒体的出价")
    @ExcelProperty("我们出价给媒体的出价")
    @ColumnWidth(20)
    private BigDecimal realBidPrice;
    @ApiModelProperty("支出")
    @ExcelProperty("支出")
    @ColumnWidth(20)
    private BigDecimal auctionPrice;
    @ApiModelProperty("利润")
    @ExcelProperty("利润")
    @ColumnWidth(20)
    private Double profit;
    @ApiModelProperty("请求时长")
    @ExcelProperty("请求时长")
    @ColumnWidth(20)
    private String time;
    @ApiModelProperty("dp连接填充率")
    @ExcelProperty("dp连接填充率")
    @ColumnWidth(20)
    private String deeplinkNumberProportion;
    @ApiModelProperty("超时率")
    @ExcelProperty("超时率")
    @ColumnWidth(20)
    private String timeoutNumberProportion;

    @ApiModelProperty("CPC单价")
    @ExcelProperty("CPC单价")
    @ColumnWidth(20)
    private Double cpcPrice;


    @ApiModelProperty("DAU数量")
    @ExcelProperty("DAU数量")
    @ColumnWidth(20)
    private BigInteger dauDspSlotReqSmt;

    @ApiModelProperty("有效填充")
    @ExcelProperty("有效填充")
    @ColumnWidth(20)
    private Integer effectiveResSmt;

    @ApiModelProperty("dsp广告编号")
    @ExcelProperty("dsp广告编号")
    @ColumnWidth(20)
    private Integer dspSlotId;
    @ApiModelProperty("DSP编号")
    @ExcelProperty("DSP编号")
    @ColumnWidth(20)
    private Integer dspId;
    @ApiModelProperty("竞得数")
    @ExcelProperty("竞得数")
    @ColumnWidth(20)
    private BigDecimal winSmt;
    @ApiModelProperty("有效竞得数")
    @ExcelProperty("有效竞得数")
    @ColumnWidth(20)
    private BigDecimal uniWinSmt;
    @ApiModelProperty("竞得率")
    @ExcelProperty("竞得率")
    @ColumnWidth(20)
    private String bidRate;




}
