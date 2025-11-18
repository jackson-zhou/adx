package com.dezhong.adx.rtb.controller.fangge.req.bean;

import lombok.Data;

/**
 * @author by szl on 2024/3/13 17:49.
 */
@Data
public class FangGeDeviceReq {
    /**
     * client 端IP
     */
    private String ip;
    /**
     * 客户端User Agent
     */
private String ua;
    /**
     * 设备类型,0 未知; 1 ⼿机; 2 平板; 3 移动; 4 互联⽹电视
     */
    private Integer devicetype;
    /**
     * 屏幕⾼
     */
    private Integer h;
    /**
     * 屏幕宽
     */
    private Integer w;
    /**
     * 设备⽅向 1 竖屏 2 横屏
     */
    private Integer orientation;
    /**
     * 经纬度坐标系定义
     */
    private FangGeGeoReq geo;
    /**
     * ⽣产⼚商
     */
    private String make;
    /**
     * 设备品牌
     */
    private String vendor;
    /**
     * 设备型号
     */
    private String model;
    /**
     * ⽹运营商定义，0 未知; 1 移动; 2 联通; 3 电信; 4 铁通
     */
    private Integer carrier;
    /**
     * ⽹络类型，0 未知; 1 以太⽹; 2 wifi; 3 未知蜂窝⽹络; 4 2G; 5 3G;
     * 6 4G; 7 5G
     */
    private Integer connection_type;
    /**
     * 系统,0 未知; 1 ios; 2 android
     */
    private Integer os;
    /**
     * 系统版本
     */
    private String osv;
    /**
     * 设备MAC地址原值
     */
    private String mac;
    /**
     * 设备MAC地址md5值
     */
    private String mac_md5;
    /**
     * 设备imei原值
     */
    private String imei;
    /**
     * 设备imeimd5值
     */
    private String imei_md5;
    /**
     * 设备oaid原值
     */
    private String oaid;
    /**
     * 设备oaidmd5值
     */
    private String oaid_md5;
    /**
     * 设备idfa原值
     */
    private String idfa;
    /**
     * 设备idfamd5值
     */
    private String idfa_md5;
    /**
     * 设备android_id原值
     */
    private String android_id;
    /**
     * 设备android_idmd5值
     */
    private String android_id_md5;
    /**
     * 拼多多IOS设备标识
     */
    private String paid;
    /**
     * ⼴协caid原值
     */
    private String caid;
    /**
     * ⼴协caidmd5值
     */
    private String caid_md5;
    /**
     * ⼴协caid版本号
     */
    private String caid_version;
    /**
     * 系统启动标识
     */
    private String boot_mark;
    /**
     * 拼多多 IOS设备标识
     */
    private String update_mark;
    /**
     * IOS设备系统启动时间
     */
    private String boot_time;
    /**
     * IOS设备系统更新时间
     */
    private String update_time;
    /**
     * 应⽤市场版本号,华为设备必须
     */
    private String vercode_ag;
    /**
     * HMS Core 版本号,华为设备必须
     */
    private String vercode_hms;
    /**
     * 应⽤市场中设置的国家地区
     */
    private String country_code;
}
