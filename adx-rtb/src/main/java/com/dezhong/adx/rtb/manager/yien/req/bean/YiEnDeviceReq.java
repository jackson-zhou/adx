package com.dezhong.adx.rtb.manager.yien.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/04 13:03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiEnDeviceReq {
    /**
     * 设备 id, android 为
     * androidId;ios 系统为 idfa
     */
    private String deviceId;
    /**
     * 设备 IMEI，若 IOS 设备拿不到则填空
     */
    private String imei;
    /**
     * 设备 IMEI 的 MD5 值，仅当安卓设备无法 供设备 IMEI，只能
     * 供 IMEI_MD5 值时需传，其余情况不需填写
     */
    private String imeiMd5;
    /**
     * oaid 的明文，支持获取 oaid 的
     * Android 设备必传
     */
    private String oaid;
    /**
     * IOS 软件生成替代 UDID 的标识
     */
    private String openUdid;
    /**
     * 无线网 SSID 名称
     */
    private String ssid;
    /**
     * WIFI 路由器 MAC 地址
     */
    private String wifiMac;
    /**
     * 手机名称
     */
    private String phoneName;
    /**
     * 打开手机到请求广告的时间长度
     */
    private String powerOnTime;
    /**
     * 设备 mac 地址
     */
    private String mac;
    /**
     * IMSI(SIM 卡串号)
     */
    private String imsi;
    /**
     * 设备类型型 Unknown=0;Phone/ 手机=1;Tablet/平板=2;TV/智能电视=3
     */
    private Integer deviceType;
    /**
     * Android;IOS
     */
    private String os;
    /**
     * 操作系统版本
     */
    private String osVersion;
    /**
     * 设备厂商，如 Apple,
     */
    private String vendor;
    /**
     * 设备型号，如 iPhone5s,
     */
    private String model;
    /**
     * 设备设置的语言:中文、英文、其他
     */
    private String language;
    /**
     * 设备的网络类型:Unknown=0;
     * Wifi=1;2G=2;3G=3;4G=4,5G=5
     */
    private Integer connType;
    /**
     * 运营商:UNKNOWN_OPERATOR
     *
     * =0;CHINA_MOBILE=1;CHINA_TE LECOM=2;CHINA_UNICOM=3;
     * OTHER_OPERATOR = 99 其他运
     * 营商
     */
    private Integer operatorType;
    /**
     * 设备屏宽
     */
    private Integer screenWidth;
    /**
     * 设备屏高
     */
    private Integer screenHeight;
    /**
     * 未知=0;竖屏=1;横屏=2
     */
    private Integer orientation;
    /**
     * 用户设备屏幕密度，参考取值 2.5
     */
    private Float dpi;
    /**
     * 手机 ROM 版本
     */
    private String romVersion;
    /**
     * 系统编译时间:时间戳（系统更新时间）
     */
    private String sysComplingTime;
    /**
     * 设备最近一次开机时间，IOS 操作系统必传;秒级时间戳
     */
    private Integer bootTimeSec;
    /**
     * 系统最近一次更新时间，IOS 操作系统必传;秒级时间戳
     */
    private Integer osUpdateTimeSec;
    /**
     * 手机容量大小，单位:GB 示例:16 .
     *
     * IOS 操作系统必传
     */
    private Integer diskSize;
    /**
     * 电池充电状态，IOS 操作系统必传
     *
     * 0 未知 1 不充电 2 充电 3 满电
     */
    private Integer batteryStatus;
    /**
     * 电池电量百分比，IOS 操作系统必
     *
     * 传例如:60
     */
    private Integer batteryPower;
    /**
     * 手机运行内存大小，单位 GB; IOS
     *
     * 操作系统必传例如:8
     */
    private Integer memorySize;
    /**
     * 手机 CPU 个数，IOS 操作系统必
     *
     * 传例如:4
     */
    private Integer cpuNumber;
    /**
     *
     手机 CPU 频率，单位:GHz IOS 操作系统必传例如:2.2
     */
    private Float cpuFrequency;
    /**
     * 设备型号码，IOS 操作系统必传例
     *
     * 如:D22AP
     */
    private String modelCode;
    /**
     * 当前设备时区，IOS 操作系统必传
     *
     * 例如:28800
     */
    private String timeZone;
    /**
     * 是否允许获取 IDFA，IOS 操作系统必传 0:未确定，开发者尚未请求用户许可; 1:受限制，用户可以退
     * 🎧 IDFA 在设备级别的所有应用程
     *
     * 序; 2: 被拒绝，用户选择退🎧 IDFA; 3.授权，可以继续获取
     *
     * IDFA
     */
    private String lmt;
    /**
     * 定位精准度，IOS 操作系统必传
     *
     * 0: 定位精准，可以获取到小数点
     *
     * 4 位及以上;1: 定位不准确
     */
    private Integer laccu;
    /**
     * ios14 替代 idfa
     */
    private String caid;
    /**
     * 系统启动标识，请参考附录
     * 例如:iOS: 1623815045.970028
     * Android: ec7f4f33-411a-47bc- 8067-744a4e7e0723
     */
    private String bootMark;
    /**
     * 系统更新标识，请参考附录
     * 例如:
     * iOS: 1581141691.570419583
     * Android: 1004697.709999999
     */
    private String updateMark;
    /**
     * 手机应用商店版本(推荐)
     */
    private String appStoreVersion;
    /**
     * 华为安卓设备的 HMS Core 的版
     * 本号
     */
    private String hmsVersion;
}
