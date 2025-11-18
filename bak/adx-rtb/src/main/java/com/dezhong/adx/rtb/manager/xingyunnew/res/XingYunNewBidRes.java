package com.dezhong.adx.rtb.manager.xingyunnew.res;

import groovy.lang.GString;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/8/28 12:13.
 */
@Data
public class XingYunNewBidRes {
    /**
     * ⼴告类型 ret为1时必传
     * 1:图⽚⼴告; 2:deeplink⼴告; 3:h5源码; 4:下载类⼴告;5:
     * ⼩程序唤起⼴告
     */
    private Integer ad_type;
    /**
     * ⼴告形式类型
     * 1:上⽂下图;2:组图样式(⼀般为3图);3:左图右⽂;4:纯图;5:
     * 左⽂右图;6:上图下⽂;7:视频;
     */
    private Integer ad_style;
    /**
     * 图⽚链接， ad_style为1、3、4时必传； ad_style为7时，此字段为视频封⾯链接
     */
    private String image_url;
    /**
     * 图⽚链接数组，ad_style=2时必传, 通常为3图
     */
    private List<String> image_urls;
    /**
     * 点击链接，ad_type=4时为下载链接
     */
    private String url;
    /**
     * 出价明⽂，单位为分(竞价模式存在)
     */
    private Integer price;
    /**
     * 竞胜上报链接，竞胜时由服务端上报(竞价模式存在)，需要替换价格宏
     */
    private String win_notice;
    /**
     * ⼴告标题
     */
    private String title;
    /**
     * ⼴告描述
     */
    private String desc;
    /**
     * h5类型⼴告源码，需要客户端加载
     */
    private String h5_src;
    /**
     * deeplink⼴告链接 ad_type为2时必传
     */
    private String deeplink_url;
    /**
     * ⼩程序原始ID
     * ad_type为5时必传(⼩程序唤起上报链接同deeplink⼴告)
     */
    private String applet_id;
    /**
     * ⼩程序原始ID
     */
    private String applet_path;
    /**
     * ad_type为5时必传(⼩程序唤起上报链接同deeplink⼴告)
     */
    private String app_name;
    /**
     * ⼩程序⻚⾯的可带参路径
     */
    private String app_package;
    /**
     * 应⽤名，ad_type=4时可能存在
     */
    private String app_developer;
    /**
     * 应⽤包名，ad_type=4时可能存在
     */
    private String app_privacy_policy;
    /**
     * 应⽤开发者名称，ad_type=4时可能存在
     */
    private String app_permission;
    /**
     * 应⽤权限，ad_type=4时可能存在
     */
    private String app_size;
    /**
     * 应⽤⼤⼩，单位KB，ad_type=4时可能存在
     */
    private String icon;
    /**
     * 品牌logo、⼴告主头像等
     */
    private String icon_text;
    /**
     * 按钮⽂案，⽐如：查看详情、点击下载等
     */
    private Integer width;
    /**
     * 素材宽，单位：px（视频⼴告通⽤）
     */
    private Integer height;
    /**
     * 素材⾼，单位：px（视频⼴告通⽤）
     */
    private String video_url;
    /**
     * 视频地址
     */
    private String video_end_card_url;
    /**
     * 视频结束后，如果有返回值，可以加载此图⽚
     */
    private String video_end_card_html;
    /**
     * 视频结束后，如果有返回值，可以使⽤webview渲染该
     */
    private Integer video_prefetch;
    /**
     * html⽚段
     */
    private Float video_duration;
    /**
     * 视频是否可以预加载，0、1（当下只⽀持0）
     */
    private Long video_size;
    /**
     * 视频时⻓，单位：秒
     */
    private String video_type;
    /**
     * 视频⼤⼩，单位：kb
     */
    private Integer video_skip;
    /**
     * 视频格式，⽐如：mp4
     */
    private Integer video_orientation;
    /**
     * 视频允许跳过最⼩播放时⻓，单位：秒，当skip=1时有效
     */
    private Integer video_skip_min_time;
    /**
     * 展示上报链接
     */
    private List<String> show_urls;
    /**
     * 点击上报链接
     */
    private List<String> click_urls;
    /**
     * deeplink唤醒成功后上报 ad_type为2时必传
     */
    private List<String> deeplink_report;
    /**
     * deeplink唤醒失败后必须上报
     */
    private List<String> deeplink_fail_urls;
    /**
     * 开始下载上报链接，ad_type为4必传
     */
    private List<String> start_download_urls;
    /**
     * 下载完成上报链接，ad_type为4必传
     */
    private List<String> finish_download_urls;
    /**
     * 开始安装上报链接，ad_type为4必传
     */
    private List<String> start_install_urls;
    /**
     * 安装完成上报链接，ad_type为4必传
     */
    private List<String> finish_install_urls;
    /**
     * 视频播放开始时上报
     */
    private List<String> video_start_urls;
    /**
     * 视频播放25%时上报
     */
    private List<String> video_quarter_urls;
    /**
     * 视频播放50%时上报
     */
    private List<String> video_half_urls;
    /**
     * 视频播放75%时上报
     */
    private List<String> video_three_quarters_urls;
    /**
     * 视频播放完成时上报
     */
    private List<String> video_end_urls;
    /**
     * 视频开启静⾳时上报
     */
    private List<String> video_mute_urls;
    /**
     * 视频关闭静⾳时上报
     */
    private List<String> video_unmute_urls;
    /**
     * 视频跳过时上报
     */
    private List<String> video_skip_urls;
    /**
     * 视频关闭时上报
     */
    private List<String> video_close_urls;
    /**
     * 视频暂停时上报
     */
    private List<String> video_pause_urls;
    /**
     * 视频暂停再开始时上报
     */
    private List<String> video_resume_urls;
    /**
     * 视频重播时上报
     */
    private List<String> video_replay_urls;
    /**
     * 视频全屏时上报
     */
    private List<String> video_fullscreen_urls;
    /**
     * 视频退出全屏时上报
     */
    private List<String> video_exit_fullscreen_urls;
    /**
     * 视频上滑时上报
     */
    private List<String> video_up_scroll_urls;
    /**
     * 视频下滑时上报
     */
    private List<String> video_down_scroll_urls;
}
