package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by cjf on 2021/09/01.
 */
@Data
public class DownDspReportRes2 {

    @ApiModelProperty("dsp广告编号")
    @ExcelProperty("dsp广告编号")
    @ColumnWidth(20)
    private Integer dspSlotId;
    @ApiModelProperty("渠道编号")
    @ExcelProperty("渠道编号")
    @ColumnWidth(20)
    private Integer dspId;
    @ApiModelProperty("渠道名称")
    @ExcelProperty("渠道名称")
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
    @ApiModelProperty("收入")
    @ExcelProperty("收入")
    @ColumnWidth(20)
    private BigDecimal winPrice;
}
