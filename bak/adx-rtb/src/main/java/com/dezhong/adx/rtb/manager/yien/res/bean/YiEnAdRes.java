package com.dezhong.adx.rtb.manager.yien.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/10/04 13:49
 */
@Data
public class YiEnAdRes {
    /**
     * 广告 ID
     */
    private String adId;
    /**
     * 广告图片地址，单个广告可能存在多个图片地址
     */
    private List<String> imageSrcs;
    /**
     * 广告点击链接,若 Interaction Type=3 时，该字段值可能为下载地址，与
     * downloadUrl 相同
     */
    private String clickAdUrl;
    /**
     * 广告的类型文字=1;静态图片
     * =2;
     * 图文=3；视频=4；激励视频
     * =5；gif=6
     */
    private Integer creativeType;
    /**
     * 广告的交互类型，使用浏览器打开（跳转）=1;应用内打开=2;直接下载应用=3，访问后下载=4
     */
    private Integer InteractionType;
    /**
     * 标题
     */
    private String title;
    /**
     * 广告描述
     */
    private String descriptions;
    /**
     * app 端 deeplink 链接，该参数有值优先处理该值，若
     * 无值则调用 clickAdUrl
     */
    private String deeplink;
    /**
     * 落地页的来源
     */
    private String source;
    /**
     * 针对应用下载类广告
     */
    private String appName;
    /**
     * 应用下载包名
     */
    private String packageName;
    /**
     * 下载链接
     */
    private String downloadUrl;
    /**
     * 广告图标地址
     */
    private String iconSrcs;
    /**
     * 注：上报时,http header 头中需要增加 User-Agent 属性
     */
    private Boolean reportAddHeaderUa;
    /**
     * 上报坐标是否是整数，
     * true：整数；false：小数
     */
    private Boolean reportCoordinatesInterger;
    /**
     * 视频素材
     */
    private YiEnVideoRes video;
    /**
     * Track 对象列表，用于上报广告执行情况，同一类型的
     * track 可能有多个，必须全部依次上报。
     */
    private List<YiEnTrackVoRes> tracks;
}
