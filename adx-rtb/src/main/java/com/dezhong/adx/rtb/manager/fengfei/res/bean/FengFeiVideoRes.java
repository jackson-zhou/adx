package com.dezhong.adx.rtb.manager.fengfei.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl Created on 2022/11/21 11:55.
 */
@Data
public class FengFeiVideoRes {
    /**
     * 视频地址
     */
    private String video_url;
    /**
     * 视频时长
     */
    private String video_time;
    /**
     * 视频大小
     */
    private String video_size;
    /**
     * 视频封面图
     */
    private String cover_url;
    /**
     * 视频开始播放监测地址
     */
    private List<String> video_begin;
    /**
     * 视频播放 25%监测
     */
    private List<String> first_quartile_urls;
    /**
     * 视频播放 50%
     */
    private List<String> mid_point_urls;
    /**
     * 视频播放 75%
     */
    private List<String> third_quartile_urls;
    /**
     * 视频播放完成监测
     */
    private List<String> video_end;
}
