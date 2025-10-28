package com.dezhong.adx.admin.controller.bean.res.subject;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author by szl on 2023/7/25 16:23.
 */
@Data
public class DownSubjectCollectRes {
    @ExcelProperty("主体名称")
    @ColumnWidth(20)
    private String subjectName;
    @ExcelProperty("预算名称")
    @ColumnWidth(20)
    private String dspName;
    @ExcelProperty("生成日期")
    @ColumnWidth(20)
    private Integer timeHour;
    @ExcelProperty("有效展示数")
    @ColumnWidth(20)
    private Integer uniShowSmt;
    @ExcelProperty("有效点击量")
    @ColumnWidth(20)
    private Integer uniClkSmt;
    @ExcelProperty("待计算收入")
    @ColumnWidth(20)
    private BigDecimal awaitIncome;
    @ExcelProperty("已结算收入")
    @ColumnWidth(20)
    private BigDecimal alreadyIncome;
    @ExcelProperty("回款日期")
    @ColumnWidth(20)
    private Integer paymentDate;
    @ExcelProperty("发票金额")
    @ColumnWidth(20)
    private BigDecimal invoicingIncome;
    @ExcelProperty("发票主体")
    @ColumnWidth(20)
    private String invoicingSubject;
    @ExcelProperty("是否开票")
    @ColumnWidth(20)
    private String isInvoicing;
    @ExcelProperty("备注")
    @ColumnWidth(20)
    private String remark;
    @ExcelProperty("财务是否确认此订单")
    @ColumnWidth(20)
    private String isConfirm;
    @ExcelProperty("结算状态")
    @ColumnWidth(20)
    private String collectStatus;
    @ExcelProperty("发票类型")
    @ColumnWidth(20)
    private String invoiceType;
    @ExcelProperty("广告主主体曾用命")
    @ColumnWidth(20)
    private String formerName;
}
