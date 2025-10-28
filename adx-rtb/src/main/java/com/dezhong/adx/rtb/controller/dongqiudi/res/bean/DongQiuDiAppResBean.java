package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiAppResBean {
    /** 应用大小	下载类广告时，待下载安装的应用安装包的大小，单位：KB */
    private Integer size;
    /** 应用签名	下载类广告时，待下载安装的应用安装包的 MD5 值，应与安装包下载签名值校验 */
    private String md5;
    /** 图标信息	下载类广告时，待下载安装的应用安装包的图标信息 */
    private String icon;
    /** 应用包名	下载类广告时，待下载安装的应用安装包的包名 */
    private String pack;
    /** 应用版本	下载类广告时，待下载安装的应用安装包的应用版本编号 */
    private String vers;
    /** 应用名称	下载类广告时，待下载安装的应用安装包的应用名称 */
    private String name;
}
