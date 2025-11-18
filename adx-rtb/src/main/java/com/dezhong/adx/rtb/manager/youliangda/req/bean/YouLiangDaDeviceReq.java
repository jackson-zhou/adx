package com.dezhong.adx.rtb.manager.youliangda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaDeviceReq {
    /**
     * ⽤户设备的唯⼀标识Id Android设备请传imei IOS 设备，请传idfa
     */
    private String deviceId;
    /**
     * ⽤户设备的唯⼀标识deviceId的md5值
     */
    private String deviceIdMd5;
    /**
     * ⽤户设备的操作系统类型。取值范围:
     * 0：Android 1：Ios 2：Windows Phone 3：Others
     */
    private Integer osType;
    /**
     * ⽤户设备的操作系统版本号
     */
    private String osVersion;
    /**
     * Android系统API等级：如28
     */
    private Integer osLevel;
    /**
     * 设备品牌
     */
    private String brand;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 安卓设备匿名标识Android Q 以上必填
     * Android Q 以下不填
     * iOS 不⽤填写
     */
    private String oaid;
    /**
     * SIM卡串号，未获取到默认传460000000000000
     */
    private String imsi;
    /**
     * ⽤户设备类型。取值：
     * 0=未知；1=平板；2=⼿机；
     */
    private Integer deviceType;
    /**
     * 安卓设备Android ID 明⽂值安卓设备必填，iOS 不⽤填写
     */
    private String androidId;
    /**
     * AndroidId的MD5值
     * 安卓设备必填，iOS 不⽤填写
     */
    private String androidIdMd5;
    /**
     * SIM卡卡号
     */
    private String iccid;
    /**
     * ⽤户设备mac地址，安卓设备必填
     */
    private String mac;
    /**
     * ⽤户设备mac地址的MD5值安卓设备必填
     */
    private String macMd5;
    /**
     * IOS设备唯⼀标识，IDFV IOS 设备推荐填写
     */
    private String idfv;
    /**
     * OpenUDID，iOS 推荐填写
     */
    private String openUDID;
    /**
     * 移动设备序列号，Build.SERIAL
     */
    private String serialNO;
    /**
     * 是否⽀持Deep Link,不传默认0。0-不⽀持 1-⽀持
     */
    private Integer isDeepLink;
    /**
     * ⽤户设备屏幕的宽度，单位：像素
     */
    private Integer screenWidth;
    /**
     * ⽤户设备屏幕的⾼度，单位：像素
     */
    private Integer screenHeight;
    /**
     * ⽤户设备屏幕像素密度
     */
    private Double dpi;
    /**
     * ⽤户设备屏幕朝向。取值：
     * 1=竖屏；2=横屏
     */
    private Integer orientation;
    /**
     * ⽆线⽹ssid名称，如获取不到可传空
     */
    private String ssid;
    /**
     * WIFI路由器MAC地址，如获取不到可传空
     */
    private String wifiMac;
    /**
     * ⼿机ROM版本，如获取不到可传空
     */
    private String romVersion;
    /**
     * 系统编译时间:时间戳，如获取不到可传空
     */
    private String sysCompilationTime;
    /**
     * ios的caid 如获取不到可传空
     */
    private String caid;
    /**
     * 华为⼿机需要 HMS Core版本号获取不到可传空
     */
    private String hmsVersion;
    /**
     * 应⽤市场版本号如获取不到可传空
     */
    private String appStoreVersion;
    /**
     * 设备启动时间（秒）   获取不到可传空
     */
    private Integer dst;
    /**
     * 设备名称的 MD5 值
     * MD5（*的⼿机）获取不到可传空
     */
    private String dnm;
    /**
     * 物理内存（byte）获取不到可传0
     */
    private Integer dms;
    /**
     * 硬盘⼤⼩（byte）获取不到可传0
     */
    private Integer dhd;
    /**
     * 系统更新时间（秒）获取不到可传0
     */
    private Integer sut;
    /**
     * 时区 获取不到可传空
     */
    private String tz;
    /**
     * 系统启动标识
     */
    private String bootMark;
    /**
     * 系统更新标识
     */
    private String updateMark;
}
