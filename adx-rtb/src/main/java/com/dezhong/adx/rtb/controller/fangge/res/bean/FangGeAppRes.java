package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/13 18:09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeAppRes {
    /**
     * app名称
     */
    private String name;
    /**
     * app包名
     */
    private String package_name;
    /**
     * app icon图
     */
    private String app_icon;
    /**
     * ios app store id
     */
    private String app_id;
    /**
     * app下载类App版本
     */
    private String app_version;
    /**
     * app开发者信息
     */
    private String developer;
    /**
     * app下载类App Size, 单位: KB
     */
    private Integer app_size;
    /**
     * app下载类隐私协议URL
     */
    private String app_privacy;
    /**
     * app下载类应⽤权限描述
     */
    private String app_permission;
    /**
     * app下载类应⽤功能描述⽂案
     */
    private String app_desc;
    /**
     * app下载类应⽤功能描述URL
     */
    private String app_desc_url;
}
