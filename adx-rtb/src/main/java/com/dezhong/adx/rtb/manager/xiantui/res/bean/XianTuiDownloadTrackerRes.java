package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiDownloadTrackerRes {
    /**
     * 开始下载监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> startdownload;
    /**
     * 下载完成监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> finishdownload;
    /**
     * 开始安装监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> startinstall;
    /**
     * 安装完成监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> finishinstall;
    /**
     * 深链监测 url 列表
     */
    private List<XianTuiTrackingUrlRuleRes> deeplinktrackers;
}
