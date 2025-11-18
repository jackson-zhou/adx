package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/8 20:21
 * @author Hasee
 */
@Data
public class RearEndAppInfoRes {
    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("appId")
    private Integer appId;

    @ApiModelProperty("应用下载地址")
    private String appUrl;

    @ApiModelProperty("应用名称")
    private String appName;

    @ApiModelProperty("应用包名")
    private String appBundle;

    @ApiModelProperty("审核不通过描述")
    private String auditDesc;

    @ApiModelProperty("应用简介")
    private String appDesc;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("系统 1.Android,2.Ios,3.鸿蒙,4.其他")
    private Integer appType;

    @ApiModelProperty("状态 0.启用，1.禁用")
    private Integer isEnable;

    @ApiModelProperty("创建时间")
    private String createTime;
}
