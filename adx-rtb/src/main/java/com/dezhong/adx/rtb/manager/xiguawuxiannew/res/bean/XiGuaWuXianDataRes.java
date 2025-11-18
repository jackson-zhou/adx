package com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author zby  2023/2/1 11:01
 */
@Data
public class XiGuaWuXianDataRes {


    /**
     * 广告标题
     */
    private String title;

    /**
     * 	广告描述
     */
    private String des;

    /**
     * 	出价，CPM,单位：分。竞价请求时必填
     */
    private Double price;

    /**
     * 	竞胜上报 url
     */
    private String nurl;

    /**
     * 	竞败上报 url
     */
    private String lurl;


    /**
     * 广告跳转链接
     */
    private String link;


    /**
     * 当下载类型为广点通时的落地页地址
     */
    private String landing_page_url;

    /**
     * 广告宽度（单位像素）
     */
    private String width;

    /**
     * 	广告高度（单位像素）
     */
    private String height;


    /**
     * 	广告图片列表对象
     */
    private List<String> piclist;



    /**
     * 	视频对象
     */
    private XiGuaWuXianVideoRes video;


    /**
     * 应用行为上报
     */
    private XiGuaWuXianAppEventRes app_event;

    /**
     * 视频行为上报
     */
    private XiGuaWuXianVideoEventRes video_event;


    /**
     * APP名称
     */
    private String appname;


    /**
     * 广告位类型
     * feed：信息流
     * splash：开屏
     * rewarded：激励视频
     */
    private String adtype;


    /**
     * 1 打开网页
     * 2 下载
     * 3 gdt 下载
     * 4 deeplink
     * 5 deeplink 下载
     * 7 打开 deeplink, 如果失败则打开 link
     * 8 微信小程序
     */
    private Integer actype;

    /**
     * 包名
     */
    private String bundle;


    /**
     * deeplink吊起地址
     */
    private String deeplink;


    /**
     * 	摇一摇灵敏值
     */
    private Integer shake_ratio;


    /**
     * ⼩程序原始IDad_type为5时必传(⼩程序唤起上报链接同deeplink⼴告)
     */
    private String applet_id;

    /**
     * ⼩程序⻚⾯的可带参路径
     */
    private String applet_path;
}
