package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiLinkRes {
    /**
     * 点击 landingpage
     */
    private String url;
    /**
     * 深度链接
     */
    private String deeplink;
    /**
     * 下载链接
     */
    private String downloadurl;
    /**
     * 深度链接吊起成功监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> deeplinktrackers;
    /**
     * 深度链接吊起失败监测url列表
     */
    private List<XianTuiTrackingUrlRuleRes> deeplinkfail;
    /**
     * 点击监测 url
     */
    private List<XianTuiTrackingUrlRuleRes> clicktrackers;
    /**
     * 下载监测事件列表，Android 端内下载类广告时有效
     */
    private XianTuiDownloadTrackerRes downloadtrackers;
    /**
     * 跳转类型： 优先级高
     * 1：app 内浏览器打开
     * 2：外跳，系统默认浏览器打开
     * 3：app 内下载，会询问是否下载
     * 4：app 内直接下载，不作提示5: deeplink
     * 6: 二次访问下载
     */
    private Integer action;
}
