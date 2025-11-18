package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeSiteReqBean {
    /* Y    网站编号，站点在智友平台上的唯一识别码，由智友广告交易平台提供*/
    private String id       ;
    /* Y    流量站点名称*/
    private String name     ;
    /* Y    `流量站点在线访问的主域名信息 `*/
    private String domain   ;
    /* Y    `当前页面在线访问的网络地址 `*/
    private String page     ;
    /* Y    当前页面在线访问的前置页面在线网络访问地址*/
    private String ref      ;
    /*  Y    移动设备，1:是 0:否*/
    private Integer mobile   ;
    /* N    关键字列，流量站点分类描述信息，逗号分隔。例如: "军事,汽车,萌宠" 等*/
    private String keywords ;
}
