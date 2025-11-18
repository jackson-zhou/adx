package com.dezhong.adx.rtb.manager.senle.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/17
 */
@Data
@Builder
@Accessors(chain = true)
@AllArgsConstructor
public class SenLeVideoResBean {
    /*选填	视频播放完后展示的图片(endcard)的 url*/
    private String endcard;
    /*选填	视频播放完成展示HTML(页面)*/
    private String endhtml;
    /*选填	视频封面图片地址*/
    private String coverurl;
    /*选填	视频素材url 地址*/
    private String url;
    /*选填	视频点击跳转地址，如果是html 代码，需要使用 webview 对其渲染*/
    private String curl;
    /*选填	视频物料类型 1：VAST; 2：HTML 3：json 形式*/
    private Integer mtype;
    /*选填	视频宽*/
    private Integer width;
    /*选填	视频高*/
    private Integer height;
    /*选填	视频时长(s)*/
    private Integer dur;
    /*选填	视频带下(kb)*/
    private Integer length;
    /*选填	视频强制观看时长(s)*/
    private Integer keepdur;
    /*选填	视频物料展示上报*/
    private List<String> impurls;
    /*选填(TRACK 对象数组)	返回视频广告TRACK 对象数组，视频播放上报需要在播放一定时间后上报*/
    private List<SenLeTrackResBean> plays;
    /*选填	视频点击上报，不为空则视频被点击时遍历逐一上报*/
    private List<String>clkurls;
    /*选填	视频描述*/
    private String desc;
    /*选填	视频标题*/
    private String title;
    /*选填	推广应用名称*/
    private String vname;
    /*选填	推广应用的包名*/
    private String vpkg;
    /*选填	推广应用的图标*/
    private String icon;
}
