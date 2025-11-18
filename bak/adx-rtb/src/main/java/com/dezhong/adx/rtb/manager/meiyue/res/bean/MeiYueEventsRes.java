package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/24 11:40.
 */
@Data
public class MeiYueEventsRes {
    /**
     * 展示上报
     */
    private List<String> imp;
    /**
     * 点击上报
     */
    private List<String> clk;
    /**
     * 广告关闭事件
     */
    private List<String> cls;
    /**
     * 开始下载上报
     */
    private List<String> dlstart;
    /**
     * 完成下载上报
     */
    private List<String> dlend;
    /**
     * 开始安装上报
     */
    private List<String> iststart;
    /**
     * 完成安装上报
     */
    private List<String> istend;
    /**
     * 视频开始播放上报
     */
    private List<String> vstart;
    /**
     * 视频播放 25%上报
     */
    private List<String> v25;
    /**
     * 视频播放 50%上报
     */
    private List<String> v50;
    /**
     * 视频播放 75%上报
     */
    private List<String> v75;
    /**
     * 视频播放结束上报
     */
    private List<String> vend;
    /**
     * deep link 调起上报
     */
    private List<String> dp;
}
