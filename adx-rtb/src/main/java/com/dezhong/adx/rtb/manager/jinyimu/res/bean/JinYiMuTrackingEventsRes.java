package com.dezhong.adx.rtb.manager.jinyimu.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/08/28 12:18
 */
@Data
public class JinYiMuTrackingEventsRes {
    /**
     * 广告的一部分出现在可视区域时触发
     */
    private List<String> creativeView;
    /**
     * 视频广告开始播放时触发
     */
    private List<String> start;
    /**
     * 视频广告播放了 25%时触发
     */
    private List<String> firstQuartile;
    /**
     * 视频广告播放了 50%时触发
     */
    private List<String> midPoint;
    /**
     * 视频广告播放了 75%时触发
     */
    private List<String> thirdQuartile;
    /**
     * 视频广告播放完成时触发
     */
    private List<String> complete;
    /**
     * 用户点击暂停按钮停止播放视频广告时触发
     */
    private List<String> pause;
    /**
     * 用户在视频广告被暂停或者被停止之后，主动继续播放视频时触发
     */
    private List<String> resume;
    /**
     * 用户点击视频跳过按钮跳过视频播放
     */
    private List<String> skip;
    /**
     * 用户主动关闭视频广告声音
     */
    private List<String> mute;
    /**
     * 用户主动开启视频广告声音
     */
    private List<String> unmute;
    /**
     * 关闭视频时触发
     */
    private List<String> closeLinear;
}
