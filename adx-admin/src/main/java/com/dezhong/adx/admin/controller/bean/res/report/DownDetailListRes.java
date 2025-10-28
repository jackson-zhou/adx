package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/20 12:24
 */
@Data
public class DownDetailListRes {
//    @ExcelProperty("数据唯一编号")
//    @ColumnWidth(25)
//    private Integer reportId;

//    @ExcelProperty("广告编号")
//    @ColumnWidth(20)
//    private Integer slotId;

//    @ExcelProperty("渠道编号")
//    @ColumnWidth(20)
//    private Integer channelId;

    @ExcelProperty("日期")
    @ColumnWidth(20)
    private Integer reportDate;

    @ExcelProperty("渠道名称")
    @ColumnWidth(20)
    private String channelName;

    @ExcelProperty("渠道广告名称")
    @ColumnWidth(25)
    private String slotName;

    @ExcelProperty("渠道广告编号")
    @ColumnWidth(20)
    private Integer slotId;

    @ExcelProperty("预算名称")
    @ColumnWidth(20)
    private String dspName;

    @ExcelProperty("预算广告名称")
    @ColumnWidth(20)
    private String dspSlotName;

    @ExcelProperty("预算广告Code")
    @ColumnWidth(20)
    private String dspSlotCode;

    @ExcelProperty("结算方式")
    @ColumnWidth(20)
    private String settleWay;

    @ExcelProperty("展示数")
    @ColumnWidth(20)
    private Integer showSmtExpected;

    @ExcelProperty("点击数")
    @ColumnWidth(20)
    private Integer clkSmtExpected;

    @ExcelProperty("结算金额")
    @ColumnWidth(20)
    private BigDecimal expensesExpected;

    @ExcelProperty("结算状态")
    @ColumnWidth(10)
    private String isRight;

    @ExcelProperty("DSP标签")
    private String tag;

    @ExcelProperty("备注")
    @ColumnWidth(50)
    private String remark;

}
