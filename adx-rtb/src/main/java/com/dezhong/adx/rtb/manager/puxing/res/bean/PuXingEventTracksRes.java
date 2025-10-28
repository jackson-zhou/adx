package com.dezhong.adx.rtb.manager.puxing.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/28 16:59.
 */
@Data
public class PuXingEventTracksRes {
    /**
     * 广告加载完成
     */
    private List<String> load;
    /**
     * 广告跳过
     */
    private List<String> skip;
    /**
     * 曝光
     */
    private List<String> imp;
    /**
     * 点击
     */
    private List<String> clk;
    /**
     * 打开落地页
     */
    private List<String> open;
    /**
     * 下载开始
     */
    private List<String> ds;
    /**
     * 下载完成
     */
    private List<String> dc;
    /**
     * 下载失败
     */
    private List<String> dFail;
    /**
     * 下载暂停
     */
    private List<String> dPause;
    /**
     * 下载继续
     */
    private List<String> dResume;
    /**
     * 下载删除
     */
    private List<String> dDel;
    /**
     * 安装开始
     */
    private List<String> iS;
    /**
     * 安装完成
     */
    private List<String> ic;
    /**
     * 安装失败
     */
    private List<String> iFail;
    /**
     * 广告关闭
     */
    private List<String> adClose;
    /**
     * 减少此类广告
     */
    private List<String> reduce;
    /**
     * 广告缓存完成
     */
    private List<String> cache;
    /**
     * 广告错误
     */
    private List<String> error;
    /**
     * dp检测到应用已安装
     */
    private List<String> dpApp;
    /**
     * dp检测到应用未安装
     */
    private List<String> dpAppFail;
    /**
     * dp尝试
     */
    private List<String> dpTry;
    /**
     * dp成功
     */
    private List<String> dp;
    /**
     * dp失败
     */
    private List<String> dpFail;
    /**
     * 打开应用
     */
    private List<String> active;
    /**
     * 打开应用失败
     */
    private List<String> activeFail;
    /**
     * 视频加载完成
     */
    private List<String> loadPlay;
    /**
     * 视频加载失败
     */
    private List<String> loadFailPlay;
    /**
     * 视频开始播放
     */
    private List<String> startPlay;
    /**
     * 视频播放失败
     */
    private List<String> failPlay;
    /**
     * 视频关闭播放
     */
    private List<String> closePlay;
    /**
     * 视频全屏播放
     */
    private List<String> fullScreenPlay;
    /**
     * 视频退出全屏播放
     */
    private List<String> exitFullScreenPlay;
    /**
     * 视频播放过程中点击
     */
    private List<String> clkPlay;
    /**
     * 视频暂停播放
     */
    private List<String> stopPlay;
    /**
     * 视频暂停后继续播放
     */
    private List<String> resumePlay;
    /**
     * 视频静音播放
     */
    private List<String> mutePlay;
    /**
     * 视频取消静音播放
     */
    private List<String> unMutePlay;
    /**
     * 视频播放完成
     */
    private List<String> completePlay;
    /**
     * 视频重播
     */
    private List<String> rePlay;
    /**
     * 视频跳过播放
     */
    private List<String> skipPlay;
    /**
     * 视频上滑
     */
    private List<String> upScrollPlay;
    /**
     * 视频下滑
     */
    private List<String> downScrollPlay;
    /**
     * 视频播放1/4
     */
    private List<String> firstQuartilePlay;
    /**
     * 视频播放1/2
     */
    private List<String> midpointPlay;
    /**
     * 视频播放3/4
     */
    private List<String> thirdQuartilePlay;
}
