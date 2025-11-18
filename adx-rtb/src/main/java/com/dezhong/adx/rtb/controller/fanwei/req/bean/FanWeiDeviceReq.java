package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/7 11:59.
 */
@Data
public class FanWeiDeviceReq {
    /**
     * 操作系统定义见2.1.1.4
     */
    private Integer os;
    /**
     * 新OAID标示
     */
    private String oaid;
    /**
     * 安卓设备IMEI
     */
    private String imei;
    /**
     * 优先原值传递
     */
    private String imei_md5;
    /**
     * 安卓设备ID
     */
    private String android_id;
    /**
     * 优先原值传递
     */
    private String android_id_md5;
    /**
     * IOS统一标识ID
     */
    private String open_udid;
    /**
     * IOS设备ID标识
     */
    private String idfa;
    /**
     * idfa的32位md5值，idfa原值大写后进行32位大写md5
     */
    private String idfa_md5;
    /**
     * 设备MAC地址 OTT设备必填
     */
    private String mac;
    /**
     * 优先使用原值
     */
    private String mac_md5;
    /**
     * 设备品牌
     */
    private String vendor;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 操作系统版本号
     */
    private String osv;
    /**
     * 网络定义见2.1.1.4
     */
    private Integer net;
    /**
     * 运营商定义见2.1.1.4
     */
    private Integer operator;
    /**
     * 屏幕宽
     */
    private Integer width;
    /**
     * 屏幕高
     */
    private Integer height;
    /**
     * 纬度信息
     */
    private Double lat;
    /**
     * 经度信息
     */
    private Double lng;
    /**
     * 经纬度坐标系定义, 见2.1.1.4节
     */
    private Integer geo_type;
    /**
     * 广协caid，需app对接广协sdk
     */
    private String caid;
    /**
     * 广协caid版本号
     */
    private String caid_version;
    /**
     * 系统启动标识，原值
     */
    private String boot_mark;
    /**
     * 系统启动标识，原值
     */
    private String update_mark;
    /**
     * oaid的32位md5值，oaid原值进行32位大写md5
     */
    private String oaid_md5;
    /** 拼多多 IOS设备系统启动时间 */
    private String boot_time;
    /** 拼多多 IOS设备系统更新时间 */
    private String update_time;
    /** 拼多多 IOS设备标识 */
    private String paid;
    /** 应用市场版本号 */
    private String vercode_ag;
    /** HMS Core 版本号 */
    private String vercode_hms;
}
