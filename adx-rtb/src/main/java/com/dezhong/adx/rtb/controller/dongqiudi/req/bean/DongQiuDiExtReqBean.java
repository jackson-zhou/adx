package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiExtReqBean {

    /** 重定向	是否支持落地页或上报地址 302 重定向？0：不支持，1：支持，-1: 不限制 */
    private Integer rdt;
    /** 协议支持	是否支持 Https 协议落地页和事件上报？0：不支持，1：支持，-1：不限制 详细请观察帮助 */
    private Integer https;
    /** 深度链接	是否支持应用调起？0：不支持三方应用调起，1: 支持三方应用调起，-1：不限制 */
    private Integer deepLink;
    /** 一键下载	是否支持一键下载？0：不支持一键下载，1：支持一键下载，-1：不限制 */
    private Integer download;
    /** Html 渲染	是否支持 HTML 代码渲染展示？0: 不支持，1: 支持，-1: 不限制 */
    private Integer admt;
    /** 激励视频 HTML	是否支持激励视频尾帧页面 HTML 加载渲染? 0: 不支持，1: 支持，-1: 不限制 */
    private Integer vech;
    /** 激励视频 VAST	是否支持激励视频页面 VAST 协议？0: 不支持，1: 支持，-1: 不限制 */
    private Integer vecv;

}
