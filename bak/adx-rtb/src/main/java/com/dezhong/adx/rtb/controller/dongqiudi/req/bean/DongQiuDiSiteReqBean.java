package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiSiteReqBean {

    /** 网站编号	该字段用于标识流量站点在 "懂球帝联盟" 上的唯一识别码 */
    private String id;
    /** 网络地址	当前终端目前接入网络所使用的网络 IP 地址信息 */
    private String ip;
    /** 请求代理	当前终端发起请求时所持有的请求头部中 User-Agent 信息 */
    private String ua;
    /** 前置页面	当前页面在线访问的前置页面在线网络访问地址 */
    private String ref;
    /** 网站名称	流量站点名称 */
    private String name;
    /** 网站域名	流量站点在线访问的主域名信息 */
    private String domain;
    /** 当前页面	当前页面在线访问的网络地址 */
    private String page;
    /** 移动设备	1:是 0：否 */
    private String mobile;
    /** 关键字列	流量站点分类描述信息，逗号分隔。例如: "军事,汽车,萌宠" 等 */
    private String keywords;

}
