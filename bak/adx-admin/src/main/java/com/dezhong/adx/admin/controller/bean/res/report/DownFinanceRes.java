package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author by szl on 2023/8/10 17:25.
 */
@Data
public class DownFinanceRes {
    @ExcelProperty("公司名称")
    @ColumnWidth(20)
    private String corporateName;
    @ExcelProperty("账单金额")
    @ColumnWidth(20)
    private BigDecimal billAmount;
    @ExcelProperty("未出金额")
    @ColumnWidth(20)
    private BigDecimal outstandingAmount;
    @ExcelProperty("是否到票")
    @ColumnWidth(20)
    private String isTicket;
    @ExcelProperty("是否支付")
    @ColumnWidth(20)
    private String isPayment;
    @ExcelProperty("支付日期")
    @ColumnWidth(20)
    private Integer paymentDate;
    @ExcelProperty("付款主体")
    @ColumnWidth(20)
    private String subjectName;
    @ExcelProperty("发票日期")
    @ColumnWidth(20)
    private Integer invoiceDate;
    @ExcelProperty("发票号码")
    @ColumnWidth(20)
    private String invoiceNumber;
    @ExcelProperty("发票内容")
    @ColumnWidth(20)
    private String invoiceContent;
    @ExcelProperty("付款金额")
    @ColumnWidth(20)
    private BigDecimal payment;
    @ExcelProperty("发票金额")
    @ColumnWidth(20)
    private BigDecimal invoiceValue;
    @ExcelProperty("业务月份")
    @ColumnWidth(20)
    private Integer businessMonth;
    @ExcelProperty("备注")
    @ColumnWidth(20)
    private String remark;
}
