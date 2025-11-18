package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanSiteReq {
    /**
     * 站点域名
     */
    private String domain;
    /**
     * 站点名
     */
    private String name;
    /**
     * 广告展现的具体页面 url
     */
    private String page;
    /**
     * 进入该页面时前一页面的ur（l referrer）
     */
    private String ref;
    /**
     * 逗号分隔的站点或页面关键字标签列表
     */
    private String keywords;
    /**
     * 当前页面的分类信息标签列表，参加open-
     * RTBv2.3 list 5.1
     */
    private List<String> pagecat;
    /**
     * 通过搜索引擎进入页面时的搜索词
     */
    private String search;
}
