package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiTrackingEventsRes {
    /**
     * 广告的一部分出现在可视区域时触发
     */
    private List<XianTuiTrackingUrlRuleRes> creativeView;
    /**
     * 视频广告开始播放时触发
     */
    private List<XianTuiTrackingUrlRuleRes> start;
    /**
     * 视频广告播放了 25%时触发
     */
    private List<XianTuiTrackingUrlRuleRes> firstQuartile;
    /**
     * 视频广告播放了 50%时触发
     */
    private List<XianTuiTrackingUrlRuleRes> midPoint;
    /**
     * 视频广告播放了 75%时触发
     */
    private List<XianTuiTrackingUrlRuleRes> thirdQuartile;
    /**
     * 视频广告播放完成时触发
     */
    private List<XianTuiTrackingUrlRuleRes> complete;
    /**
     * 用户点击暂停按钮停止播放视频广告时触发
     */
    private List<XianTuiTrackingUrlRuleRes> pause;
    /**
     * 用户在视频广告被暂停或者被停止之后，主动继续播放视频时触发
     */
    private List<XianTuiTrackingUrlRuleRes> resume;
    /**
     * 用户点击视频跳过按钮跳过视频播放
     */
    private List<XianTuiTrackingUrlRuleRes> skip;
    /**
     * 用户主动关闭视频广告声音
     */
    private List<XianTuiTrackingUrlRuleRes> mute;
    /**
     * 用户主动开启视频广告声音
     */
    private List<XianTuiTrackingUrlRuleRes> unmute;
    /**
     * 关闭视频时触发
     */
    private List<XianTuiTrackingUrlRuleRes> closeLinear;
}
