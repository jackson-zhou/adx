package com.dezhong.adx.rtb.manager.zixuan.res.bean;

import lombok.Data;

import java.util.List;
@Data
public class ZiXuanAdRes {

    /** 广告类型  1：图片广告  2：图文广告  3：纯文字广告  4：HTML广告  5：激励视频广告  6：原生视频广告  7：开屏视频广告 */
    private Integer ad_type;
    /** 广告交互类型 1：落地页跳转 2：下载类广告 3：DEEPLINK 4：GDT */
    private Integer interaction_type;
    /** CPM 出价,单位：分 */
    private Integer price;
    /** 标题 */
    private String title;
    /** 描述 */
    private String description;
    /** icon 图标 */
    private String icon_url;
    /** 图片列表，三图信息流广告返回 3张图片，其余广告返回 1 张图片 */
    private List<String> images;
    /** 对应 images 的图片宽度 */
    private Integer width;
    /** 对应 images 的图片高度 */
    private Integer height;
    /** 下载类广告应用名称 */
    private String app_name;
    /** 下载类广告应用包名 */
    private String app_package;
    /** 下载类广告应用大小 */
    private Integer app_size;
    /** 视频广告 */
    private ZiXuanVideoRes video;
    /** 广告点击跳转落地页，可以支持重 定向 */
    private String click_url;
    /** deeplink_url 不为空的,点击时候需要优先处理，如果唤醒失败再调用 click_url */
    private String deeplink_url;
    /** 广告展示上报 */
    private List<String> impression_urls;
    /** 广告点击上报 */
    private List<String> click_urls;
    /** 下载类广告，下载开始时上报 */
    private List<String> download_begin_urls;
    /** 下载类广告，下载完成时上报 */
    private List<String> download_end_urls;
    /** 下载类广告，安装开始时上报 */
    private List<String> install_begin_urls;
    /** 下载类广告，安装完成时上报 */
    private List<String> install_end_urls;
    /** 下载类广告，下载且安装完成之后,打开应用时上报 */
    private List<String> active_urls;
    /** deeplink_url 不为空的，开始尝试唤醒时上报 */
    private List<String> deeplink_try_urls;
    /** deeplink_url 不为空的，唤醒成功时上报  */
    private List<String> deeplink_success_urls;
    /** deeplink_url 不为空的，唤醒失败时上报  */
    private List<String> deeplink_fail_urls;
}




















































