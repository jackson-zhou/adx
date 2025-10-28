package com.dezhong.adx.rtb.manager.szyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/1/3 9:58.
 */
@Data
public class SZYDTrackingRes {
    /**
     * 当⼴告被点击时上报
     */
    private List<String> click_trackers;
    /**
     * 当⼴告被展⽰时上报
     */
    private List<String> imp_trackers;
    /**
     * ⽤ deeplink 唤醒成功后上报
     */
    private List<String> dplk_trackers;
    /**
     * ⽤ deeplink 唤醒失败后上报
     */
    private List<String> dplk_fail_trackers;
    /**
     * 开始⽤ deeplink 尝试唤醒时上报
     */
    private List<String> dplk_try_trackers;
    /**
     * 视频开始播放监测 URL，在视频开始播放时上报
     */
    private List<String> player_start_trackers;
    /**
     * 视频播放完成监测 URL，在视频播放完成时上报
     */
    private List<String> player_end_trackers;
    /**
     * 视频有效播放监测 URL，在视频播放时⻓过半时上报
     */
    private List<String> player_valid_trackers;
    /**
     * 视频播放 1/4 追踪 url 数组
     */
    private List<String> player_first_quartile_trackers;
    /**
     * 视频播放 1/2 追踪 url 数组
     */
    private List<String> player_midpoint_trackers;
    /**
     * 视频播放 3/4 追踪 url 数组
     */
    private List<String> player_third_quartile_trackers;
    /**
     * 通过⼴告开始下载时上报
     */
    private List<String> download_trackers;
    /**
     * 通过⼴告完成下载时上报
     */
    private List<String> downloaded_trackers;
    /**
     * 通过⼴告下载并完成安装时上报
     */
    private List<String> installed_trackers;
    /**
     * 开始安装上报数组
     */
    private List<String> install_trackers;
    /**
     * 安装后激活打开App后上报数组
     */
    private List<String> active_trackers;

}
