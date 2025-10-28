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
public class XianTuiSiteReq {
    /**
     * 站点 id
     */
    private String id;
    /**
     * 站点名称
     */
    private String name;
    /**
     * 站点域名
     */
    private String domain;
    /**
     * 站点类型，见 X.2ContentCategories
     */
    private List<String> cat;
    /**
     * 页面类型，见 X.2ContentCategories
     */
    private List<String> pagecat;
    /**
     * 站点 url
     */
    private String page;
    /**
     * referrerurl
     */
    private String ref;
    /**
     * 访客来源搜索内容
     */
    private String search;
    /**
     * 发布商信息
     */
    private XianTuiPublisherReq publisher;
    /**
     * 页面内容信息
     */
    private XianTuiContentReq content;
    /**
     * 逗号分隔的页面关键词
     */
    private String keywords;
    /**
     * 是否适配移动设备false：不支持true：支持
     */
    private Boolean mobile;
}
