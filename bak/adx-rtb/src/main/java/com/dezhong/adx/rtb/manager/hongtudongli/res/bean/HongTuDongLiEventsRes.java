package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2022/11/22 18:01.
 */
@Data
public class HongTuDongLiEventsRes {
    /**
     * 曝光监测地址；需要按照规则进行宏替换
     */
    private List<String> imp_urls;
    /**
     * 点击监测地址；需要按照规则进行宏替换
     */
    private List<String> click_urls;
    /**
     * 开始下载监测地址；需要按照规则进行宏替换
     */
    private List<String> start_dod_urls;
    /**
     * 下载完成监测地址；需要按照规则进行宏替换
     */
    private List<String> finish_dod_urls;
    /**
     * 开始安装监测地址；需要按照规则进行宏替换
     */
    private List<String> start_install_urls;
    /**
     * 安装完成监测地址；需要按照规则进行宏替换
     */
    private List<String> finish_install_urls;
    /**
     * 安装激活监测地址；需要按照规则进行宏替换
     */
    private List<String> active_urls;
    /**
     * deeplink广告，尝试调起上报监测链接
     */
    private List<String> deeplink_pre_urls;
    /**
     * deeplink成功监测地址；需要按照规则进行宏
     * 替换
     */
    private List<String> deeplink_urls;
    /**
     * deeplink失败监测地址；需要按照规则进行宏
     * 替换
     */
    private List<String> deeplink_furls;
}
