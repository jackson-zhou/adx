package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunDeviceReq {
    /**
     * User-Agent
     */
    private String ua;
    /**
     * Ip 地址
     */
    private String ipv4;
    /**
     * 设备类型 0-未知 1-phone 2-tablet 3-pc
     */
    private Integer type;
    /**
     * 设备制造商
     */
    private String make;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 设备型号类型,例如设备型号iPhone7,1 对应的设备类型 iPhone 6 Plus
     */
    private String model_type;
    /**
     * 操作系统：ios,android,windows,osx
     */
    private String os;
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 屏幕宽，单位像素
     */
    private Integer w;
    /**
     * 屏幕高，单位像素
     */
    private Integer h;
    /**
     * 运营商，46000 – 中国移动 GSM   46001 – 中国联通 46002-中国移动 TD 46003 – 中国电信 46020 – 中国铁通
     */
    private String carrier;
    /**
     * 语言，如 zh-CN
     */
    private String language;
    /**
     * 网络类型， 0- 未知 1-ethernet 2-2G 3-3G 4-4G 5-5G 6-wifi
     */
    private Integer connection;
    /**
     * Imei
     */
    private String imei;
    /**
     * Imei-Md5
     */
    private String imeimd5;
    /**
     * Imei-Sha1
     */
    private String imeisha1;
    /**
     * Idfa
     */
    private String idfa;
    /**
     * Idfa-Md5
     */
    private String idfamd5;
    /**
     * Idfa-Sha1
     */
    private String idfasha1;
    /**
     * Idfa
     */
    private String idfv;
    /**
     * IDFV-Md5
     */
    private String idfvmd5;
    /**
     * IDFV-sha1
     */
    private String idfvsha1;
    /**
     * Mac 地址
     */
    private String mac;
    /**
     * Mac 地址Md5
     */
    private String macmd5;
    /**
     * Mac 地址Sha1
     */
    private String macsha1;
    /**
     * AndroidId
     */
    private String androidid;
    /**
     * AndroidId-Md5
     */
    private String androididmd5;
    /**
     * AndroidId-Sha1
     */
    private String androididsha1;
    /**
     * 地理位置信息
     */
    private BaiXunGeoReq geo;
    /**
     * 小米的真机识别标识，小米系统专用，参见附件
     */
    private String xiaomitoken;
    /**
     * 每英寸像素个数
     */
    private Integer dpi;
    /**
     * dpi/160
     */
    private Float density;
    /**
     * 移动安全联盟(MSA)-匿名设备标识符
     */
    private String oaid;
    /**
     * 中国广告协会互联网广告标示（CAID）
     */
    private String caid;
    /**
     * CAID 生成算法的版本
     */
    private String caidversion;
    /**
     * 系统启动标示
     */
    private String boot_mark;
    /**
     * 系统更新标示
     */
    private String update_mark;
    /**
     * 手机 ROM 版本
     */
    private String rom_version;
    /**
     * 系统编译时间，时间戳，单位毫秒
     */
    private Integer sys_compile_ts;
    /**
     * 系统编译时间，时间戳，单位毫秒
     */
    private String appstore_ver;
    /**
     * 华为 HMS Core 版本号
     */
    private String hmscore;
    /**
     *
     */
    private String ipv6;
}
