package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

/**
 * @author by szl on 2022/11/22 18:25.
 */
@Data
public class HongTuDongLiBidRes {
    /**
     * 我方生成的 id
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
     * 广告⽆此字段返回
     */
    private Double price;
    /**
     * Video；Html+js 文档内容，必须替换 HTML
     * 文档里面的 WINPRICE   宏。
     */
    private String admhtmljs;
    /**
     * native类广告返回使用
     */
    private HongTuDongLiAdmobjectRes admobject;
    /**
     * 告知我方赢得 bid ，并通过宏替换
     * WINPRICE 价格
     */
    private String nurl;
    /**
     * 点击广告时所要跳转到的指定目标链接地址， 该链接地址存在宏替换，务必先行替换在做跳
     * 转操作
     */
    private String target;
    /**
     * 点击广告时，如果本字段存在，则先行打开本 深度链接地址，如果打开失败，则执行跳转目
     * 标地址
     */
    private String deeplink;
    /**
     * 微信小程序的appid
     */
    private String wxappid;
    /**
     * 微信小程序的apppath
     */
    private String wxapppath;
    /**
     * action为2以上时候，表示为下载广告，此链接为直接下载链接，不支持直接下载可打开
     * target落地页
     */
    private String download;
    /**
     * 点击广告的交互行为；1：跳转（H5和deeplink 均为跳转） 2：下载 3：小程序 处理顺序为： wxappid/wxapppath有值 > deeplink有值 >
     * target有值 > download有值
     */
    private String action;
    /**
     * 下载类广告的应用信息
     */
    private HongTuDongLiAppRes app;
    /**
     * 监测信息
     */
    private HongTuDongLiEventsRes events;
}
