package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/10/25 17:23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouAppRes {
    /**
     * 应用名称
     */
    private String pkg_name;
    /**
     * App 图标地址
     */
    private String icon;
    /**
     * 应用下载广告的下载地址
     */
    private String download_url;
    /**
     * 包大小,字节
     */
    private Integer size;
    /**
     * app 版本号
     */
    private String version;
    /**
     * ios 应用市场 id
     */
    private String app_id;
    /**
     * 应用开发者名称
     */
    private String developer_name;
    /**
     * 隐私政策链接
     * http 地址
     */
    private String privacy_url;
    /**
     * 应用的权限信息说明
     * 权限集合，例如：存储权
     * 限、位置权限等
     */
    private List<YueYouPermissonRes> permission_list;
    /**
     * 应用简介说明（html 格式）
     * http 地址
     */
    private String intro_url;
    /**
     * 应用简介说明（纯文本格式）
     */
    private String intro_txt;
    /**
     * 应用权限说明地址，优先使用该字段
     * http 地址形式，应用的权限说明， 为空则使用
     * permission_list 内容
     */
    private String permissions_url;
    /**
     * 包名 如：
     * com.eg.android.Alipay.Gphone
     */
    private String package_name;
}
