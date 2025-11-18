package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiAppReq {
    /**
     * appid
     */
    private String id;
    /**
     * app 名称
     */
    private String name;
    /**
     * Android 是应用的 PackageName 对于 iOS 是 Bundle Identifier
     */
    private String bundle;
    /**
     * app 域名
     */
    private String domain;
    /**
     * app storeurl
     */
    private String storeurl;
    /**
     * app 类型，见 X.2ContentCategories
     */
    private List<String> cat;
    /**
     * app 当前 page 类型，见 X.2ContentCategories
     */
    private List<String> pagecat;
    /**
     * app 版本号
     */
    private String ver;
    /**
     * 是否是付费appfalse – free
     * true –paid
     */
    private Boolean paid;
    /**
     * 逗号分隔的 app 关键词
     */
    private String keywords;
    /**
     * 发布商信息
     */
    private XianTuiPublisherReq publisher;
    /**
     * 页面内容信息
     */
    private XianTuiContentReq content;
    /**
     * App是否有隐私策略
     */
    private Boolean privacypolicy;
    /**
     * HMS Core版本号,目前仅华为手机提供
     */
    private String hms_core_ver;
    /**
     * 应用市场版本号,下载类广告转化相关
     */
    private String app_market_ver;
}
