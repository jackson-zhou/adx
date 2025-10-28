package com.dezhong.adx.rtb.manager.mitu.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class MiTuVideoEventRes {
    /**
     * 视频开始播放追踪 url 数组
     */
    private List<String> start_tracks;
    /**
     * 视频播放过程中点击追踪 url 数组
     */
    private List<String> click_tracks;
    /**
     * 视频播放完成追踪 url 数组
     */
    private List<String> complete_tracks;
    /**
     * 视频跳过播放追踪 url 数组
     */
    private List<String> skip_tracks;
    /**
     * 视频暂停播放追踪 url 数组
     */
    private List<String> stop_tracks;
    /**
     * 视频解除暂停播放追踪 url 数组
     */
    private List<String> unstop_tracks;
    /**
     * 视频静音追踪 url 数组
     */
    private List<String> mute_tracks;
    /**
     * 视频取消静音追踪 url 数组
     */
    private List<String> unmute_tracks;
    /**
     * 视频播放 1/4 追踪 url 数组
     */
    private List<String> play_first_quartile_tracks;
    /**
     * 视频播放 1/2 追踪 url 数组
     */
    private List<String> play_midpoint_tracks;
    /**
     * 视频播放 3/4 追踪 url 数组
     */
    private List<String> play_third_quartile_tracks;
    /**
     * 视频关闭 追踪 url 数组
     */
    private List<String> close_tracks;
}
