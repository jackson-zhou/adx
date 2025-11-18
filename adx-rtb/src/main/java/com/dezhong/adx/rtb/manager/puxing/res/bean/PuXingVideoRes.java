package com.dezhong.adx.rtb.manager.puxing.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/27 19:22.
 */
@Data
public class PuXingVideoRes {
    /**
     * 视频⼴告播放时长，单位s
     */
    private Integer duration;
    /**
     * 视频结束后，如果有返回值，可以使⽤webview渲染该html⽚段
     */
    private String endCardHtml;
    /**
     * 视频结束后，如果有返回值，可以加载此图⽚
     */
    private String endCardUrl;
    /**
     * 素材高度, 像素
     */
    private Integer h;
    /**
     * 视频⽅向，1=横屏，2=竖屏，默认为竖屏
     */
    private Integer orientation;
    /**
     * 视频是否可以预加载，0、1（当下只⽀持0）
     */
    private Integer prefetch;
    /**
     * 视频⼤⼩，单位：kb
     */
    private Integer size;
    /**
     * 是否允许跳过，0、1
     */
    private Integer skip;
    /**
     * 视频允许跳过最⼩播放时⻓，单位：秒，当skip=1时有效
     */
    private Integer skipMinTime;
    /**
     * 视频格式，⽐如：mp4
     */
    private String type;
    /**
     * 视频地址
     */
    private String url;
    /**
     * 素材宽度, 像素
     */
    private Integer w;
}
