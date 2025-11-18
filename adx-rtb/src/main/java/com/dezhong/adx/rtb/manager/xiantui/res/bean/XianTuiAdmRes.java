package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiAdmRes {
    /**
     * banner 广告
     */
    private String asseturl;
    /**
     * 物料宽
     */
    private Integer w;
    /**
     * 物料高
     */
    private Integer h;
    /**
     * 曝光监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> imptrackers;
    /**
     * 落地页地址
     */
    private String landingpage;
    /**
     * 深度链接
     */
    private String deeplink;
    /**
     * 深度链接吊起成功监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> deeplinktrackers;
    /**
     * 深度链接吊起失败监测url列表
     */
    private List<XianTuiTrackingUrlRuleRes> deeplinkfail;
    /**
     * 点击监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> clicktrackers;
    /**
     * html snippet
     */
    private String htmlsnippet;
    /**
     * 下载地址
     */
    private String downloadurl;
    /**
     * 标题
     */
    private String title;
    /**
     * 描述
     */
    private String desc;
    /**
     * 下载监测事件列表，Android 端内下
     * 载类广告时有效
     */
    private XianTuiDownloadTrackerRes downloadtrackers;
    /**
     * 0， 表示广告物料中未携带广告来源，此时媒体需要展示ad_source_mark 中标识广告来源，并显示广告字样；
     * 1， 表示广告物料（如视频水印）中已经自带了广告来源及“广告”标识字
     * 样。
     */
    private Integer is_marked;
    /**
     * 0,表示广告来源为纯文本
     * 1,表示广告来源为图片icon URL
     */
    private Integer ad_source_mark_type;
    /**
     * 纯文本说明(如“xx广告平台”)或者广告icon URL，用于存放广告来源（若is_markded为1则以广告物料中的来源标记为准，不再采用此处ad_source_mark的
     * 值。若is_markded为0则会提供该字段）
     */
    private String ad_source_mark;
}
