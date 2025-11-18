package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class BaiXunVideoAdRes {
    /**
     * 视频地址
     */
    private String url;
    /**
     * 激励视频前置图片地址
     */
    private String preimage;
    /**
     * 视频时长，单位秒
     */
    private Integer duration;
    /**
     * 播放进度监测
     */
    private List<BaiXunProgressTrackRes> tracks;
    /**
     * “跳过播放”监测上报
     */
    private List<String> skiptrack;
    /**
     * “暂停播放”监测上报
     */
    private List<String> pausetrack;
    /**
     * “中止播放(关闭视频)”监测上报
     */
    private List<String> stoptrack;
    /**
     * 播放完成后展示的图片地址
     */
    private String afterimage;
    /**
     * 视频信息流标题
     */
    private String title;
    /**
     * 视频信息流描述
     */
    private String desc;
    /**
     * 视频播放完成后展示的 html
     */
    private String afterhtml;
}
