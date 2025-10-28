package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/10/25 17:16.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouMonitorRes {
    /**
     * 落地页 url
     */
    private List<String> page_urls;
    /**
     * 点击上报 url
     */
    private List<String> click_urls;
    /**
     * 曝光 url
     */
    private List<String> imp_urls;
    /**
     * 竞价成功通知的 url
     */
    private List<String> win_notice_urls;
    /**
     * 竞价失败通知的 url
     */
    private List<String> failed_notice_urls;
    /**
     * 小程序跳转状态上报
     */
    private List<String> mp_urls;
    /**
     * 安装开始监测
     */
    private List<String> app_start_install_urls;
    /**
     * 安装完成监测
     */
    private List<String> app_installed_urls;
    /**
     * 安装失败监测
     */
    private List<String> app_install_failed_urls;
    /**
     * 安装激活监测
     */
    private List<String> app_installed_active_urls;
    /**
     * 检测未安装
     */
    private List<String> app_uninstalled_urls;
    /**
     * 开始播放上报
     */
    private List<String> start_urls;
    /**
     * 播放了 25%时上报
     */
    private List<String> first_quartile_urls;
    /**
     * 播放了 50%时上报
     */
    private List<String> mid_quartile_urls;
    /**
     * 播放了 75%时上报
     */
    private List<String> third_quartile_urls;
    /**
     * 播放完成之后上报
     */
    private List<String> complete_urls;
    /**
     * 暂停上报
     */
    private List<String> pause_urls;
    /**
     * 恢复播放上报
     */
    private List<String> resume_urls;
    /**
     * 关闭上报
     */
    private List<String> close_urls;
    /**
     * 跳过播放上报
     */
    private List<String> skip_urls;
    /**
     * Deeplink 唤醒成功监测信息
     */
    private List<String> deeplink_success;
    /**
     * Deeplink 唤醒失败监测信息
     */
    private List<String> deeplink_failed;
    /**
     * Deeplink 唤醒开始监测信息
     */
    private List<String> deeplink_start;
    /**
     * 下载开始
     */
    private List<String> download_start;
    /**
     * 下载完成
     */
    private List<String> download_finish;
}
