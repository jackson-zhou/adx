package com.dezhong.adx.rtb.manager.zixuan.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class ZiXuanVideoRes {

    /** 视频文件地址 */
    private String url;
    /** 视频的播放时长，单位：秒（s） */
    private Integer duration;
    /** 视频宽度 */
    private Integer width;
    /** 视频高度 */
    private Integer height;
    /** 视频大小，单位：千字节（kb） */
    private Integer length;
    /** 视频允许跳过最小播放时长单位：秒（s） */
    private Integer skip;
    /** 视频封面图片地址 */
    private String cover_url;
    /** 视频播放完 成 后 需 要 展 示的 图 片 地 址,endcard_url和 endcard_html，选择其中一个有值的进行展示 */
    private String endcard_url;
    /** 视频播放完成后需要加载的 html 代码，endcard_url和 endcard_html，选择其中一个有值的进行展示 */
    private String endcard_html;
    /** 视频播放完成后显示的广告图标 */
    private String end_icon_url;
    /** 视频播放完成后显示的广告标题 */
    private String end_title;
    /** 视频播放完成后显示的广告描述 */
    private String end_description;
    /** 视频播放完成后显示的按钮文字 */
    private String end_button_text;
    /** 视频播放完成后点击的落地页，若为空则使用click_url */
    private String end_button_url;
    /** 开始播放视频时上报 */
    private List<String> video_begin_urls;
    /** 视频播放至 25%时上报 */
    private List<String> video_first_quartile_urls;
    /** 视频播放至 50%时上报 */
    private List<String> video_midpoint_urls;
    /** 视频播放至 75%时上报 */
    private List<String> video_third_quartile_urls;
    /** 视频播放完成时上报 */
    private List<String> video_end_urls;
    /** 视频静音时上报 */
    private List<String> video_mute_urls;
    /** 跳过视频时上报 */
    private List<String> video_skip_urls;
    /** 关闭视频时上报 */
    private List<String> video_close_urls;

}
