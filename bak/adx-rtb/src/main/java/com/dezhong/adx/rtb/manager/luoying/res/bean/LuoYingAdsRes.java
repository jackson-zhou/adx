package com.dezhong.adx.rtb.manager.luoying.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/3/11 16:36.
 */
@Data
public class LuoYingAdsRes {
    /**
     * 1：图片
     * 2：图片+文字
     * 5：h5,surl为H5片段
     * 7: 视频, surl为封面
     */
    private Integer at;
    /**
     * 图片地址
     */
    private String surl;
    /**
     * 点击地址,需要处理宏替换
     */
    private String curl;
    /**
     * 图片宽度
     */
    private String w;
    /**
     * 图片高度
     */
    private String h;
    /**
     * Deeplink类型
     * 1、0，表示不是deeplink广告。
     * 2、当1时，参数curl为落地页地址；
     * 3、当deeplinktype=2时，curl为下载地址，如果未下载应用，需要通过下载地址下载应用，安装后再打开deeplink
     */
    private Integer dptype;
    /**
     * Deeplink地址
     */
    private String dpk;
    /**
     * 2：打开落地页或者调起deeplink 3：直接下载 4:广点通下载
     */
    private Integer act;
    /**
     * 信息流标题
     */
    private String title;
    /**
     * 信息流描述
     */
    private String text;
    /**
     * 下载包名
     */
    private String pack;
    /**
     * 下载app名称
     */
    private String appName;
    /**
     * 竞价价格,单位(元)
     */
    private Float price;
    /**
     * 竞价成功上报,需要替换宏
     */
    private String wurl;
    /**
     * 展示上报
     */
    private List<String> impt;
    /**
     * 点击上报,需要替换宏
     */
    private List<String> clickt;
    /**
     * Deeplink开始调起上报
     */
    private List<String> dsurlt;
    /**
     * Deeplink上报
     */
    private List<String> durlt;
    /**
     * 下载开始上报 
     */
    private List<String> sdown;
    /**
     * 下载完成上报
     */
    private List<String> edown;
    /**
     * 安装开始上报
     */
    private List<String> sist;
    /**
     * 安装完成上报
     */
    private List<String> eist;
    /**
     * app启动上报
     */
    private List<String> sapp;
    /**
     * 视频对象
     */
    private LuoYingVideoRes video;
}
