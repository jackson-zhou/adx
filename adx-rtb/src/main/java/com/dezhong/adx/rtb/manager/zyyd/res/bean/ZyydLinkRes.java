package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydLinkRes {

    /** 广告目标地址*/
    private String url;
    /** 第三方的跟踪tURLs， 当用户发生广告点击时触发*/
    private List<String> clicktrackers;
    /** 用于deeplink广告，如果存在该字段，且不为空，则会认为广告需要做deeplink跳转; url字段是deep link， 当用户没有对应的App， 则使用*/
    private String fallback;
}
