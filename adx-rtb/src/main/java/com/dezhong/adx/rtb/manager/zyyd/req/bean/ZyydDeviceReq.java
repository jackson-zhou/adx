package com.dezhong.adx.rtb.manager.zyyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZyydDeviceReq {
    /** 操作系统类型 1：android；2：ios */
    private String os;
    /** 操作系统版本 */
    private String os_version;
    /** 设备的user-agent，若没有该字段则需要在http header中填充设备的ua */
    private String ua;
    /** 屏幕宽。取设备物理像素 */
    private Integer width;
    /** 屏幕高。取设备物理像素 */
    private Integer height;
    /** Android必填。手机设备的IMEI，格式要求[0-9afA-F]{14,15} */
    private String imei;
    /** imei 的 md5 值,32 位小写 */
    private String imeimd5;
    /** 设备相关标识 */
    private String boot_mark;
    /** 设备相关标识 */
    private String update_mark;
    /** 阿里设备标识 */
    private String aaid_ios;
    /** Android必填。安卓必填，因 andoridQ 版本无法获取 imei */
    private String oaid;
    /** iOS必填。iOS设备的IDFA，格式要求[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0- 9a-fA-F]{12} */
    private String idfa;
    /** iOS必填。iOS 设备唯一标志码，idfa关闭时使用 */
    private String openudid;
    /** 设备WiFi网卡MAC地址，格式要求[0-9a-fA-F]{2}:[0-9a-fA-F]{2}:[0-9a-fA-F]{2}:[0-9a-fA-F]{2}:[0-9a-fA-F]{2}:[0-9afA-F]{2}，例如：wifi mac 地址 20:a6:cd:7e:e3:60 */
    private String mac;
    /** 	mac 的 md5 值, 32 位小写 */
    private String macmd5;
    /** ⽆线⽹SSID名称，如获取不到可传空，例如：wifi ssid MGSSID */
    private String ssid;
    /** ⼿机ROM的版本，如获取不到可传空 */
    private String rom_version;
    /** 系统编译时间，如获取不到可传空，例如：系统编译时间秒数 154536200600 */
    private String sys_compiling_time;
    /** android 用户终端的 AndroidID，格式要求[0-9A-Za-z]{16} */
    private String aid;
    /** Android Advertising ID */
    private String aaid;
    /** 设备品牌 */
    private String vendor;
    /** 设备型号 */
    private String model;
    /** 华为应用市场的版本号(华为必填) */
    private String hms;
    /** 华为AG的版本号(华为必填) */
    private String ag;
    /** 手机硬件制造商(华为必填) */
    private String make;
    /** 屏幕像素密度 */
    private Integer ppi;
    /** 设备machine */
    private String hardware_machine;
    /** 设备启动时间 */
    private String startup_time;
    /** 系统版本更新时间 */
    private String mb_time;
    /** 国家 */
    private String country_code;
    /** 	运营商名称 */
    private String carrier_name;
    /**
     * 内存空间，字节
     */
    private Integer mem_total;
    /**
     * 磁盘总空间，字节
     */
    private Integer disk_total;
    /**
     * 时区
     */
    private String local_tz_name;
    /**
     * 设备model
     */
    private String hardware_model;
    /**
     * 系统版本
     */
    private String ios_os_version;
    /**
     * 语言
     */
    private String language;
    /**
     * 设备名称（小写MD5)
     */
    private String phone_name;
    /**
     * 广告授权情况
     */
    private String auth_status;
    /**
     * cpu数目
     */
    private String cpu_num;
    /**
     * app包名列表 （多个以逗号分割例如："com.xxx,com.xxx,com.xxx"）
     */
    private String app_list;
}




















