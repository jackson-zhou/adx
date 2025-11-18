package com.dezhong.adx.rtb.manager.youliangda.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class YouLiangDaVideoRes {
    /**
     * 视频⽂件的url，流视频⽂件为转码以后的地址
     */
    private String url;
    /**
     * 视频⻓度，单位为毫秒
     */
    private Float duration;
    /**
     * 视频⼤⼩。单位为byte
     */
    private Integer size;
    /**
     * 视频宽度，单位为pixe
     */
    private Integer width;
    /**
     * 视频⾼度，单位为pixel
     */
    private Integer height;
    /**
     * 视频封⾯图地址列表
     */
    private List<String> coverImages;
    /**
     * 视频⼴告过程中的按钮⽂字
     */
    private String button;
    /**
     * 视频播放完成是否⾃动跳转clickUrl，默认否
     */
    private Boolean autoLanding;
    /**
     * 是否需要预先加载⼴告视频，默认否
     */
    private Boolean preLoad;
    /**
     * 视频允许跳过最⼩播放时⻓
     * 0为不允许跳过，单位为秒
     */
    private Integer skip;
    /**
     * 视频播放完后需要展示的图⽚地址列表
     */
    private List<String> endImages;
    /**
     * 视频播放完后需要展示的html代码需要使⽤ webview 对其渲染
     */
    private String endHtml;
    /**
     * 视频⼴告结束的按钮⽂字
     */
    private String endButton;
    /**
     * 视屏⼴告icon地址
     */
    private String endIcon;
    /**
     * 视屏⼴告标题
     */
    private String endTitle;
    /**
     * 视屏⼴告描述
     */
    private String endDesc;
}
