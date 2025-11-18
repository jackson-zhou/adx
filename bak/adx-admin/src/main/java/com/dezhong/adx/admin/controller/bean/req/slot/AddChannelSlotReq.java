package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/08/05.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddChannelSlotReq {

    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("广告名称")
    private String slotName;

    @ApiModelProperty("广告位简介")
    private String slotDesc;

    @ApiModelProperty("广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频")
    private Integer slotTypeId;

    @ApiModelProperty("选择已有广告尺寸编号")
    private Integer sizeId;

    @ApiModelProperty("自定义广告尺寸大小")
    private String customizeSize;

    @ApiModelProperty("广告访问量")
    private String slotPv;

    @ApiModelProperty("广告计费方式(0-CPM, 1-CPD, 2-CPA)")
    private Integer billingType;

    @ApiModelProperty("广告结算方式(0-固价,1-分成,2-RTB竞价)")
    private Integer settlementType;

    @ApiModelProperty("广告低价")
    private Double lowPrice;

    @ApiModelProperty("是否支持dp上报 0-是，1-否")
    private Integer isDp;

    @ApiModelProperty("是否支持下载 0-是，1-否")
    private Integer isDownload;

    @ApiModelProperty("预算类型(1-滴滴、2-百度、3-360)")
    private String budget;

    @ApiModelProperty("广告截图上传路径")
    private String imageUrl;

    @ApiModelProperty("映射Id")
    private String mapSlotId;

    @ApiModelProperty("主体唯一编号")
    private Integer subjectId;
}
