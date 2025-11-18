package com.dezhong.adx.rtb.manager.xzwx.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/16 16:20.
 */
@Data
public class XzwxAdsRes {
    /**
     * 广告位 ID
     */
    private String ad_id;
    /**
     * 曝光 ID
     */
    private String bid_id;
    /**
     * 出价 单位分
     */
    private Integer price;
    /**
     * "广告"图标
     */
    private String mob_adtext;
    /**
     * 图标
     */
    private String mob_adlogo;
    /**
     * 广告推广标题
     */
    private String title;
    /**
     * 广告品牌名称, 下 载 类 则 为app 名称，非下载类则为品牌名
     * 称
     */
    private String brand_name;
    /**
     * 广告描述
     */
    private String description;
    /**
     * 广告图片地址
     */
    private List<String> image_src;
    /**
     * 广告图标地址
     */
    private String icon_src;
    /**
     * 交互类型 0. 其
     *
     * 他 1. 打开网页
     * 2.  点 击 下 载 3.APP 唤醒 4.通知栏推送
     */
    private Integer interaction_type;
    /**
     * 是否下载中间页
     */
    private Boolean is_download_middle_page;
    /**
     * 是否特殊下载类, 如果是特殊下载类，需要请求 click_url，获取最终的下载地
     * 址
     */
    private Boolean special_download;
    /**
     * 点击行为地址
     */
    private String click_url;
    /**
     * app 名称
     */
    private String app_name;
    /**
     * 包名
     */
    private String app_package;
    /**
     * 应用文件大小
     */
    private String app_size;
    /**
     * deeplink  唤 醒
     *
     * 广告打开页面
     */
    private String deeplink_url;
    /**
     * 落地页地址
     */
    private String ldp_url;
    /**
     * 视频信息
     */
    private XzwxVideoRes video;
    /**
     * 点击事件
     */
    private XzwxClickRes click;
    /**
     * 自定义 ua
     */
    private String replaced_ua;
}
