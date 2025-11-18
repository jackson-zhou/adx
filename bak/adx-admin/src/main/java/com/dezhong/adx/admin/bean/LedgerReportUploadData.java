package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.metadata.data.CellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/16 17:36
 */
@Data
public class LedgerReportUploadData {

    @ExcelProperty("分类账报表编号")
    private Integer reportId;

    @ExcelProperty("时间")
    private Integer reportDate;

    @ExcelProperty("渠道")
    private String channelName;

    @ExcelProperty("DSP 名称")
    private String dspName;

    @ExcelProperty("广告位名称")
    private String slotName;

    @ExcelProperty("DSP 广告位名称")
    private String dspSlotName;

    @ExcelProperty("原始展示")
    private Integer showSmt;

    @ExcelProperty("原始点击")
    private Integer clkSmt;

    @ExcelProperty("预期展示")
    private CellData<String> showSmtExpected;

    @ExcelProperty("预期点击")
    private CellData<String> clkSmtExpected;

    @ExcelProperty("支出")
    private CellData<String> expenses;

    @ExcelProperty("收入")
    private String income;

    @ExcelProperty("利润")
    private String profit;

    @ExcelProperty("分成比例")
    private String dividedInto;

    @ExcelProperty("扣量比例")
    private String deduction;

    @ExcelProperty("支出Ecpm")
    private String expensesEcpm;

    @ExcelProperty("收入Ecpm")
    private String incomeEcpm;

    @ExcelProperty("广告位编号")
    private Integer slotId;

    @ExcelProperty("渠道编号")
    private Integer channelId;

    @ExcelProperty("dsp编号")
    private Integer dspId;

    @ExcelProperty("dsp广告位编号")
    private Integer dspSlotId;

    @ExcelProperty("DSP 广告位Code")
    private String dspSlotCode;


//    @ApiModelProperty("编号")
//    private Integer reportId;
//
//    @ApiModelProperty("时间")
//    private Integer reportDate;
//
//    @ApiModelProperty("广告位Id 此处为多选条件等")
//    private Integer slotId;
//
//    @ApiModelProperty("广告名称")
//    private String slotName;
//
//    @ApiModelProperty("应用名称")
//    private String appName;
//
//    @ApiModelProperty("渠道名称")
//    private String channelName;
//
//    @ApiModelProperty("展示数")
//    @NumberFormat("0")
//    private Integer showSmtExpected;
//
//    @ApiModelProperty("点击数")
//    @NumberFormat("0")
//    private Integer clkSmtExpected;

//    @ApiModelProperty("下载数")
//    @NumberFormat("0")
//    private Integer downSmtExpected;
//
//    @ApiModelProperty("支出")
//    @NumberFormat("#.##")
//    private String expensesExpected;
////
//    @ApiModelProperty("是否展示（1-是 0-否）")
//    private Integer isShow;
}
