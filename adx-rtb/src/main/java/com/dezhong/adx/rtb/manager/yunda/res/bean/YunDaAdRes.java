package com.dezhong.adx.rtb.manager.yunda.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/5/8 11:58.
 */
@Data
public class YunDaAdRes {
    /**
     * 广告id
     */
    private String adid;
    /**
     * 点击类型，1=下载app; 2=打开网页;3=唤起app; 5=广点通跳转；6= 广点通下载
     */
    private String ac_type;
    /**
     * 落地页
     */
    private String landing_page;
    /**
     * 唤醒地址,优先使用该地址,唤醒失败则使
     * 用landing_page打开落地页,详见附录4.3
     */
    private String deeplink_url;
    /**
     * 下载地址
     */
    private String download_url;
    /**
     * 包名
     */
    private String app_package;
    /**
     * 安卓应用名称
     */
    private String app_name;
    /**
     * 安卓应用开发者名称
     */
    private String advertiser_name;
    /**
     * 安卓应用版本
     */
    private String app_version;
    /**
     * 安卓应用包大小
     */
    private String package_size_bytes;
    /**
     * 安卓应用权限列表
     */
    private String permissions_url;
    /**
     * 安卓应用隐私协议
     */
    private String privacy_agreement;
    /**
     * 安卓应用权限数组
     */
    private List<YunDaPermissionRes> permission_list;
    /**
     * 广告商标地址
     */
    private String ad_logo;
    /**
     * 素材对象
     */
    private YunDaCreativeRes creative;
    /**
     * 数组，竞价通知urls,需要宏替换
     */
    private List<String> notice_success_urls;
    /**
     * 数组，竞价失败urls,需要宏替换
     */
    private List<String> notice_failed_urls;
    /**
     * 数组，曝光上报urls,需要宏替换
     */
    private List<String> imp_notice_urls;
    /**
     * 数组，点击上报urls,需要宏替换
     */
    private List<String> click_notice_urls;
    /**
     * 数组,被调起类应用安装上报（为调起类广告时，如果被调起应用已经安装的话，需进
     * 行上报）
     */
    private List<String> app_installed_notice_urls;
    /**
     * 数组,deeplink 被调用 上报 urls
     */
    private List<String> dp_attempt_notice_urls;
    /**
     * 数组,唤醒失败上报urls
     */
    private List<String> dpfail_notice_urls;
    /**
     * 数组，唤醒成功上报urls
     */
    private List<String> dpsuccess_notice_urls;
    /**
     * 数组,开始下载上报urls
     */
    private List<String> download_start_notice_urls;
    /**
     * 数组，下载完成上报urls
     */
    private List<String> download_end_notice_urls;
    /**
     * 数组，开始安装上报urls
     */
    private List<String> install_start_notice_urls;
    /**
     * 数组，安装完成上报urls
     */
    private List<String> install_end_notice_urls;
    /**
     * 数组， 安装完成启动应用上报(下载类上
     * 报)
     */
    private List<String> open_notice_urls;
    /**
     * 数组，视频播放信息上报链接,需要宏替换
     */
    private List<String> video_view_urls;
    /**
     * 数组,视频广告播放开始上报,需要宏替换
     */
    private List<String> video_start_notice_urls;
    /**
     * 数组,视频播放 1/4 进度上报 URL
     */
    private List<String> video_first_quartile_notice_urls;
    /**
     * 数组,视频播放 1/2 进度上报 URL
     */
    private List<String> video_midpoint_notice_urls;
    /**
     * 数组,视频播放 3/4 进度上报 URL
     */
    private List<String> video_third_quartile_notice_urls;
    /**
     * 数组,视频广告播放暂停上报,需要宏替换
     */
    private List<String> video_pause_notice_urls;
    /**
     * 数组,视频广告恢复播放上报,需要宏替换
     */
    private List<String> video_continue_notice_urls;
    /**
     * 数组,视频广告全屏播放上报,需要宏替换
     */
    private List<String> video_fullscreen_notice_urls;
    /**
     * 数组,视频广告跳过上报,需要宏替换
     */
    private List<String> video_skip_notice_urls;
    /**
     * 数组,视频广告静音播放上报,需要宏替换
     */
    private List<String> video_mute_notice_urls;
    /**
     * 数组，视频播放完成上报urls,需要宏替换
     */
    private List<String> video_end_notice_urls;
    /**
     * 数组,广告关闭上报(针对所有类型广告),
     * 需要宏替换
     */
    private List<String> close;
    /**
     * 微信小程序id
     */
    private String wx_mini_pro_id;
    /**
     * 微信小程序路径
     */
    private String wx_mini_pro_path;
    /**
     * 微信开放平台应用id
     */
    private String wx_app_id;
}
