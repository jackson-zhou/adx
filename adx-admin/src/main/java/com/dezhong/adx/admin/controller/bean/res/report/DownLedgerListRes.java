package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;


/**
 * Created by Szl on 2021/10/16 16:37
 */
@Data
public class DownLedgerListRes {

    @ExcelProperty("分类账报表编号")
    @ColumnWidth(10)
    private Integer reportId;

    @ExcelProperty("时间")
    @ColumnWidth(13)
    private Integer reportDate;

    @ExcelProperty("渠道")
    @ColumnWidth(10)
    private String channelName;

    @ExcelProperty("DSP名称")
    @ColumnWidth(10)
    private String dspName;

    @ExcelProperty("广告位名称")
    @ColumnWidth(30)
    private String slotName;

    @ExcelProperty("DSP广告位名称")
    @ColumnWidth(30)
    private String dspSlotName;

    @ExcelProperty("结算方式")
    @ColumnWidth(15)
    private String settlementTypeAndLowPrice;

    /** 将此字段隐藏 渠道广告位结算方式 */
    @ExcelIgnore
    @JSONField(serialize = false)
    private String settlementType;

    /** 将此字段隐藏 广告低价 */
    @ExcelIgnore
    @JSONField(serialize = false)
    private String lowPrice;

    @ExcelProperty("原始展示")
    @ColumnWidth(10)
    private Integer showSmt;

    @ExcelProperty("原始点击")
    @ColumnWidth(10)
    private Integer clkSmt;

    @ExcelProperty("预期展示")
    @ColumnWidth(10)
    private Integer showSmtExpected;
//    private WriteCellData<String> showSmtExpected;

    @ExcelProperty("预期点击")
    @ColumnWidth(10)
    private Integer clkSmtExpected;
//    private WriteCellData<String> clkSmtExpected;

    @ExcelProperty("支出")
    @ColumnWidth(10)
    private BigDecimal expensesExpected;
//    private WriteCellData<String> expenses;

    @ExcelProperty("收入")
    @ColumnWidth(10)
    private BigDecimal incomeExpected;

    @ExcelProperty("利润")
    @ColumnWidth(10)
//    private String profit;
    private WriteCellData<String> profit;

    @ExcelProperty("分成比例")
    @ColumnWidth(10)
    private BigDecimal dividedInto;

    @ExcelProperty("扣量比例")
    @ColumnWidth(10)
    private BigDecimal deduction;

    @ExcelProperty("支出Ecpm")
    @ColumnWidth(10)
//    private String expensesEcpm;
    private WriteCellData<String> expensesEcpm;

    @ExcelProperty("收入Ecpm")
    @ColumnWidth(10)
//    private String incomeEcpm;
    private WriteCellData<String> incomeEcpm;

    @ExcelProperty("广告位编号")
    @ColumnWidth(10)
    private Integer slotId;

    @ExcelProperty("渠道编号")
    @ColumnWidth(10)
    private Integer channelId;

    @ExcelProperty("dsp编号")
    @ColumnWidth(10)
    private Integer dspId;

    @ExcelProperty("dsp广告位编号")
    @ColumnWidth(10)
    private Integer dspSlotId;

    @ExcelProperty("DSP 广告位Code")
    @ColumnWidth(25)
    private String dspSlotCode;

    @ExcelProperty("包含预算")
    private String budget;

    @ExcelProperty("利润率")
    private WriteCellData<String> profitRate;

    @ExcelProperty("DSP标签")
    private String tag;

}
