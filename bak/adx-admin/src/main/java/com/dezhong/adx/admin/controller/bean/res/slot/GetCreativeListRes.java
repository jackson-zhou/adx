package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by Szl on 2021/11/2 10:41
 */
@Data
public class GetCreativeListRes {
    @ApiModelProperty("创意编号")
    private Integer creativeId;

    @ApiModelProperty("计划编号")
    private Integer planId;

    @ApiModelProperty("计划名称")
    private String planName;

    @ApiModelProperty("创意类型（广告位类型：1-横幅，2-开屏，3-插屏，4-原生，5-激励视频）")
    private Integer creativeType;

    @ApiModelProperty("创意类型名称")
    private String creativeTypeName;

    @ApiModelProperty("创意模板编号")
    private Integer tpid;

    @ApiModelProperty("创意尺寸 图片尺寸")
    private String imgStandard;

    @ApiModelProperty("创意尺寸 视频尺寸")
    private String videoStandard;

    @ApiModelProperty("DP地址")
    private String dpAddress;

    @ApiModelProperty("落地页 URL")
    private String landingPage;

    @ApiModelProperty("创意预览 图片URL")
    private String imgUrl;

    @ApiModelProperty("创意预览 视频URL")
    private String videoUrl;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("创意状态 0-暂停 1-启动 2-删除")
    private Integer creativeSet;

    @ApiModelProperty("文本描述")
    private String textDesc;

    @ApiModelProperty("展示数")
    private Integer showSmt;

    @ApiModelProperty("点击数")
    private Integer clkSmt;

    @ApiModelProperty("点击率")
    private Double clkSmtRate;

    @ApiModelProperty("唤醒数")
    private Integer dpSmt;

    @ApiModelProperty("唤醒率")
    private Double dpSmtRate;

//    @ApiModelProperty("广告创意类型集合")
//    private List<GetCreativeOnListRes> getCreativeOnListResList;
}
