package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/14 11:23
 */
@Data
public class GetCreativeOnListRes {
    @ApiModelProperty("提供 图片url (多张图片用\",\"分隔)")
    private String imgUrl;

    @ApiModelProperty("提供 标题 如果是开屏、插屏直接消失，不给填写")
    private String title;

    @ApiModelProperty("提供 文本描述 如果是开屏、插屏直接消失，不给填写")
    private String textDesc;

    @ApiModelProperty("提供 落地页url (creativeType为1、3时必填)")
    private String landingPage;

    @ApiModelProperty("提供 dp地址")
    private String dpAddress;

    @ApiModelProperty("提供 创意组的编号1-5之间")
    private Integer moduleId;
}
