package com.dezhong.adx.rtb.manager.meitu.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/1/9 12:09.
 */
@Data
public class MeiTuMonitorRes {
    /**
     * 曝光上报链接集合
     */
    private List<String> show_url;
    /**
     * 点击行为上报链接集合
     */
    private List<String> click_url;
    /**
     * 开始下载上报链接集合，仅 app 下载安装类广告
     */
    private List<String> download_begin_url;
    /**
     * 下载完成上报链接集合，仅 app 下载安装类广告
     */
    private List<String> download_succ_url;
    /**
     * app 开始安装上报链接集合，仅 app 下载安装类广告
     */
    private List<String> install_begin_url;
    /**
     * app 安装完成上报链接集合，仅 app 下载安装类广告
     */
    private List<String> install_succ_url;
    /**
     * 唤起检测链接，当点击广告唤起 app 时调用
     */
    private List<String> deeplink_open_url;
}
