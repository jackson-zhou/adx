package com.dezhong.adx.rtb.manager.jugao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/03/18.
 */
@Data
public class JuGaoAdRes {

    // @formatter:off
    /** html样式广告， 需要使用webview进行渲染， admt=4时返回 */
    private String adm;
    /** 广告图标地址 */
    private String icon;
    /** 广告图片素材地址 */
    private String imgurl;
    /** 广告图片素材地址(三图信息流素材地址,若存在,优先展示) */
    private List<String> imgs;
    /** 广告点击着陆页地址 */
    private String clickurl;
    /** deeplink 地址，当请求支持universal link 时，则可能会返回相应的 universal link。媒体端须有机制识别universal link 和 dp。不支持则使用clickurl正常跳 */
    private String deeplink;
    /** 广告标题，原生信息流广告返回 */
    private String displaytitle;
    /** 广告描述，原生信息流广告返回 */
    private String displaytext;
    /** 曝光上报数组，不为空则遍历逐一上报 */
    private List<String> imgtracking;
    /** 点击上报数组， 不为空则遍历逐一上报 */
    private List<String> thclkurl;
    /** 下载应用名称，仅下载类广告可能存在 */
    private String app_name;
    /** 下载应用的包 名，仅下载类广告可能存在 */
    private String app_package;
    /** 开始下载上报数组，不为空则应用开始下载时遍历逐一上报，仅下载类广告可能存在 */
    private List<String> download_urls;
    /** 下载完成上报数组，不为空则应用下载完成时遍历逐一上报，仅下载类广告可能存在 */
    private List<String> downloaded_urls;
    /** 开始安装上报数组，不为空则应用开始安装时遍历逐一上报，仅下载类广告可能存在 */
    private List<String> install_urls;
    /** 安装完成上报数组，不为空则应用安装完成时遍历逐一上报，仅下载类广告可能存在 */
    private List<String> installed_urls;
    /** 应用启动(激活) 上报数组，不为空则下载应用启动(激活)时遍历逐一上报，仅下载类广告可能存在 */
    private List<String> started_urls;
    /** deeplink成功打开上报，不为空则deeplink被点击时遍历逐一上报 */
    private List<String> deeplink_urls;
    /** dp 链接吊起失败监测 */
    private List<String> deeplinkfail_urls;
    /** 广告点击交互类型0：未知1：跳转2：应用下载3：deeplink 4：访问后下载 */
    private Integer adct;
    /** 广告素材类型1：视频广告2：图片(横幅、插屏、开屏)广告3：原生信息流广告4：HTML广告 */
    private Integer admt;
    /** 视频广告对象 */
    private JuGaoVideoRes video;
    /** 广告竞标价格,单位为分/千次展现(RMB) */
    private Integer price;
    // @formatter:on

}
