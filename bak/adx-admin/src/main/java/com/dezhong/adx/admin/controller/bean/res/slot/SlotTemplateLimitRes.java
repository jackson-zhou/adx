package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/16 10:59
 */
@Data
public class SlotTemplateLimitRes {

    @ApiModelProperty("模板ID")
    private Integer tpid;

    @ApiModelProperty("渠道广告位ID")
    private Integer slotId;

    @ApiModelProperty("文案数量")
    private Integer textNum;

    @ApiModelProperty("文案类型，title/desc/brand，多种类型用逗号分隔")
    private String textType;

    @ApiModelProperty("文字数量(多文用英文逗号隔开，如：100,200,50)")
    private String textSize;

    @ApiModelProperty("图片数量")
    private Integer imgNum;

    @ApiModelProperty("图片规格(多个规格用英文逗号隔开，如：300x400,450x500)")
    private String imgStandard;

    @ApiModelProperty("图片大小(多图用英文逗号隔开，如：100,80),单位默认KB,不需要保存单位")
    private String imgSize;

    @ApiModelProperty("图片后缀(多图用英文逗号隔开，如：jpg,png),后缀名统一小写")
    private String imgSuffix;

    @ApiModelProperty("图片分辨率比例：(1:1)")
    private String imgProportion;

    @ApiModelProperty("视频长度(如：15),单位默认s,不需要保存单位")
    private Integer videoDuration;

    @ApiModelProperty("视频规格(如：1280x720)")
    private String videoStandard;

    @ApiModelProperty("视频大小(如：1024),单位默认KB,不需要保存单位")
    private String videoSize;

    @ApiModelProperty("视频后缀(如mp4),后缀名统一小写")
    private String videoSuffix;

    @ApiModelProperty("视频帧分辨率比例:(16:9)")
    private String videoProportion;

    @ApiModelProperty("状态：0(禁用)1(启用) ")
    private Integer status;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("渠道编号，如果渠道需要审核就会添加")
    private Integer channelId;
}
