package com.dezhong.adx.admin.controller.bean.res.idea;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Created by zby
 */
@Data
public class GetIdeaOneRes {

    @ApiModelProperty("创意ID")
    private Integer ideaId;

    @ApiModelProperty("DSP名称")
    private String dspName;

    @ApiModelProperty("DSP广告位ID")
    private Integer dspSlotId;

    @ApiModelProperty("DSP ID")
    private Integer dspId;

    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;

    @ApiModelProperty("任务ID")
    private String taskId;



    @ApiModelProperty("Url图片")
    private List<String> imgUrls;


    @ApiModelProperty("Url链接")
    private List<String> linkUrls;


    @ApiModelProperty("创意形式 1 图片 2 链接")
    private Integer ideaStyle;



    @ApiModelProperty("创意类型（广告位类型：1-banner，2-开屏，3-插屏，4-原生，5-激励视频）")
    private Integer ideaType;


    @ApiModelProperty("状态 1 开启   2 禁用  3 删除")
    private Integer ideaStatus;

    @ApiModelProperty("落地页")
    private String landingPage;

    @ApiModelProperty("DP地址")
    private String dpAddress;

    @ApiModelProperty("标题（开屏，插屏没有）")
    private String ideaTitle;

    @ApiModelProperty("描述（开屏，插屏没有）")
    private String ideaDesc;
}
