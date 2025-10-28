package com.dezhong.adx.rtb.manager.jumai.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/1/6 16:17
 */
@Data
public class JuMaiAdRes {
    /**
     * 广告竞价成功金额
     */
    private Integer price;
    /**
     * html 信息
     */
    private String html;
    /**
     * 图片宽度
     */
    private Integer w;
    /**
     * 图片高度
     */
    private Integer h;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 广告描述
     */
    private String desc;
    /**
     * 图片地址
     */
    private List<String> imgs;
    /**
     * 图片 icon
     */
    private String icon;
    /**
     * 点击行为 1:页面跳转，2 :下载，3：广点通下载
     */
    private Integer action;
    /**
     * 链接地址，如果有宏替换的标识，也需要宏替换
     */
    private String url;
    /**
     * deeplink 地址
     */
    private String durl;
    /**
     * app 包名
     */
    private String pkgname;
    /**
     * app 大小
     */
    private Integer appsize;
    /**
     * 展示上报地址
     */
    private List<String> exlist;
    /**
     * 点击上报地址
     */
    private List<String> cklist;
    /**
     * 扩展跟踪地址
     */
    private JuMaiExtendTrackingRes exttracking;
    /**
     * 激励视频相关
     */
    private JuMaiVideosRes videos;
}
