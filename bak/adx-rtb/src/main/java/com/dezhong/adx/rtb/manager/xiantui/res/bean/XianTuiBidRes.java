package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiBidRes {
    /**
     * ssp 设置的 bidid,用于 logging/tracking
     */
    private String id;
    /**
     * 该次响应所关联的 imp id
     */
    private String impid;
    /**
     * 出价类型
     * 0–cpm
     * 1–cpc
     * 3–cpd
     */
    private Integer bidtype;
    /**
     * 出价,单位:分
     */
    private Integer price;
    /**
     * creative id, 用于 logging/tracking
     */
    private String crid;
    /**
     * Banner、插屏、开屏等图片创意广告时，
     * 必须填写该值。
     */
    private XianTuiAdmRes adm;
    /**
     * 返回 video 广告时,必须填写该值。
     */
    private XianTuiAdmVideoRes admvideo;
    /**
     * 原生广告内容返回原生广告时，
     * 必须设置该值
     */
    private XianTuiAdmNativeRes admnative;
    /**
     * 数组,广告主主域名或顶级域名
     */
    private List<String> adomain;
    /**
     * App 包名
     */
    private String bundle;
    /**
     * CampaignID
     */
    private String cid;
    /**
     * 广告内容分类数组，见 X.2 ContentCategories
     */
    private List<String> cat;
    /**
     * 创意属性分类数组，见 X.3 CreativeAttributes
     */
    private List<Integer> attr;
    /**
     * 跳转类型：
     * 1：app 内浏览器打开
     * 2：外跳，系统默认浏览器打开
     * 3：app 内下载，会询问是否下载
     * 4：app 内直接下载，不作提示5：deeplink
     * 6: 二次访问下载
     */
    private Integer action;
    /**
     * 如果出价从属于某个私有市场直接交易规则，
     * 则指向竞价请求中该交易规则的 deal.id
     */
    private String dealid;
    /**
     * 广告位类型参考 X.5 Slot Type
     */
    private Integer slottype;
    /**
     * 事件监测对象.参考3.3.6. V1.4.7版本只存在视频相关监测.
     */
    private XianTuiEventTrackersRes event_trackers;
}
