package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/23 10:28
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingEventTrackRes {
    /**
     * 事件类型包含宏替换：
     * 1:start 视频播放开始（根据广告主不同，可能需要支持视屏宏替换）
     * 2：firstQuartile 视频播放至 25%时， 3：midpoint，视频播放 50%时， 4：thirdQuartile，视频播放至 75%时，
     * 5：end，视频播放完成时，（根据广告主不同，可能需要支持视屏宏替换）
     * 6：mute，视频静音时上报，
     * 7：视屏全屏播放 8：skip：跳过视频时， 9：close 关闭视频时， 10：视频加载成功监控地址
     * 11：app_uninstalled， deepLink 监测 app 未安装，
     * 12：app_installed， deepLink 监测 app 已安装，
     * 13：app_invoke_failed， app 已安装调起失败；
     * 14：app_invoke_success， app 已安装调起成功，
     * 15：视频播放失败监控地址
     * 16：关闭视频静音时监控地址
     * 17：暂停检测地址
     * 18：重新播放事件监控地址
     * 19：退出全屏播放监控地址
     * 20：视频播放中途关闭（根据广告主不同，可能需要支持视屏宏替换）
     */
    private Integer eventType;
    /**
     * 事件监测 url 链接列表
     */
    private List<String> eventTrackUrls;
}
