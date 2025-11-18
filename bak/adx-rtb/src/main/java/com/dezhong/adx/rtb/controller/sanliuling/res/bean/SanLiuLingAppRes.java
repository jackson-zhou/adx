package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/23 10:40
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingAppRes {
    /**
     * Apk 广告下载包名
     */
    private String pkgName;
    /**
     * 应用名称
     */
    private String name;
    /**
     * 包大小
     */
    private Long size;
    /**
     * apk 包 MD5 值
     */
    private String md5;
    /**
     * 应用 logo
     */
    private String logoUrl;
    /**
     * 应用下载地址
     */
    private String downUrl;
    /**
     * 开发者名称
     */
    private String string;
    /**
     * 隐私政策协议地址
     */
    private String sensitiveUrl;
    /**
     * 应用权限列表地址
     */
    private String usesPermission;
    /**
     * 版本名和版本号使用，拼接而成，例如 1.4.0.801,60
     */
    private String version;
    /**
     * 下载开始回调地址，包含宏替换，非下载类广告该字段为空
     */
    private List<String> dsUrls;
    /**
     * 下载完成回调地址，包含宏替换，非下载类广告该字段为空
     */
    private List<String> dfUrls;
    /**
     * 开始安装回调地址，包含宏替换，非下载类广告该字段为空
     */
    private List<String> ssUrls;
    /**
     * 安装完成回调地址，包含宏替换，非下载类广告该字段为空
     */
    private List<String> sfUrls;
    /**
     * app 唤醒地址,如果媒体端支持 deeplink，且用户安装有对应的app，则点击时使用此字段调起。如果 deeplink 有值，点击广告
     * 优先使用 deeplink，调起失败再使用 link 字段。详见 1.1 中范例例代码
     */
    private String deepLink;
    /**
     * 事件监测信息包含宏替换
     */
    private List<SanLiuLingEventTrackRes> eventTracks;
}
