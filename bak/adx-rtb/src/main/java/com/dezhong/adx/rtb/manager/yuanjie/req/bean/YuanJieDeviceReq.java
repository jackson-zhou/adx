package com.dezhong.adx.rtb.manager.yuanjie.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/2 15:46.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieDeviceReq {
    /**
     * 系统类型 1:android， 2:ios，3:Windows Phone， 255:其他
     */
    private Integer os_type;
    /**
     * 系统版本号
     */
    private String os_version;
    /**
     * 安卓 API Level
     */
    private String os_sdk;
    /**
     * 屏幕宽度
     */
    private String screen_width;
    /**
     * 屏幕⾼度
     */
    private String screen_height;
    /**
     * 设备屏幕密度
     */
    private Float density;
    /**
     * 设备像素密度
     */
    private Float ppi;
    /**
     * 设备⼚商名称
     */
    private String vendor;
    /**
     * 设备型号
     */
    private String model;
    /**
     * ⼿机⼚商
     */
    private String product;
    /**
     * ⼿机系统浏览器 User-Agent
     */
    private String ua;
    /**
     * android 系统的androidid
     */
    private String androidid;
    /**
     * 安卓⼿机 oaid(此项不为空)
     */
    private String oaid;
    /**
     * mac 地址
     */
    private String mac;
    /**
     * imei 地址
     */
    private String imei;
    /**
     * ios idfa
     */
    private String idfa;
    /**
     * ios idfv
     */
    private String idfv;
    /**
     * ios openudid
     */
    private String openudid;
    /**
     * ios设备名称
     */
    private String phone_name;
    /**
     * 设备最近⼀次开机时间， IOS操作系统必传;秒级 时间戳
     */
    private Long boot_time;
    /**
     * 系统最近⼀次更新时间， IOS操作系统必传;秒级 时间戳
     */
    private Long os_update_time;
    /**
     * 电池充电状态，IOS操作   系统必传
     * Unkown:未知; Unplugged: 不充电; Charging:充电; Full:满电
     */
    private String battery_status;
    /**
     * ios电池电量百分⽐，IOS操作系统必传
     */
    private String battery_power;
    /**
     * ⼿机容量⼤⼩，单位:GB，IOS操作系统必传
     */
    private String disk_size;
    /**
     * ⼿机内存⼤⼩，单位GB，IOS操作系统必传
     */
    private String memory_size;
    /**
     * ⼿机 CPU 个数，IOS操作系统必传
     */
    private String cpu_mumber;
    /**
     * ⼿机 CPU 频率，单位:GHz IOS操作系统必传
     */
    private Float cpu_frequency;
}
