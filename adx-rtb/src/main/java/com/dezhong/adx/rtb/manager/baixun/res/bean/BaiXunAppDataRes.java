package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class BaiXunAppDataRes {
    /**
     * app 名称
     */
    private String name;
    /**
     * app 包名
     */
    private String bundle;
    /**
     * app 图标 URL
     */
    private String icon;
    /**
     * app 版本
     */
    private String ver;
    /**
     * 下载完成监测 URL 列表
     */
    private List<String> downloadtrack;
    /**
     * 安装完成监测 URL 列表
     */
    private List<String> installtrack;
    /**
     * 下载开始监测 URL 列表
     */
    private List<String> downloadstarttrack;
    /**
     * 安装开始监测 URl 列表
     */
    private List<String> installstarttrack;
    /**
     * 是否为广点通转化监测 0-否 1-是，参见本文档第 5 小节
     */
    private Integer gdttrack;
    /**
     * | 开发者信息（下载类广告，下载六要素之一） |
     * | --- |
     */
    private String develop_name;
    /**
     *| 应用权限（下载类广告，下载六要素之一） |
     * | --- |
     */
    private List<BaiXunPermissionRes> app_permissions;
    /**
     *| 隐私政策（下载类广告，下载六要素之一） |
     * | --- |
     */
    private String private_policy;
    /**
     *| 下载地址 |
     * | --- |
     */
    private String download_url;
    /**
     *| 应用权限链接（下载类广告，下载六要素之一） |
     * | --- |
     */
    private String permission_link;
    /**
     *| 应用介绍（下载类广告，下载六要素之一） |
     * | --- |
     */
    private String introduce;

}
