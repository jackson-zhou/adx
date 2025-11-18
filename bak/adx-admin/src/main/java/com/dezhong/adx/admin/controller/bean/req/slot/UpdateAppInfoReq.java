package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2021/08/04.
 */
@Data
public class UpdateAppInfoReq {
    @ApiModelProperty("请提供所属渠道编号（管理员添加时必须提供）")
    private Integer channelId;
    @ApiModelProperty(" app 编号")
    private Integer appId;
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
    @ApiModelProperty(" app活跃度")
    private String appDau;
}
