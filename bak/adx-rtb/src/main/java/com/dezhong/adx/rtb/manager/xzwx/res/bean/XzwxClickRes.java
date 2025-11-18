package com.dezhong.adx.rtb.manager.xzwx.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/16 14:57.
 */
@Data
public class XzwxClickRes {
    /**
     * 点 击 上 报
     * <p>
     * URLs
     */
    private List<String> report_click;
    /**
     * 展 示 上 报
     * <p>
     * URLs
     */
    private List<String> report_impress;
    /**
     * deeplink	点
     * <p>
     * 击上报 URLs
     */
    private List<String> report_deeplink_click;
    /**
     * deeplink	唤
     * <p>
     * 醒成功
     */
    private List<String> report_deeplink_success;
    /**
     * deeplink	唤
     * <p>
     * 醒失败
     */
    private List<String> report_deeplink_fail;
    /**
     * deeplink app
     *
     * 未安装
     */
    private List<String> report_deeplink_uninstall;
    /**
     *deeplink app
     *
     * 已安装
     */
    private List<String> report_deeplink_install;
    /**
     *Deeplink  唤
     *
     * 起尝试上报
     */
    private List<String> report_deeplink_try;
    /**
     *用户已经安装了 APP，直接打开APP 回传
     * 打开检测
     */
    private List<String> report_open;
    /**
     *下载开始上报
     *
     * URLs
     */
    private List<String> report_startdown;
    /**
     *下载暂停上报
     *
     * URLs
     */
    private List<String> report_downpause;
    /**
     *下载继续上报
     *
     * URLs
     */
    private List<String> report_downcontinue;
    /**
     *下载完成上报
     *
     * URLs
     */
    private List<String> report_downsucc;
    /**
     *下载删除上报
     *
     * URLs
     */
    private List<String> report_downdelete;
    /**
     *安装开始上报
     *
     * URLs
     */
    private List<String> report_startinstall;
    /**
     * 安装完成上报
     *
     * URLs
     */
    private List<String> report_installsucc;
    /**
     *应用打开上报
     *
     * URLs
     */
    private List<String> report_appactive;
    /**
     *安装后激活失
     *
     * 败上报 URLs
     */
    private List<String> report_appactive_fail;
    /**
     *该设备上已有app 直接打开
     * 上报 URLs
     */
    private List<String> report_app_exists;
    /**
     *静音事件上报
     * URLs（激励视频）
     */
    private List<String> report_video_mute;
    /**
     *关闭静音事件上 报	URLs
     * （激励视频）
     */
    private List<String> report_video_unmute;
    /**
     *关闭视频事件上 报	URLs
     * （激励视频）
     */
    private List<String> report_video_close;
    /**
     *视频加载成功
     *
     * 上报 URLs
     */
    private List<String> report_video_load;
    /**
     *视频加载失败
     *
     * 上报 URLs
     */
    private List<String> report_video_load_fail;
    /**
     * 视频播放事件
     *
     * 上报 URLs
     */
    private List<String> report_video_play;
    /**
     *视频暂定事件
     *
     * 上报 URLs
     */
    private List<String> report_video_pause;
    /**
     *视频再次播放
     *
     * 上报 URLS
     */
    private List<String> report_video_continue;
    /**
     *视频全屏事件
     *
     * 上报 URLs
     */
    private List<String> report_video_fullscreen;
    /**
     *视频退出全屏事 件 上 报
     * URLs
     */
    private List<String> report_video_unfullscreen;
    /**
     *视频播放完成
     *
     * 上报 URLs
     */
    private List<String> report_video_complete;
    /**
     *视频中途关闭
     *
     * 上报 URLs
     */
    private List<String> report_video_interrupt;
    /**
     *中间页被关闭
     *
     * 上报 URLs
     */
    private List<String> report_video_pageclose;
    /**
     *视频跳过上报
     *
     * URLs
     */
    private List<String> report_video_skip;
    /**
     *视频播放过程
     *
     * 上报 URLs
     */
    private List<String> report_video_play_percentage;
    /**
     *播放视频出错
     *
     * 上报 URLs
     */
    private List<String> report_video_error;
    /**
     * 视频广告播放
     *
     * 中点击 URLs
     */
    private List<String> report_video_click;
}
