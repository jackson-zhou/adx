package com.dezhong.adx.rtb.manager.woke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class TrackingEventResBean {
    /*  广告的一部分🎧现在可视区域时触发*/
    private List<String> creativeView;
    /*  视频广告开始播放时触发*/
    private List<String> start;
    /*  视频广告播放了  25%时触发*/
    private List<String> firstQuartile;
    /*  视频广告播放了  50%时触发*/
    private List<String> midPoint;
    /*  视频广告播放了  75%时触发*/
    private List<String> thirdQuartile;
    /*  视频广告播放完成之后触发*/
    private List<String> complete;
    /*  用户点击暂停按钮停止播放视频广告时触发*/
    private List<String> pause;
    /*  用户在视频广告被暂停或者被停止之后，主动继续播  放视频时触发*/
    private List<String> resume;
    /*  用户点击视频跳过按钮跳过视频播放*/
    private List<String> skip;
    /*  用户主动关闭视频广告声音*/
    private List<String> mute;
    /*  用户主动开启视频广告声音*/
    private List<String> unmute;
    /*  重播视频*/
    private List<String> replay;
    /*  关闭视频*/
    private List<String> closeLinear;
    /*  全屏*/
    private List<String> fullscreen;
    /*  退🎧全屏*/
    private List<String> exitFullscreen;
    /*  上滑事件*/
    private List<String> upscroll;
    /*  下滑事件*/
    private List<String> downscroll;
}
