package com.dezhong.adx.admin.controller.bean.res.idea;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Created by zby
 */
@Data
public class GetIdeaListRes {

    @ApiModelProperty("创意ID")
    @ExcelProperty("创意ID")
    @ColumnWidth(10)
    private Integer ideaId;

    @ApiModelProperty("DSP名称")
    @ExcelProperty("DSP名称")
    @ColumnWidth(10)
    private String dspName;

    @ApiModelProperty("DSP广告位ID")
    @ExcelProperty("DSP广告位ID")
    @ColumnWidth(10)
    private Integer dspSlotId;

    @ApiModelProperty("DSP ID")
    private Integer dspId;

    @ApiModelProperty("DSP广告位名称")
    @ExcelProperty("DSP广告位名称")
    @ColumnWidth(10)
    private String dspSlotName;

    @ApiModelProperty("任务ID")
    @ExcelProperty("任务ID")
    @ColumnWidth(10)
    private String taskId;

    @ApiModelProperty("创意标题")
    @ExcelProperty("创意标题")
    @ColumnWidth(10)
    private String ideaTitle;

    @ApiModelProperty("创意描述")
    @ExcelProperty("创意描述")
    @ColumnWidth(10)
    private String ideaDesc;

    @ApiModelProperty("Url图片")
    @ColumnWidth(10)
    @ExcelIgnore
    private List<String> imgUrls;

    @JSONField(serialize = false)
    @ExcelIgnore
    @ColumnWidth(10)
    @ApiModelProperty(hidden=true)
    private String imgUrl;

    @ApiModelProperty("Url链接")
    @ColumnWidth(10)
    @ExcelIgnore
    private List<String> linkUrls;

    @JSONField(serialize = false)
    @ColumnWidth(10)
    @ExcelIgnore
    @ApiModelProperty(hidden=true)
    private String linkUrl;


    @ExcelIgnore
    @ApiModelProperty("创意形式 1 图片 2 链接")
    private Integer ideaStyle;



    @ApiModelProperty("创意类型（广告位类型：1-banner，2-开屏，3-插屏，4-原生，5-激励视频）")
    @ExcelProperty("创意类型")
    @ColumnWidth(10)
    private Integer ideaType;

    @ApiModelProperty("创建时间")
    @ExcelProperty("创建时间")
    @ColumnWidth(10)
    private String createTime;

    @ApiModelProperty("状态 1 开启   2 禁用  3 删除")
    @ExcelProperty("状态")
    @ColumnWidth(10)
    private Integer ideaStatus;

    @ApiModelProperty("落地页")
    @ExcelProperty("落地页")
    @ColumnWidth(10)
    private String landingPage;

    @ApiModelProperty("DP地址")
    @ExcelProperty("DP地址")
    @ColumnWidth(10)
    private String dpAddress;




    @ApiModelProperty("展示数")
    @ExcelProperty("展示数")
    @ColumnWidth(10)
    private Integer showSmt;

    @ApiModelProperty("点击数")
    @ExcelProperty("点击数")
    @ColumnWidth(10)
    private Integer clkSmt;

    @ApiModelProperty("点击率")
    @ExcelProperty("点击率")
    @ColumnWidth(10)
    private Double clkSmtRate;

    @ApiModelProperty("唤醒数")
    @ExcelProperty("唤醒数")
    @ColumnWidth(10)
    private Integer dpSmt;

    @ApiModelProperty("唤醒率")
    @ExcelProperty("唤醒率")
    @ColumnWidth(10)
    private Double dpSmtRate;

}
