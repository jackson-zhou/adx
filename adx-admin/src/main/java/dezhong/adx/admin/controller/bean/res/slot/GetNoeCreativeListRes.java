package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Created by Szl on
 * @date 2021/11/12 18:47
 */
@Data
public class GetNoeCreativeListRes {
    @ApiModelProperty("父子编号")
    private String masterId;

    @ApiModelProperty("图片url (多张图片用\",\"分隔)")
    private String imgUrl;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("文本描述")
    private String textDesc;

    @ApiModelProperty("落地页url")
    private String landingPage;

    @ApiModelProperty("dp地址")
    private String dpAddress;
}
