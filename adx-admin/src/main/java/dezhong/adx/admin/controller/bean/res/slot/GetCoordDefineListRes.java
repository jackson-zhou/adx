package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zby  2022/6/1 19:05
 */
@Data
public class GetCoordDefineListRes {

    @ApiModelProperty("渠道广告名称")
    @ExcelProperty("渠道广告名称")
    @ColumnWidth(10)
    private String slotName;


    @ApiModelProperty("DSP广告位名称")
    @ExcelProperty("DSP广告位名称")
    @ColumnWidth(10)
    private String dspSlotName;

    @ApiModelProperty("渠道名称")
    @ExcelProperty("渠道名称")
    @ColumnWidth(10)
    private String channelName;

    @ExcelProperty("DSP名称")
    @ColumnWidth(10)
    @ApiModelProperty("DSP名称")
    private String dspName;


    @ApiModelProperty("数据上报的时间")
    @ExcelProperty("数据上报的时间")
    @ColumnWidth(10)
    private Integer timeHour;

    @ApiModelProperty("渠道编号")
    @ExcelProperty("渠道编号")
    @ColumnWidth(10)
    private Integer channelId;

    @ApiModelProperty("DSP编号")
    @ExcelProperty("DSP编号")
    @ColumnWidth(10)
    private Integer dspId;

    @ApiModelProperty("渠道广告位编号")
    @ExcelProperty("渠道广告位编号")
    @ColumnWidth(10)
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    @ExcelProperty("DSP广告位编号")
    @ColumnWidth(10)
    private Integer dspSlotId;

    @ApiModelProperty("广告实际宽度")
    @ExcelProperty("广告实际宽度")
    @ColumnWidth(10)
    private Double sw;

    @ApiModelProperty("广告实际高度")
    @ExcelProperty("广告实际高度")
    @ColumnWidth(10)
    private Double sh;

    @ApiModelProperty("用户按下横坐标替换数")
    @ExcelProperty("用户按下横坐标替换数")
    @ColumnWidth(10)
    private Double downX;

    @ApiModelProperty("用户按下纵坐标替换数")
    @ExcelProperty("用户按下纵坐标替换数")
    @ColumnWidth(10)
    private Double downY;

    @ApiModelProperty("用户抬起横坐标替换数")
    @ExcelProperty("用户抬起横坐标替换数")
    @ColumnWidth(10)
    private Double upX;

    @ApiModelProperty("用户抬起纵坐标替换数")
    @ExcelProperty("用户抬起纵坐标替换数")
    @ColumnWidth(10)
    private Double upY;

    @ApiModelProperty("状态标记 0 表示未合并  1 已合并")
    @ExcelIgnore
    private Integer mark;

    @ApiModelProperty("有效点击量")
    @ExcelProperty("有效点击量")
    @ColumnWidth(10)
    private Integer uniClkSmt;


    @ApiModelProperty("时间戳替换数")
    @ExcelProperty("时间戳替换数")
    @ColumnWidth(10)
    private Double ts;

    @ApiModelProperty("毫秒级时间戳替换数")
    @ExcelProperty("毫秒级时间戳替换数")
    @ColumnWidth(10)
    private Double tss;

}
