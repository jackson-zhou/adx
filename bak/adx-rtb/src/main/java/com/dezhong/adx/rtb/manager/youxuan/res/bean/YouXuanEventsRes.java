package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 15:03
 */
@Data
public class YouXuanEventsRes {
    /**
     * 曝光监测地址；需要按照规则进行宏替换
     */
    private List<String> imp_urls;
    /**
     * 点击监测地址；需要按照规则进行宏替换
     */
    private List<String> click_urls;
    /**
     * 开始下载监测地址；需要按照规则进行宏替换
     */
    private List<String> start_dod_urls;
    /**
     * 下载完成监测地址；需要按照规则进行宏替换
     */
    private List<String> finish_dod_urls;
    /**
     * 开始安装监测地址；需要按照规则进行宏替换
     */
    private List<String> start_install_urls;
    /**
     * 安装完成监测地址；需要按照规则进行宏替换
     */
    private List<String> finish_install_urls;
    /**
     * 安装激活监测地址；需要按照规则进行宏替换
     */
    private List<String> active_urls;
    /**
     * 开始播放监测地址；需要按照规则进行宏替换
     */
    private List<String> start_play_urls;
    /**
     * 播放到25%监测地址；需要按照规则进行宏
     * 替换
     */
    private List<String> start_25play_urls;
    /**
     * 播放到50%监测地址；需要按照规则进行宏
     * 替换
     */
    private List<String> start_50play_urls;
    /**
     * 播放75%监测地址；需要按照规则进行宏替
     * 换
     */
    private List<String> start_75play_urls;
    /**
     * 激励视频第一次播放到3秒位置的播放监测地
     * 址；需要按照规则进行宏替换
     */
    private List<String> start_play3s_urls;
    /**
     * 激励视频第一次播放到5秒位置的播放监测地
     * 址；需要按照规则进行宏替换
     */
    private List<String> start_play5s_urls;
    /**
     * 暂停播放监测地址；需要按照规则进行宏替换
     */
    private List<String> pause_play_urls;
    /**
     * 恢复播放监测地址；需要按照规则进行宏替换
     */
    private List<String> replay_urls;
    /**
     * 播放完成监测地址；需要按照规则进行宏替换
     */
    private List<String> finish_play_urls;
    /**
     * deeplink广告，尝试调起上报监测链接
     */
    private List<String> deeplink_pre_urls;
    /**
     * eeplink成功监测地址；需要按照规则进行宏
     * 替换
     */
    private List<String> deeplink_urls;
    /**
     * deeplink失败监测地址；需要按照规则进行宏
     * 替换
     */
    private List<String> deeplink_furls;
    /**
     * 播放进度监测地址；需要按照规则进行宏替换
     */
    private List<String> step_play_urls;
    /**
     * 静音播放监测地址；需要按照规则进行宏替换
     */
    private List<String> mute_play_urls;
    /**
     * 跳过视频监测地址；需要按照规则进行宏替换
     */
    private List<String> skip_play_urls;
    /**
     * 关闭视频监测地址；需要按照规则进行宏替换
     */
    private List<String> close_play_urls;
}
