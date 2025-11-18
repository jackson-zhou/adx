package com.dezhong.adx.rtb.manager.luoying.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/3/11 16:18.
 */
@Data
public class LuoYingVideoTrackingRes {
    /**
     * 通过预览图播放
     */
    private List<String> cardClick;
    /**
     * 0为图片,1为H5
     */
    private Integer vidst;
    /**
     * 开始播放
     */
    private List<String> start;
    /**
     * 关闭上报
     */
    private List<String> close;
    /**
     * 结束上报
     */
    private List<String> end;
    /**
     * 全屏播放上报
     */
    private List<String> full;
    /**
     * 跳过上报
     */
    private List<String> skip;
    /**
     * 静音播放上报
     */
    private List<String> mute;
    /**
     * 取消静音上报
     */
    private List<String> cancelMute;
    /**
     * 暂停上报
     */
    private List<String> suspend;
    /**
     * 取消暂停上报
     */
    private List<String> cancelSuspend;
//private List<String> xAfterPlay;
    /**
     * 播放1/4上报
     */
    private List<String> firstQuartile;
    /**
     * 播放1/2上报
     */
    private List<String> midPoint;
    /**
     * 播放3/4上报
     */
    private List<String> thirdQuartile;
}
