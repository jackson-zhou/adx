package com.dezhong.adx.admin.controller.bean.req.idea;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * Created by zby
 */
@Data
public class AddIdeaReq {

    @ApiModelProperty("提供 DSP ID")
    private Integer dspId;

    @ApiModelProperty("提供 DSP 广告位编号")
    private Integer dspSlotId;


    @ApiModelProperty("提供 任务ID")
    private String taskId;

    @ApiModelProperty("广告位类型：1-banner，2-开屏，3-插屏，4-原生，5-激励视频")
    private Integer ideaType;

    @ApiModelProperty("创意形式 ：1-图片，2-链接")
    private Integer ideaStyle;

    @ApiModelProperty("封装多个创意组")
    private List<IdeaGroup> ideaGroupList;


    /**
     * 封装一组创意
     */
    @Data
    public static class IdeaGroup {

        @ApiModelProperty("链接URL集合")
        private List<String> linkUrls;

        @ApiModelProperty("图片URL集合")
        private List<String> imgUrls;

        @ApiModelProperty("落地页")
        private String landingPage;

        @ApiModelProperty("DP地址")
        private String dpAddress;

        @ApiModelProperty("标题(开屏，插屏没有)")
        private String ideaTitle;

        @ApiModelProperty("描述(开屏，插屏没有)")
        private String ideaDesc;
    }
}
