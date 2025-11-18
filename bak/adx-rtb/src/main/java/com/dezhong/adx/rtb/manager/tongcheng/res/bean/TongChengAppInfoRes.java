package com.dezhong.adx.rtb.manager.tongcheng.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/2/6 19:59.
 */
@Data
public class TongChengAppInfoRes {
    /**
     * APP 名称
     */
    private String name;
    /**
     * APP 包名
     */
    private String packageName;
    /**
     * APP 应用icon
     */
    private String icon;
    /**
     * APP ID 仅 IOS 下提供
     */
    private String appId;
    /**
     * APP 下载包大小，单位 byte
     */
    private Integer packageSize;
    /**
     * APP 版本信息
     */
    private String version;
    /**
     * APP 开发者名称
     */
    private String corporationName;
}
