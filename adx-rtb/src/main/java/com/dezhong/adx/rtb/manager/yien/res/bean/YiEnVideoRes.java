package com.dezhong.adx.rtb.manager.yien.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/10/04 13:36
 */
@Data
public class YiEnVideoRes {
    /**
     * 视频地址
     */
    private String videoUrl;
    /**
     * 视频时长，单位秒
     */
    private Integer videoDuration;
    /**
     * 视频大小，单位 byte
     */
    private Integer size;
    /**
     * 视频宽度，单位 pixel
     */
    private Integer videoWidth;
    /**
     * 视频高度，单位 pixel
     */
    private Integer videoHeight;
    /**
     * 封面图，激励视频请用于渲染
     * endcard
     */
    private List<String> coverImgUrl;
    /**
     * 视频播放过程中或完成后显示的按钮文章
     */
    private String buttonText;
    /**
     * 视频播放完成展示图片(页面的)URL
     *
     */
    private List<String> endImgUrl;
    /**
     * 视频播放完成展示 HTML(页面)
     */
    private String endHtml;
    /**
     * 视频播放完成是否自动跳 clickUrl,
     * 默认否
     */
    private Boolean autoLanding;
    /**
     * 是否需要预先加载广告视频，默认否
     */
    private Boolean prefetch;
    /**
     * 视频播放过程中是否可以点击跳转
     * clickUrl, 默认否
     */
    private Boolean clickAble;
    /**
     * 播放多少秒才可以跳过，有值且大于 0 才处理
     */
    private Integer skipSeconds;
}
