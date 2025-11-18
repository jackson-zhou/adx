package com.dezhong.adx.admin.controller.bean.res.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/08/05.
 */
@Data
public class GetChannelSlotRes {
//    @ApiModelProperty("应用编号")
//    private Integer appId;
//    @ApiModelProperty("广告位编号")
//    private Integer slotId;
    @ApiModelProperty("广告位类型")
    private Integer slotTypeId;
//    @ApiModelProperty("广告位名称")
//    private String slotName;
//    @ApiModelProperty("广告位简介")
//    private String slotDesc;
//    @ApiModelProperty("广告位状态：0-禁用，1-正常")
//    private String isEnable;
//    @ApiModelProperty("广告位简介")
//    private String createTime;

    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("广告位编号")
    private Integer slotId;

    @ApiModelProperty("操作系统1-安卓，2-ios")
    private Integer appType;

    @ApiModelProperty("应用名称")
    private String appName;

    @ApiModelProperty("广告名称")
    private String slotName;

    @ApiModelProperty("广告位简介")
    private String slotDesc;

    @ApiModelProperty("广告位状态：0-审核通过，1-未通过，2-未审核")
    private Integer isEnable;

    @ApiModelProperty("是否测试状态：0-是，1-否")
    private Integer isTest;

    @ApiModelProperty("广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频")
    private Integer slotType;

    @ApiModelProperty("选择已有广告尺寸编号")
    private String slotSize;

    @ApiModelProperty("广告尺寸大小编号")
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

//    @ApiModelProperty("预算类型(1-滴滴、2-百度、3-360)")
//    private String budget;

    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String budget;

    @ApiModelProperty("包含预算集合")
    private List<GetDspBudget> budgetNameIdList;

    @ApiModelProperty("广告截图上传路径")
    private String imageUrl;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("映射Id")
    private String mapSlotId;

}
