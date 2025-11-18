package com.dezhong.adx.rtb.manager.ltmb.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/4/2 11:18.
 */
@Data
public class LtmbTrackingRes {
    /**
     * 事件类型
     */
    private String event;
    /**
     * 上报 Url 地址：
     * VIDEO_SKIP 视频跳过播放
     * VIDEO_MUTE 视频静音播放
     * VIDEO_UNMUTE 视频取
     * 消静音播放
     * VIDEO_PAUSE 视频暂
     * 停播放
     * VIDEO_REPLAY 视频取
     * 消暂停继续播放
     * VIDEO_FULL 视频全屏播放
     * VIDEO_UNFULL 视频退
     * 出全屏播放
     * VIDEO_LOAD_SUCCESS
     * 视频加载成功
     * VIDEO_ LOAD_ FAIL 视
     * 频加载失败
     * VIDEO_ONE_QUARTER
     * 视频播放 1/4 VIDEO_HALF 视频播放 2/4
     * VIDEO_THREE_QUARTER
     * 视频播放 3/4
     */
    private List<String> urls;
}
