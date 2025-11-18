package com.dezhong.adx.rtb.manager.paijin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/13 16:50.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaiJinDeviceReq {
    /**
     * IOS 设备唯一标识码
     */
    private String idfa;
    /**
     * 安卓设备唯一标识码
     */
    private String imei;
    /**
     * 设备 Wifi 网卡 MAC 地址
     */
    private String mac;
    /**
     *安卓设备 ID
     */
    private String androidId;
    /**
     * 安卓 10 或以上系统要求必填
     */
    private String oaid;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 设备厂商
     */
    private String vendor;
    /**
     * 设备屏幕高度
     */
    private Integer screenHeight;
    /**
     * 设备屏幕宽度
     */
    private Integer screenWidth;
    /**
     * 操作系统类型
     * 1-Android
     * 2-IOS
     */
    private Integer osType;
    /**
     * 操作系统版本
     */
    private String osVersion;
    /**
     * 设备类型
     * 1-手机
     * 2-平板
     */
    private Integer deviceType;
    /**
     * User-agent
     */
    private String ua;
    /**
     * 屏幕大小(单位 ppi,每 英寸所有的像素)
     */
    private Integer ppi;
    /**
     * 横竖屏	0-未知
     * 1-竖屏
     * 2-横屏
     */
    private Integer screenOrientation;
    /**
     * 手机品牌
     */
    private String brand;
    /**
     * imsi 如不填写可能会 影响变现能力
     */
    private String imsi;
    /**
     *IMEI MD5	6.5 版本新增
     * 字段
     */
    private String imeiMd5;
    /**
     *MAC MD5	6.5 版本新增
     * 字段
     */
    private String macMd5;
    /**
     *androidid MD5	6.5 版本新增
     * 字段
     */
    private String androididMd5;
    /**
     *IMSI MD5	6.5 版本新增
     * 字段
     */
    private String imsiMd5;

    /**
     *IDFA MD5	6.5 版本新增
     * 字段
     */
    private String idfaMd5;
    /**
     * 安卓系统启动标识（填写获取更多预算）	6.5 版本新增
     * 字段
     */
    private String bootMark;
    /**
     *安卓系统更新标识（填写获取更多预算	6.5 版本新增
     * 字段
     */
    private String updateMark;
    /**
     *MD5(设备初始化时间) + "-" + MD5(系统更新时间) + "-" + MD5(系统启动时
     * 间)	6.5 版本新增字段
     */
    private String paid;
    /**
     *设备启动时间，单位：秒（保留整数）	6.9 版本新增
     * 字段
     */
    private String deviceStartSec;
    /**
     *设备名称的 MD5 值，取小写 16 进制的结果，长度为 32 个字节
     * 示例：
     * "e910dddb2748c36b47fcde5dd720eec1"	6.9 版本新增字段
     */
    private String deviceNameMd5;
    /**
     *设备 machine 值，取值对齐 device JSON 对象的 model 字段
     * 示例："iPhone10,3"	6.9 版本新增字段
     */
    private String hardwareMachine;
    /**
     *物理内存，单位：字节
     * 示例："4047224832"	6.9 版本新增
     * 字段
     */
    private String physicalMemoryByte;
    /**
     *硬盘大小，单位：字节
     * 示例："127938088960"	6.9 版本新增
     * 字段
     */
    private String harddiskSizeByte;
    /**
     *设备 model 值
     * 示例："D22AP"	6.9 版本新增
     * 字段
     */
    private String hardwareModel;
    /**
     *系统更新时间，单位：秒（保留 6 位小数）
     * 示例："1595214620.383940"	6.9 版本新增字段
     */
    private String systemUpdateSec;
    /**
     *国家
     * 示例："CN"	6.9 版本新增
     * 字段
     */
    private String country;
    /**
     *语言
     * 示例："zh-Hans-CN"	6.9 版本新增
     * 字段
     */
    private String language;
    /**
     *时区
     * 示例："28800"	6.9 版本新增
     * 字段
     */
    private String timeZone;
}
