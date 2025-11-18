package com.dezhong.adx.rtb.manager.leyi.res.bean;

import lombok.Data;

import java.util.List;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 11:26
 */
@Data
public class LeYiBidRes {
    /**
     * Android 下载类广告，apk
     * 的包名
     */
    private String bundle;
    /**
     *Android 下载类广告，应用
     */
    private String appname;
    /**
     * Android 下载类广告，应用
     * 图标
     */
    private LeYiImageRes appicon;
    /**
     * 主图对象
     */
    private LeYiImageRes image;
    /**
     * 主图对象组，针对信息流
     * 多图
     */
    private List<LeYiImageRes> images;
    /**
     * 可选: icon 对象，
     */
    private LeYiImageRes logo;
    /**
     * 可选:标题对象
     */
    private String title;
    /**
     * 可选:描述对象
     */
    private String des;
    /**
     * 是否是下载类广告
     */
    private Boolean is_download;
    /**
     * 是否Deeplink 唤起广告
     */
    private Boolean is_deep;
    /**
     * 下载类的文件的下载地址
     */
    private String file_url;
    /**
     * 非下载类的网页地址
     */
    private String landing_url;
    /**
     * deeplink 地址
     */
    private String deeplink;
    /**
     * 激励视频视频对象
     */
    private LeYiVideoRes video;
    /**
     * 曝光追踪url 数组
     */
    private List<String> imp_tracks;
    /**
     * 点击追踪url 数组
     */
    private List<String> click_tracks;
    /**
     * Deeplink 唤起追踪 url 数
     * 组
     */
    private List<String> dp_tracks;
    /**
     * apk 文件下载开始追踪url
     * 数组
     */
    private List<String> down_start_tracks;
    /**
     * apk 文件下载完成追踪url
     * 数组
     */
    private List<String> down_complete_tracks;
    /**
     * apk 文件开始安装追踪url
     * 数组
     */
    private List<String> install_start_tracks;
    /**
     * apk 文件安装完成追踪url
     * 数组
     */
    private List<String> install_complete_tracks;
    /**
     * 广告关闭追踪url 数组
     */
    private List<String> ad_close_tracks;
    /**
     * 视频开始播放追踪 url  数
     * 组
     */
    private List<String> video_start_tracks;
    /**
     * 视频播放过程中点击追踪
     * url 数组
     */
    private List<String> video_click_tracks;
    /**
     * 视频播放完成追踪 url  数组
     */
    private List<String> video_complete_tracks;
    /**
     * 视频跳过播放追踪 url  数
     * 组
     */
    private List<String> video_skip_tracks;
    /**
     * 视频静音追踪url 数组
     */
    private List<String> video_mute_tracks;
    /**
     * 视频取消静音追踪 url  数
     * 组
     */
    private List<String> video_unmute_tracks;
    /**
     * 视频播放1/4 追踪url 数组
     */
    private List<String> video_play_first_quartile_tracks;
    /**
     * 视频播放 1/2 追踪ur|数组
     */
    private List<String> video_play_midpoint_tracks;
    /**
     * 视频播放3/4 追踪url 数组
     */
    private List<String> video_play_third_quartile_tracks;
    /**
     * 是否需要在终端做宏替换
     */
    private Integer macro;
}
