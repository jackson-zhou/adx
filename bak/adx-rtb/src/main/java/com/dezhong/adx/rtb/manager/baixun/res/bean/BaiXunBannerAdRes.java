package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

@Data
public class BaiXunBannerAdRes {
    /**
     * 图片地址 *imageurl,html 只存在其一，且必须符合请求中 mimes 的要求
     */
    private String imageurl;
    /**
     * 图片地址 *imageurl,html 只存在其一，且必须符合请求中 mimes 的要求
     */
    private Integer w;
    /**
     * 图片地址 *imageurl,html 只存在其一，且必须符合请求中 mimes 的要求
     */
    private Integer h;
    /**
     * 如果广告位支持 html 自渲染，则可以返回 html 代码,utf-8 *imageurl,html，且必须符合请求中mimes 的要求
     */
    private String html;
}
