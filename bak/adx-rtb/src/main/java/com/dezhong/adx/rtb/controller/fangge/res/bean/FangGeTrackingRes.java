package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/3/13 18:07.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeTrackingRes {
    /**
     * 落地⻚,下载类⼴告放下地地址
     */
    private String landing_page;
    /**
     * deeplink
     */
    private String deep_link;
    /**
     * 唤起的微信⼩程序id
     */
    private String wx_program_id;
    /**
     * 微信⼩程序唤起后打开的⻚⾯路径,默认是⼩程序主⻚
     */
    private String wx_program_path;
    /**
     * 曝光上报地址，⽀持宏替换
     */
    private List<String> imp_trackers;
    /**
     * 点击上报地址，⽀持宏替换
     */
    private List<String> clk_trackers;
    /**
     * dp唤起成功监测链接，⽀持宏替换
     */
    private List<String> deeplink_tracker;
    /**
     * 下载开始上报地址, ⽀持宏替换
     */
    private List<String> download_start;
    /**
     * 下载完成上报地址，⽀持宏替换
     */
    private List<String> download_end;
    /**
     * 安装开始上报地址，⽀持宏替换
     */
    private List<String> install_start;
    /**
     * 安装成功上报地址，⽀持宏替换
     */
    private List<String> install_end;
    /**
     * 视频播放开始，⽀持宏替换
     */
    private List<String> video_start_play;
    /**
     * 视频播放25%，⽀持宏替换
     */
    private List<String> video_25_play;
    /**
     * 视频播放50%，⽀持宏替换
     */
    private List<String> video_50_play;
    /**
     * 视频播放75%，⽀持宏替换
     */
    private List<String> video_70_play;
    /**
     * 视频播放完成，⽀持宏替换
     */
    private List<String> video_end_play;
}
