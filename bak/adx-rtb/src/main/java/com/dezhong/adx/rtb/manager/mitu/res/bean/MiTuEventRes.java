package com.dezhong.adx.rtb.manager.mitu.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class MiTuEventRes {
    /**
     * 展示跟踪链接数组，对接广告位客户端需要获取show里的所有链接进行逐条上报。上报时,http header头中需要增加User-Agent属性，下同！
     */
    private List<String> show;
    /**
     * 点击跟踪链接数组，对接广告位客户端需要获取click 里的所有链接进行逐条上报。
     */
    private List<String> click;
    /**
     * 开始下载上报数组
     */
    private List<String> start_down;
    /**
     * 下载完成上报数组
     */
    private List<String> down_done;
    /**
     * 开始安装上报数组
     */
    private List<String> start_install;
    /**
     * 安装完成上报数组
     */
    private List<String> install_done;
    /**
     * deeplink 打开成功后上报数组
     */
    private List<String> open_app_success;
    /**
     * deeplink 打开失败后上报数组
     */
    private List<String> open_app_false;
    /**
     * deeplink被点击(尝试唤起)，如果为空，无需上报
     */
    private List<String> open_app_click;
    /**
     * 安装后激活打开App后上报数组
     */
    private List<String> active_app;
    /**
     * ⼴告关闭追踪url数组
     */
    private List<String> ad_close_tracks;
}
