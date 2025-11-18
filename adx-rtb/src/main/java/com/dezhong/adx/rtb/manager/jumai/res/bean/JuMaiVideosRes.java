package com.dezhong.adx.rtb.manager.jumai.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/1/6 16:11
 */
@Data
public class JuMaiVideosRes {
    /**
     * 视频地址
     */
    private String video_url;
    /**
     * 视频广告的时长，单位秒
     */
    private Integer video_duration;
    /**
     * 是否预先加载视频
     */
    private Boolean prefetch;
    /**
     * 视频加载成功上报地址
     */
    private List<String> video_loaded_trackers;
    /**
     * 视频播放开始上报地址
     */
    private List<String> start_play_trackers;
    /**
     * 视频播放完成上报地址
     */
    private List<String> end_play_trackers;
    /**
     * 关闭视频上报地址
     */
    private List<String> video_close;
    /**
     * 跳过视频上报地址
     */
    private List<String> video_skip;
    /**
     * HTML 片段,不为空时使用,必须在视频播放完毕后再渲染 HTML片段
     */
    private String html;
    /**
     * HTML 展示上报链接
     */
    private List<String> html_exposure_tracking;
    /**
     * HTML 关闭上报链接
     */
    private List<String> html_clos_tracking;
    /**
     * 服务器激励回调上报 URL
     */
    private List<String> callback_trackers;
    /**
     * 视频播放错误上报地址
     */
    private List<String> error;
    /**
     * 播放进度上报地址
     */
    private List<JuMaiPlaypercentageRes> playpercentages;
    /**
     * 视频扩展上报地址
     */
    private JuMaiPlaytrackersRes play_trackers;
}
