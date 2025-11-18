package com.dezhong.adx.rtb.controller.jiguang.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/6/6 14:53
 */
@Data
public class JiGuangDeviceBeanReq {
    /**
     * 手机品牌
     */
    private String brand;
    /**
     * 手机型号
     */
    private String model;
    /**
     * 操作系统：IOS、ANDROID
     */
    private String os;
    /**
     * 操作系统版本，例如:"Android 8.0"、“iOS 15.2”
     */
    private String os_version;
    /**
     * 手机imei，md5值
     */
    private String imei_md5;
    /**
     * 安卓id，md5值
     */
    private String android_id_md5;
    /**
     * mac地址，md5值
     */
    private String mac_md5;
    /**
     * 安卓手机oaid，md5值
     */
    private String oa_id_md5;
    /**
     * 苹果手机的idfa，md5值
     */
    private String idfa_md5;
    /**
     * ipv4地址
     */
    private String ip;
    /**
     * 网络类型
     * UNKNOWN: 无法探测当前网络状态
     * CELL_UNKNOWN: 蜂窝数据接入，未知网络类型
     * CELL_2G: 蜂窝数据2G网络
     * CELL_3G: 蜂窝数据3G网络
     * CELL_4G: 蜂窝数据4G网络
     * CELL_5G: 蜂窝数据5G网络
     * WIFI: Wi-Fi网络接入
     * ETHERNET: 以太网接入
     * NEW_TYPE: 未知新类型
     */
    private String connection_type;

}
