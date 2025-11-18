package com.dezhong.adx.rtb.manager.ruidifuer.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErAdTrackingResBean {
    /*	曝光广告上报地址列表*/
    private List<String>  ad_exposure_url;
    /*	点击广告上报地址列表*/
    private List<String> ad_click_url;
    /*	关闭广告上报地址列表*/
    private List<String> ad_close_url;
    /*	跳过广告上报地址列表*/
    private List<String> ad_skip_url;
    /*	开始下载上报地址列表，*/
    private List<String> app_ad_download_begin_url;
    /*	下载完成上报地址列表*/
    private List<String> app_ad_download_finish_url;
    /*	开始安装上报地址列表*/
    private List<String> app_ad_install_begin_url;
    /*	安装完成上报地址列表*/
    private List<String> app_ad_install_finish_url;
    /*	安装后打开上报地址列表*/
    private List<String> app_ad_install_open_url;
    /*	唤醒成功上报地址列表*/
    private List<String> dp_success_url;
    /*	唤醒失败上报列表*/
    private List<String> dp_fail_url;
    /*	尝试唤醒上报列表*/
    private List<String> dp_try_url;
    /*	该设备上已经有app 直接打开上报*/
    private List<String> action_url;
    /*	视频类上报信息*/
    private RuiDiFuErVideoTrackerResBean video_tracker;

}
