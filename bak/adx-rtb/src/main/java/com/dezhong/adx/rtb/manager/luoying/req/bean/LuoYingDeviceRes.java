package com.dezhong.adx.rtb.manager.luoying.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/11 15:42.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LuoYingDeviceRes {
    /**
     * Android设备imei
     */
    private String imei;
    /**
     * ios设备必填
     */
    private String idfa;
    /**
     * IOS终端设备的OpenUDID
     */
    private String oid;
    /**
     * Android id
     */
    private String a_id;
    /**
     * Android系统10以上必填
     */
    private String oaid;
    /**
     * 移动设备imsi
     */
    private String imsi;
    /**
     * 设备mac地址
     */
    private String mac;
    /**
     * 手机机型
     */
    private String model;
    /**
     * 移动设备品牌
     */
    private String brand;
    /**
     * 移动设备厂商
     */
    private String vendor;
    /**
     * 移动设备系统类型 android和ios
     */
    private String os;
    /**
     * 移动设备版本
     */
    private String os_v;
    /**
     * 屏幕宽度
     */
    private Integer sw;
    /**
     * 屏幕高度
     */
    private Integer sh;
    /**
     * 设备ua,需与上报的ua一致
     */
    private String ua;
    /**
     * Dpi 例如480
     */
    private Integer dpi;
    /**
     * 移动设备屏幕密度 例如2.0
     */
    private String scmd;
    /**
     * 手机所在位置的经度，例如： 105.121231
     */
    private String lon;
    /**
     * 手机所在位置的纬度,例如： 112.153914
     */
    private String lat;
    /**
     * 系统启动标识,例如：iOS：1623815045.970028；安卓：ec7f4f33-411a-47bc-8067-744a4e7e0723
     */
    private String boot_mark;
    /**
     * 系统更新标识，例如：iOS：1581141691.570419583；安卓：1004697.709999999
     */
    private String update_mark;
    /**
     * 厂商应用商店版本号（vovi、小米、华为、oppo等厂商应用商店版本号）例如：36825
     */
    private String appstore_ver;
    /**
     * 厂商应用商店版本名（vovi、小米、华为、oppo等厂商应用商店版本名versionName）例如：2.6.9.0.0
     */
    private String appstore_vername;
    /**
     * 华为HMS Core版本号
     */
    private String hmscore;
    /**
     * ios14及以上设备唯一标识码,⼴告协会⽣成的CAID
     */
    private String caid;
    /**
     * ⼴告协会⽣成的CAID版本
     */
    private String caid_version;
    /**
     * 系统启动时间（开机时间），秒级时间戳，⼩数点后保留6 位，例如："1595214620.383940"
     */
    private String start_time;
    /**
     * 系统更新时间，秒（保留9位⼩数，即纳秒），示 例："1595214620.383940897"。
     */
    private String update_time;
    /**
     * 磁盘总空间，单位：字节，
     * 如"250685575168"
     * (iOS请求必须填，安卓可忽略。)
     */
    private String disk_total;
    /**
     * 系统总内存空间，单位：字节，
     * 如"17179869184"
     * ( iOS请求必须填，安卓可忽略)
     */
    private String mem_total;
    /**
     * 设备名称的MD5值，取小写16进制的结果，长度为32 个字节 示例：
     * "e910dddb2748c36b47fcde5dd720eec1"
     * (iOS请求必须填，安卓可忽略)
     */
    private String device_name_md5;
    /**
     * 示例：
     * "iPhone10,3"
     *  (iOS请求必须填，安卓可忽略)
     */
    private String hardware_machine;
    /**
     * iOS设备model值 示例："D22AP"(iOS请求必须填，安卓可忽略)
     */
    private String hardware_model;
    /**
     * 国家 示例："CN"(iOS请求必须填，安卓可忽略)
     */
    private String country;
    /**
     * 语言 示例："zh-Hans-CN"(iOS请求必须填，安卓可忽略)
     */
    private String language;
    /**
     * 时区 示例："28800"(iOS请求必须填，安卓可忽略)
     */
    private String time_zone;
    /**
     * CPU数⽬示例:"4"(iOS请求必须填，安卓可忽略)
     */
    private String cpu_num;
    /**
     * 拼多多paid，paid=MD5(设备初始化时间) + "-" + MD5(系统更新时间) + "-" + MD5(系统启动时间)
     */
    private String paid;
}
