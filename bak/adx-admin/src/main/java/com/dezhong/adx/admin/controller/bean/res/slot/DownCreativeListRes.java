package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ExampleProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/3 15:40
 */
@Data
public class DownCreativeListRes {

    @ExcelProperty("创意编号")
    @ColumnWidth(25)
    private Integer creativeId;

    @ExcelProperty("计划编号")
    @ColumnWidth(25)
    private Integer planId;

    @ExcelProperty("计划编号")
    @ColumnWidth(25)
    private String planName;

    @ExcelProperty("创意类型编号")
    @ColumnWidth(25)
    private Integer creativeType;

    @ExcelProperty("创意类型名称")
    @ColumnWidth(25)
    private String creativeTypeName;

    @ExcelProperty("创意模板编号")
    @ColumnWidth(25)
    private Integer tpid;

    @ExcelProperty("创意尺寸 图片尺寸")
    @ColumnWidth(25)
    private String imgStandard;

    @ExcelProperty("创意尺寸 视频尺寸")
    @ColumnWidth(25)
    private String videoStandard;

    @ExcelProperty("DP地址")
    @ColumnWidth(25)
    private String dpAddress;

    @ExcelProperty("落地页 URL")
    @ColumnWidth(25)
    private String landingPage;

    @ExcelProperty("标题")
    @ColumnWidth(25)
    private String title;

    @ExcelProperty("文本描述")
    @ColumnWidth(25)
    private String textDesc;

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
