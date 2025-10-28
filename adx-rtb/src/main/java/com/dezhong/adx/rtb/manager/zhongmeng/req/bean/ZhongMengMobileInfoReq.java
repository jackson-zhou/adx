package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 15:22.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengMobileInfoReq {
    /**
     * 操作系统版本 e.g. 6.0.2
     */
    private String osVersion;
    /**
     * 软件应用版本 e.g. 3.2.9
     */
    private String appVersion;
    /**
     * 手机设备型号 e.g. xiaomi5
     */
    private String mobileModel;
    /**
     * 手机设备厂商 e.g. XiaoMi
     */
    private String vendor;
    /**
     * 应用商店版本号， 必填 不可为空
     * (oppo 、vivo 、华为 等)
     */
    private String appStoreVersion;
    /**
     * ROM版本号
     */
    private String sysVersion;
    /**
     * 网络连接类型：【1:wifi；2:2g；
     * 3:3g；4:4g；5:5g；100:未知】
     */
    private Integer connectionType;
    /**
     * 网络运营商类型：【0:未知；1:中国移
     * 动；2:电信；3:联通；99:其他】
     */
    private Integer operatorType;
    /**
     * 安卓设备唯一标识(获取不到传空字符
     * 串)
     */
    private String imsi;
    /**
     * 安卓移动设备号IMEI，必填字段，（能取到的情况下，需明文，Android设备
     * 请同时传imei和oaid）
     */
    private String imei;
    /**
     * imei替补值(imei加密值)
     */
    private String imei_md5;
    /**
     * 匿名设备标识符，需要传oaid（原值， 不需要md5）；能取到的情况下，
     * Android设备请同时传oaid和imei
     */
    private String oaid;
    /**
     * 安卓设备唯一标识(获取不到传空字符
     * 串)
     */
    private String androidId;
    /**
     * androidId替补值（androidid加密值）
     */
    private String androidId_md5;
    /**
     * 苹果设备唯一标识
     */
    private String idfa;
    /**
     * idfa替补值（idfa加密值）
     */
    private String idfa_md5;
    /**
     * 苹果唯一标识(获取不到传空字符串)
     */
    private String idfv;
    /**
     * 苹果唯一标识(获取不到传空字符串)
     */
    private String openUdid;
    /**
     * 手机唯一标识
     */
    private String mac;
    /**
     * 设备类型: 【1:手机；2:平板；3:智能电
     * 视；4:户外屏】
     */
    private Integer deviceType;
    /**
     * 系统类型：【0:Android；1:IOS】
     */
    private Integer osType;
    /**
     * HMS Core 版本号， 必填， 明文项
     */
    private String verCodeOfHms;
    /**
     * 手机物理屏幕长度
     */
    private Integer screenWidth;
    /**
     * 手机物理屏幕宽度
     */
    private Integer screenHeight;
    /**
     * 移动国家码(建议设置)
     */
    private String mcc;
    /**
     * 移动网络码(建议设置)
     */
    private String mnc;
    /**
     * 屏幕密度(混合预算设置) e.g.2.0
     */
    private Float deny;
    /**
     * 系统启动标识，
     */
    private String bookMark;
    /**
     * 系统启动更新标识
     */
    private String updateMark;
    /**
     * 是否支持https广告,默认为false(不支
     * 持)
     */
    private Boolean supportHttps;
    /**
     * 系统编译时间，精确到毫秒
     * （穿山甲预算必需 ）
     */
    private Integer compilingTime;
    /**
     * 应用列表，已安装包名数组
     */
    private String applist;
    /**
     * 设备初始化时间
     */
    private String birthTime;
    /**
     * 设备系统更新时间
     */
    private String updateTime;
    /**
     * 设备系统启动时间
     */
    private String bootTime;
    /**
     * 物理内存，单位：字节
     * 示例："4047224832"
     */
    private Long memtotal;
    /**
     * 硬盘大小，单位：字节
     * 示例："127938088960"
     */
    private Long disktotal;
    /**
     * 设备名称的md5值，取小写16进制的结果，长度为32个字节
     * 示例：
     * "e910dddb2748c36b47fcde5dd720eec1"
     */
    private String deviceNameMd5;
    /**
     * 时区，示例："28800"
     */
    private String timeZone;
    /**
     * 设备主板名称，示例："D22AP"
     */
    private String hardwareModel;
    /**
     * 设备额外信息字段
     */
    private ZhongMengExtDataReq extData;
}
