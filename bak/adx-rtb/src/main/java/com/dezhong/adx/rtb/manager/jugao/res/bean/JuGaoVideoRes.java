package com.dezhong.adx.rtb.manager.jugao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/03/18.
 */
@Data
public class JuGaoVideoRes {
    /** 视频播放完后展示的图片(encard) */
    private String logo;
    /** 视频素材地址， 可能是vast代码、html代码、url链接 */
    private String url;
    /** 视频点击跳转地址，如果是html 代码，需要使用webview对其渲染 */
    private String c_url;
    /** 视频物料类型1：VAST;2：HTML3：原生视频(json形式) */
    private Integer mimetype;
    /** 视频宽 */
    private Integer width;
    /** 视频高 */
    private Integer height;
    /** 视频时长(s) */
    private Integer duration;
    /** 视频带下(kb) */
    private Long length;
    /** 视频强制观看时长(s) */
    private Integer keepdur;
    /** 视频物料展示上报 */
    private List<String> impurls;
    /** 视频播放上报， 可能需要在播放一定时间后上报 */
    private List<JuGaoTrackRes> playtracksinfo;
    /** 视频点击上报， 不为空则视频被点击时遍历逐一上报 */
    private List<String> clkurls;
    /** 视频描述 */
    private String desc;
    /** 视频标题 */
    private String title;
    /** 推广应用名称*/
    private String app_name;
    /** 推广应用的包名*/
    private String app_package;
    /** 推广应用的图标*/
    private String icon;
}
