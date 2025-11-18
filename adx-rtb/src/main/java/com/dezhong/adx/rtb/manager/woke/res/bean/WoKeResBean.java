package com.dezhong.adx.rtb.manager.woke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class WoKeResBean {
    /*         会话 id*/
    private String session_id;
    /*         广告类型  1=视频  2=图文  3=音频*/
    private String ad_type;
    /*         广告互动类型  1=浏览类  2=下载类*/
    private String action_type;
    /*         下载方式  0=使用落地页（landing_url）地址直接下载 1=从落地页返回中获取下载地址和参数*/
    private String download_type;
    /*         下载包名称 ， 用于监控应用是否安装完成 ，action_type=2 时有效；若该字段为空，则媒体不要触发 inst_succ_urls 字段中的安装完成上报监控*/
    private String package_name;
    /*         广告标题；广告为一图或多图一文时，文字放于此处*/
    private String title;
    /*         广告副标题；广告为一图或多图二文时，第二段文字放  于此处*/
    private String sub_title;
    /*         下载类互动使用，作为下载按钮或下载链接上的文字*/
    private String click_text;
    /*         插屏图文广告使用*/
    private String right_icon_url;
    /*         广告宽度（包括视频类）*/
    private String w;
    /*         广告高度（包括视频类）*/
    private String h;
    /*  广告图片资源URL，包含一个或多个URL 地址*/
    private List<String> image_urls;
    /*         角标资源URL*/
    private String icon_url;
    /*         落地页 URL*/
    private String landing_url;
    /*         deeplink 的URL*/
    private String deeplink_url;
    /*  展示上报地址*/
    private List<String> show_urls;
    /*  点击上报地址*/
    private List<String> click_urls;
    /*  下载开始上报地址*/
    private List<String> dn_start_urls;
    /*  下载成功上报地址*/
    private List<String> dn_succ_urls;
    /*  安装开始上报地址*/
    private List<String> inst_start_urls;
    /*  安装成功上报地址*/
    private List<String> inst_succ_urls;
    /*  应用激活上报地址*/
    private List<String> inst_open_urls;
    /*    Deeplink 唤醒成功上报地址如果同时存在 landing_url和 deeplink_url，
    优先使用  deeplink_url 中的地址唤醒应用，唤醒成功则上报该字段中的所有链接；如唤醒失败，  则访问 landing_url 中的地址*/
    private List<String> dpl_succ_urls;
    /*         广告来源*/
    private String ad_source_mark;
    /*  音频广告内容*/
    private List<AudioResBean> audio;
    /*         [参数说明](#_bookmark1)*/
    private AppInfoResBean app_info;
    /*    数据扩展用*/
    private List<Object> ext_data;
    /* 视频对象属性集合，非视频类广告不包含此项*/
    private VideoResBean video;

}
