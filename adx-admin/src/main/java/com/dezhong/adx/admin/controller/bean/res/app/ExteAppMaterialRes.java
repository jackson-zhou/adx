package com.dezhong.adx.admin.controller.bean.res.app;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2021/11/30 12:13
 */
@Data
public class ExteAppMaterialRes {
    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("豌豆荚对应应用编号")
    private Integer wbjId;

    @ApiModelProperty("应用名称")
    private String name;

    @ApiModelProperty("下载人数")
    @JSONField(serialize = false)
    private Integer download;

    @ApiModelProperty("下载人数")
    private String downloadNumber;

    @ApiModelProperty("应用大小")
    @JSONField(serialize = false)
    private Long size;

    @ApiModelProperty("应用大小")
    private String appSize;

    @ApiModelProperty("图标")
    private String icon;

    @ApiModelProperty("开发者公司")
    private String deveName;

    @ApiModelProperty("来源 APK 的 URL")
    private String url;

    @ApiModelProperty("截图地址")
    @JSONField(serialize = false)
    private String screenshots;

    @ApiModelProperty("截图 图集路径")
    private List<String> images;

    @ApiModelProperty("标签")
    private String tag;

    @ApiModelProperty("简介")
    private String description;

    @ApiModelProperty("版本号名称")
    private String versionName;

    @ApiModelProperty("最后更新时间")
    private String infoUpdateTime;

}
