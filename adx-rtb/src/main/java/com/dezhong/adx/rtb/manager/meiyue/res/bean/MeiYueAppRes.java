package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/24 12:03.
 */
@Data
public class MeiYueAppRes {
    /**
     * 应用安装包的大小，单位：KB
     */
    private Integer size;
    /**
     * 安装包的 MD5 值，应与安装包下载签名值校验
     */
    private String md5;
    /**
     * 安装包的图标信息
     */
    private String icon;
    /**
     * 安装包的包名
     */
    private String bundle;
    /**
     * 应用版本
     */
    private String ver;
    /**
     * 应用名称
     */
    private String name;
}
