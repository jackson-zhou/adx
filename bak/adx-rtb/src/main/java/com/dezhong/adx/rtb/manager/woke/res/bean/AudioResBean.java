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
public class AudioResBean {
    /*	当前音频文件的格式 如：MP3*/
    private String type;
    /*	音频文件url 地址*/
    private String url;
    /*	该段音频的时长，单位：秒*/
    private Integer duration;
    /*	音频文件码率 单位 kbps*/
    private Integer bitrate;
    /*	音视频广告播放监控事件*/
    private TrackingEventResBean tracking_event;
}

