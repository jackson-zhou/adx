package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class GetAppInfoRes {
    @ApiModelProperty(" app 编号")
    private Integer appId;
    @ApiModelProperty("channel 编号")
    private Integer channelId;
    @ApiModelProperty("应用类型：1 为 Android，2 为 ios, 3 为 鸿蒙 ， 4 为 其他")
    private Integer appType;
    @ApiModelProperty(" Android apk 包下载地址或 ios iTunes 链接")
    private String appUrl;
    @ApiModelProperty(" 应用名称")
    private String appName;
    @ApiModelProperty(" 应用包名")
    private String appBundle;
    @ApiModelProperty(" 应用描述")
    private String appDesc;
    @ApiModelProperty(" 状态,0 启用，1 禁用 , 2 未审核")
    private Integer isEnable;
    @ApiModelProperty(" app活跃度")
    private String appDau;
    @ApiModelProperty("不通过审核原因")
    private String auditDesc;
    @ApiModelProperty(" 创建时间")
    private String createTime;
}
