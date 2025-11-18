package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Szl
 * @date 2021/12/14 16:10
 */
@Data
public class DownDetailMediaListRes {
    @ExcelProperty("月份")
    @ColumnWidth(25)
    private Integer reportDate;

    @ExcelProperty("展示")
    @ColumnWidth(25)
    private Integer showSmtExpected;

    @ExcelProperty("点击")
    @ColumnWidth(25)
    private Integer clkSmtExpected;

    @ExcelProperty("结算金额")
    @ColumnWidth(25)
    private BigDecimal expensesExpected;

}
