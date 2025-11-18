package com.dezhong.adx.rtb.controller.hupu.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/01/12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuPkdExtBeanRes {

    /** 应用名 */
    private String name;
    /** icon url */
    private String icon;
    /** 包名 */
    private String package_name;
    /** 开发者(厂商) */
    private String developer;
    /** 最新版本发布日期 格式:yyyy年MM月dd 日 */
    private String release_date;
    /** 最新版本号 */
    private String version;
    /** 应用权限url */
    private String permission_url;
    /** 隐私协议url */
    private String privacy_url;
    /** 应用详情url */
    private String detail_url;
}
