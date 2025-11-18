package com.dezhong.adx.rtb.manager.wangxiang.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/12/28 18:09.
 */
@Data
public class WangXiangBidExtRes {
    /**
     * 激励视频关闭播放监测链接
     */
    private List<String> closepalyurl;
    /**
     * 激励视频跳过播放监测链接
     */
    private List<String> skippalyurl;
    /**
     * 激励视频结束播放监测链接
     */
    private List<String> endpalyurl;
    /**
     * 激励视频开始播放监测链接
     */
    private List<String> startpalyurl;
    /**
     * 开始下载监测链接
     */
    private List<String> downloadurl;
    /**
     * 下载完成监测链接
     */
    private List<String> downloadedurl;
    /**
     * 开始安装监测链接
     */
    private List<String> installurl;
    /**
     * 安装完成监测链接
     */
    private List<String> installedurl;
    /**
     * deepLink
     * 监测app未安装
     */
    private List<String> deepLink_app_uninstalled;
    /**
     *deepLink监测app
     * 已安装
     */
    private List<String> deeplink_app_installed;
    /**
     *app已安装调起失败
     */
    private List<String> deeplink_app_invoke_failed;
    /**
     *app已安装调起成功
     */
    private List<String> deeplink_app_invoke_success;
    /**
     * 激活上报监测地址
     */
    private List<String> ActivedTrackUrl;
    /**
     * 静音播放上报
     */
    private List<String> Mute;
    /**
     * 关闭静音播放上报
     */
    private List<String> Unmute;
    /**
     * 视频加载完成上报
     */
    private List<String> Videoloaded;
    /**
     * 暂停播放上报
     */
    private List<String> Pause;
    /**
     * 继续播放上报
     */
    private List<String> Continue;
    /**
     * 全屏播放上报
     */
    private List<String> Fullscreen;
    /**
     * 退出全屏播放上报
     */
    private List<String> Unfullscreen;
    /**
     * 播放结束上报
     */
    private List<String> Complete;
    /**
     * 播放中断上报
     */
    private List<String> Interrupt;
    /**
     * 播放进度上报
     */
    private List<String> VideoProgress;
    /**
     * 视频播放出错上报
     */
    private List<String> VideoError;
    /**
     * 中间页关闭上报
     */
    private List<String> Middleclose;
    /**
     * 点击预览图视频播放上报
     */
    private List<String> ClickPreview;
    /**
     * 视频重新播放上报
     */
    private List<String> Replay;
    /**
     * 视频上滑事件上报
     */
    private List<String> Upslide;
    /**
     * 视频下滑事件上报
     */
    private List<String> Downslide;
}
