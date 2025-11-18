package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiAdmVideoRes {
    /**
     * 视频广告 URL
     */
    private String url;
    /**
     *视频宽度，单位pixel，必须与请求中
     * video.sizes中的尺寸相吻合
     */
    private Integer w;
    /**
     *视频高度，单位pixel，必须与请求中
     * video.sizes中的尺寸相吻合
     */
    private Integer h;
    /**
     *视频码率，单位kbps
     */
    private Integer bitrate;
    /**
     *视频格式。
     * -1 不限制
     * 0video/mp4
     * 1video/3gp
     * 2video/avi
     * video/flv
     */
    private Integer format;
    /**
     * 视频时长，单位：秒，须遵守minduration
     * 和maxduration的限制
     */
    private Integer duration;
    /**
     * 曝光监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> imptrackers;
    /**
     * 播放事件监测,参见附录X.4
     */
    private XianTuiEventTrackersRes eventTrackers;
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
     * 视频播放开始覆盖页
     */
    private String start_cover;
    /**
     * 视频播放完成覆盖页
     */
    private String complete_cover;
    /**
     * 下载监测事件列表，Android 端内下载类广告时有效
     */
    private XianTuiDownloadTrackerRes downloadtrackers;
    /**
     * 0, 表示广告物料中未携带广告来源，此时媒体需要展示ad_source_mark中标识广告来源，并显示广告字样；
     * 1，表示广告物料（如视频水印）中已经自
     * 带了广告来源及“广告”标识字样。
     */
    private Integer is_marked;
    /**
     * 0,表示广告来源为纯文本
     * 1,表示广告来源为图片icon URL
     */
    private Integer ad_source_mark_type;
    /**
     * 纯文本说明(如“xx广告平台”)或者广告icon URL，用于存放广告来源（若is_markded为1则以广告物料中的来源标记
     * 为准，不再采用此处ad_source_mark的值。 若is_markded为0则会提供该字段）
     */
    private String ad_source_mark;
    /**
     * 小图标
     */
    private String icon_src;
    /**
     * 图片，激励视频时使用
     */
    private String image_src;
    /**
     * 评分
     */
    private Integer score;
    /**
     * 视频播放完成后显示的 endCard HTML 页面
     */
    private String endcardhtml;
}
