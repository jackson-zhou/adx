package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydNativeRes {
    /** asset 列表， 根据request里的asset id， 填充相应的物料。 */
    private List<ZyydAssetsRes> assets;
    /** Native广告点击目标地址 */
    private ZyydLinkRes link;
    /** impression 跟踪列表, 当广告发生展示时触发，通常返回204或者 1*1 的跟踪图片。 */
    private List<String> imptrackers;
    /** 微信小程序原始id */
    private String wx_mini_user;
    /** 微信小程序路径 */
    private String wx_mini_path;
    /** 下载行为上报地址集合,当通过广告开始下载时，需要向该集合中所有的 url 发送请求。 */
    private List<String> download_track_urls;
    /** 下载完成上报地址集合,当通过广告下载完成时，需要向该集合中所有的 url 发送请求 */
    private List<String> downloaded_track_urls;
    /** 安装完成上报地址集合,当通过广告下载后并安装完成时，需要向该集合中所有的 url 发送请求 */
    private List<String> installed_track_urls;
    /** 安装完成后打开 app 上报 */
    private List<String> open_track_urls;
    /** deeplink相关上报 */
    private List<ZyydDeeplinkRes> deeplinktrackers;
}
