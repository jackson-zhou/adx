package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeAppResBean {
    /* N    下载类广告时，应用安装包的大小，单位:KB*/
    private Integer size ;
    /* N    下载类广告时，安装包的 MD5 值，应与安装包下载签名值校验*/
    private String md5  ;
    /* N    `下载类广告时，安装包的图标信息 `*/
    private String icon ;
    /* N    `下载类广告时，安装包的包名 `*/
    private String pack ;
    /* N    `下载类广告时，安装包的应用版本 `*/
    private String vers ;
    /* N    `下载类广告时，安装包的应用名称 `*/
    private String name ;
}
