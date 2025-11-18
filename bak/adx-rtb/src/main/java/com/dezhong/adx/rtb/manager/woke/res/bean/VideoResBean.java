package com.dezhong.adx.rtb.manager.woke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class VideoResBean {
    /*	视频广告播放时长*/
    private Integer duration;
    /*	视频覆盖页 url*/
    private String cover_src;
    /*	视频广告标识*/
    private String video_id;
    /*	视频过期时间*/
    private Long expire_time;
    /*  视频流格式：  0=Progressive 分段式下载缓冲  1=Streaming 实时流*/
    private Integer delivery;
    /*  视频编码格式：  -1=不限制0=mp4 1=3gp  2=avi 3=flv*/
    private Integer format;
    /*	视频文件URL*/
    private String src;
    /*	视频体积*/
    private Integer size;
    /*	视频码率*/
    private Integer bitrate;
    /*	视频广告播放监控事件*/
    private TrackingEventResBean tracking_event;
}
