package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import lombok.Data;

/**
 * @author Szl Create on 2022/10/07 15:26
 */
@Data
public class YouXuanBidRes {
    /**
     * 优选智联生成的 id
     */
    private String id;
    /**
     * 广告主 id标识
     */
    private String adid;
    /**
     * 素材创意 id标识
     */
    private String crid;
    /**
     * 对应请求中的 imp 中的 id
     */
    private String impid;
    /**
     * 竞价价格，单位：分（人民币）非竞价
     *
     * 广告无此字段返回
     */
    private Double price;
    /**
     * Banner/Video；Html+js 文档内容，必须替换
     * HTML 文档里面的    WINPRICE    宏。
     */
    private String admhtmljs;
    /**
     * native类广告返回使用
     */
    private YouXuanAdmobjectRes admobject;
    /**
     * 告知优选智联赢得 bid ，并通过宏替换
     * WINPRICE    价格。非竞价广告无此字段返
     * 回
     */
    private String nurl;
    /**
     * 点击广告时所要跳转到的指定目标链接地址，
     * 该链接地址存在宏替换，务必先行替换在做跳 转操作
     */
    private String target;
    /**
     * iOS直呼广告的链接，iOS Universal Link
     */
    private String universal_link;
    /**
     * 击广告时，如果本字段存在，则先行打开本
     * 深度链接地址，如果打开失败，则执行跳转目 标地址
     */
    private String deeplink;
    /**
     * 商店直呼的下载链接，Android下载预算存在
     */
    private String market_url;
    /**
     * 快应用url，调用后跳转快应用
     */
    private String quick_app_link;
    /**
     * 微信小程序ID
     */
    private String wxappid;
    /**
     * 微信小程序路径
     */
    private String wxapppath;
    /**
     * action为2以上时候，表示为下载广告，次链接为直接下载链接，不支持直接下载可打开
     * target落地页
     */
    private String download;
    /**
     * 点击广告的交互行为；1：跳转 2：下载 3：特
     * 殊下载 4：特殊下载
     */
    private String action;
    /**
     * 下载类广告的应用信息
     */
    private YouXuanAppRes app;
    /**
     * 监测信息
     */
    private YouXuanEventsRes events;
}
