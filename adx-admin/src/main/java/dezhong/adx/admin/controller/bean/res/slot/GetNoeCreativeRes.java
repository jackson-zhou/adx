package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Created by Szl on
 * @date 2021/11/3 16:10
 */
@Data
public class GetNoeCreativeRes {
    @ApiModelProperty("创意编号")
    private Integer creativeId;

    @ApiModelProperty("所属广告计划编号")
    private Integer planId;

    @ApiModelProperty("所属广告计划名称")
    private String planName;

    @ApiModelProperty("创意类型（广告位类型：1-横幅，2-开屏，3-插屏，4-原生，5-激励视频）")
    private Integer creativeType;

    @ApiModelProperty("创意类型 名称")
    private String slotTypeName;

    @ApiModelProperty("模板ID")
    private Integer tpid;

    @ApiModelProperty("图片尺寸")
    private String imgStandard;

    @ApiModelProperty("视频尺寸")
    private String videoStandard;

    @ApiModelProperty("图片url (多张图片用\",\"分隔)")
    private String imgUrl;

    @ApiModelProperty("创意预览 视频URL")
    private String videoUrl;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("文本描述")
    private String textDesc;

    @ApiModelProperty("落地页url")
    private String landingPage;

    @ApiModelProperty("dp地址")
    private String dpAddress;
}
