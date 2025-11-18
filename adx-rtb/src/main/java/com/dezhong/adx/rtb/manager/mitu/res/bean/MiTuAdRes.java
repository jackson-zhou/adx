package com.dezhong.adx.rtb.manager.mitu.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class MiTuAdRes {
    /**
     * 主标题
     */
    private String title;
    /**
     * 描述
     */
    private String desc;
    /**
     * 广告宽度
     */
    private Integer ad_width;
    /**
     * 广告高度
     */
    private Integer ad_height;
    /**
     * 广告图标
     */
    private String ad_logo;
    /**
     * 图片地址数组
     */
    private List<String> imgs;
    /**
     * deeplink 退化类型，应用未安装时如何处理
     * 0 - 浏览器打开
     * 1 - 下载应用
     */
    private Integer fallback_type;
    /**
     * 广告操作行为：
     * 0 - 落地页
     * 1 - 下载
     * 2 - 唤醒
     */
    private Integer interaction_type;
    /**
     * 广告类型：
     * 1 - Banner
     * 2 - 开屏
     * 3 - 插屏
     * 4 - 信息流
     * 5 - 激励视频
     */
    private Integer ad_type;
    /**
     * 是否广点通:
     * 0 - 不是
     * 1 - 是
     */
    private Integer is_gdt;
    /**
     * 是否需要宏替换:
     * 0 - 不需要
     * 1 - 需要
     */
    private Integer replace;
    /**
     * Deeplink地址
     */
    private String deeplink;
    /**
     * 点击行为地址
     */
    private String clk;
    /**
     * 事件行为
     */
    private MiTuEventRes event;
    /**
     * 激励视频信息
     */
    private MiTuVideoRes video;
    /**
     * 激励视频事件行为
     */
    private MiTuVideoEventRes video_event;
    /**
     * App信息
     */
    private MiTuAppRes appinfo;
}
