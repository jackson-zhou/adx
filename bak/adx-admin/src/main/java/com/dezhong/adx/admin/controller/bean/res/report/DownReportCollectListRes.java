package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Szl
 * @date 2022/3/18 12:11
 */
@Data
public class DownReportCollectListRes {
    @ExcelProperty("唯一编号")
    @ColumnWidth(20)
    private Integer reportId;
    @ExcelProperty("创建日期")
    @ColumnWidth(20)
    private Integer dateCreated;
    @ExcelProperty("日期时间")
    @ColumnWidth(20)
    private Integer reportDate;
    @ExcelProperty("渠道名称")
    @ColumnWidth(20)
    private String channelName;
    @ExcelProperty("渠道编号")
    @ColumnWidth(20)
    private Integer channelId;
    @ExcelProperty("结算方式")
    @ColumnWidth(20)
    private String settleWay;
    @ExcelProperty("已结算展示")
    @ColumnWidth(20)
    private Integer alreadyShowSmt;
    @ExcelProperty("已结算点击")
    @ColumnWidth(20)
    private Integer alreadyClkSmt;
    @ExcelProperty("已结算支出")
    @ColumnWidth(20)
    private BigDecimal alreadyExpenses;
    @ExcelProperty("待结展示量")
    @ColumnWidth(20)
    private Integer awaitShowSmt;
    @ExcelProperty("待结点击量")
    @ColumnWidth(20)
    private Integer awaitClkSmt;
    @ExcelProperty("待结支出")
    @ColumnWidth(20)
    private BigDecimal awaitExpenses;

    @ExcelProperty("是否展示")
    @ColumnWidth(20)
    private String isShow;
    @ExcelProperty("快递单号")
    @ColumnWidth(25)
    private String odd;
    @ExcelProperty("是否结算")
    @ColumnWidth(20)
    private String isAccount;
    @ExcelProperty("备注")
    @ColumnWidth(30)
    private String remark;
}
