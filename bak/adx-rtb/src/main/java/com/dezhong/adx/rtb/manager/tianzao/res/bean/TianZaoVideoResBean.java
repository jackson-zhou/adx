package com.dezhong.adx.rtb.manager.tianzao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
public class TianZaoVideoResBean {
    /*	Required	视频地址 */
    private String videoUrl;
    /*	Required	视频时长，单位秒 */
    private int videoDuration;
    /*	Required	视频大小，单位 byte */
    private int size;
    /*	Optional	视频宽度，单位 pixel */
    private int videoWidth;
    /*	Optional	视频高度，单位 pixel */
    private int videoHeight;
    /*	Optional	封面图，激励视频请用于渲染endcard */
    private List<String> coverImgUrl;
    /*	Optional	视频播放过程中或完成后显示的按钮文章 */
    private String buttonText;
    /*	Optional	视频播放完成展示图片(页面的)URL */
    private List<String> endImgUrl;
    /*	Optional	视频播放完成展示 HTML(页面) */
    private String endHtml;
    /*	Optional	视频播放完成是否自动跳 clickUrl,默认否 */
    private Boolean autoLanding;
    /*	Optional	是否需要预先加载广告视频，默认否 */
    private Boolean prefetch;
    /*	Optional	视频播放过程中是否可以点击跳转clickUrl, 默认否 */
    private Boolean clickAble;
    /*	Optional	播放多少秒才可以跳过，有值且大于 0 才处理 */
    private Integer skipSeconds;
}
