package com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author zby  2023/2/1 11:07
 */
@Data
public class XiGuaWuXianAppEventRes {
    /**
     * 展示上报
     * 打点上报url遇到多条请逐条上报，下面上报地址的同理
     */
    private List<String> show;

    /**
     * 	点击上报
     */
    private List<String> click;


    /**
     * 	关闭广告上报
     */
    private List<String> close;


    /**
     * 	开始下载
     */
    private List<String> start_down;

    /**
     * 	下载完成
     */
    private List<String> down_done;

    /**
     *  开始安装
     */
    private List<String> start_install;

    /**
     *  安装完成
     */
    private List<String> install_done;


    /**
     *  打开应用
     */
    private List<String> down_open;

    /**
     *  deeplink app尝试打开
     */
    private List<String> deeplink_try;

    /**
     *  deeplink app未安装
     */
    private List<String> deeplink_uninstall;



    /**
     * deeplink app已安装
     */
    private List<String> deeplink_install;


    /**
     *	deeplink app调起失败
     */
    private List<String> deeplink_open_fail;


    /**
     * deeplink app调起成功
     */
    private List<String> deeplink_open_ok;

    /**
     * app打开成功上报
     */
    private List<String> open_urls;
}
