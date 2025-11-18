package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunSiteReq {
    /**
     * 网站名称
     */
    private String name;
    /**
     * 网站域名
     */
    private String domain;
    /**
     * 当前页面
     */
    private String page;
    /**
     * referer
     */
    private String ref;
}
