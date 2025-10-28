package com.dezhong.adx.admin.controller.bean.res.subject;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by szl on 2023/6/9 11:44.
 */
@Data
public class DownSubjectMatDataRes {
    @ExcelProperty("数据日期")
    @ColumnWidth(20)
    private String timeHour;
    @ExcelProperty("主体名称")
    @ColumnWidth(20)
    private String subjectName;
    @ExcelProperty("请求数")
    @ColumnWidth(20)
    private BigInteger reqSmt;
    @ExcelProperty("填充数")
    @ColumnWidth(20)
    private BigInteger resSmt;
    @ExcelProperty("填充率")
    @ColumnWidth(20)
    private String fillingRate;
    @ExcelProperty("去重展示数")
    @ColumnWidth(20)
    private BigInteger uniShowSmt;
    @ExcelProperty("展示率")
    @ColumnWidth(20)
    private String  showRat;
    @ExcelProperty("去重点击数")
    @ColumnWidth(20)
    private BigInteger uniClkSmt;
    @ExcelProperty("点击率")
    @ColumnWidth(20)
    private String clickRate;
    @ExcelProperty("支出ecpm")
    @ColumnWidth(20)
    private BigDecimal channelEcpm;
    @ExcelProperty("支出")
    @ColumnWidth(20)
    private BigDecimal auctionPrice;
    @ExcelProperty("收入ecpm")
    @ColumnWidth(20)
    private Double ecpmAverage;
    @ExcelProperty("收入")
    @ColumnWidth(20)
    private BigDecimal winPrice;
    @ExcelProperty("利润")
    @ColumnWidth(20)
    private Double profit;
}
