package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

/**
 * Created by Szl on 2021/10/29 16:13
 */
@Data
public class DownSlotPlanListRes {
    @ExcelProperty("计划编号")
    @ColumnWidth(25)
    private Integer planId;

    @ExcelProperty("计划名称")
    @ColumnWidth(25)
    private String planName;

    @ExcelProperty("预算量级")
    @ColumnWidth(25)
    private Integer dailyWeight;

    @ExcelProperty("开始投放时间")
    @ColumnWidth(25)
    private String startTime;

    @ExcelProperty("结算投放时间")
    @ColumnWidth(25)
    private String endTime;

    @ExcelProperty("投放时段")
    @ColumnWidth(25)
    private String putTime;

    @ExcelProperty("创建时间")
    @ColumnWidth(25)
    private String createTime;

    @ExcelProperty("请求数")
    @ColumnWidth(25)
    private Integer reqSmt;

    @ExcelProperty("返回数（填充数）")
    @ColumnWidth(25)
    private Integer resSmt;

    @ExcelProperty("展示数")
    @ColumnWidth(25)
    private Integer showSmt;

    @ExcelProperty("点击数")
    @ColumnWidth(25)
    private Integer clkSmt;

    @ExcelProperty("点击率")
    @ColumnWidth(25)
    private Double clkSmtRate;

    @ExcelProperty("唤醒数")
    @ColumnWidth(25)
    private Integer dpSmt;

    @ExcelProperty("唤醒率")
    @ColumnWidth(25)
    private Double dpSmtRate;
}
