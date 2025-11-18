package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangAppResBean {
    /*	否	应用大小；下载类广告时，待下载安装的应用安装包的大小，单位：KB*/
    private Integer size;
    /*	否	图标信息，下载类广告时，待下载安装的应用安装包的图标信息*/
    private String icon;
    /*	否	应用包名，下载类广告时，待下载安装的应用安装包的应用包名*/
    @JsonProperty("package")
    private String packageName;
    /*	否	应用版本，下载类广告时，待下载安装的应用安装包的应用版本*/
    private String version;
    /*	否	应用名称，下载类广告时，待下载安装的应用安装包的应用名称*/
    private String name;
}
