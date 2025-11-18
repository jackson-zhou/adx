package com.dezhong.adx.admin.controller.bean.req.slot;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/11/1 16:25
 */
@Data
public class AddCreativeReq {

    @ApiModelProperty("提供 所属广告计划编号")
    private Integer planId;

    @ApiModelProperty("提供 创意类型（广告位类型：1-横幅，2-开屏，3-插屏，4-原生，5-激励视频）")
    private Integer creativeType;

    @ApiModelProperty("提供 模板ID")
    private Integer tpid;

    @ApiModelProperty("提供 图片url (多张图片用\",\"分隔)")
    private String imgUrl;

    @ApiModelProperty("提供 视频url")
    private String videoUrl;

    @ApiModelProperty("提供 标题 如果是开屏、插屏直接消失，不给填写")
    private String title;

    @ApiModelProperty("提供 文本描述 如果是开屏、插屏直接消失，不给填写")
    private String textDesc;

    @ApiModelProperty("提供 落地页url (creativeType为1、3时必填)")
    private String landingPage;

    @ApiModelProperty("提供 dp地址")
    private String dpAddress;
}
