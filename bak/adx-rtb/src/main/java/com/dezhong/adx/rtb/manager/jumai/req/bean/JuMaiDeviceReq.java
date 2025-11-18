package com.dezhong.adx.rtb.manager.jumai.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/1/6 15:57
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JuMaiDeviceReq {
    /**
     * 设备 IP，必须是客户端真实获取 IP
     */
    private String ip;
    /**
     * 网络类型，0：未知，1：wifi，2：2G，3：3G，4：4G
     */
    private Integer net;
    /**
     * 网络运营商 ，46000：中国移动、46002：中国移动、46001：中国联通、46003：中国电信
     */
    private Integer carrier;
    /**
     * 浏览器 ua ,必须是客户端系统的 UA
     */
    private String ua;
    /**
     * 设备类型，（0 未知、1 phone、 2 pad、 3pc、4 wap）
     */
    private Integer type;
    /**
     * 客户端操作系，1：Android、 2 ：IOS、
     */
    private Integer os;
    /**
     * 系统版本
     */
    private String osv;
    /**
     * 移动设备身份码
     */
    private String imsi;
    /**
     * 安卓 imei
     */
    private String imei;
    /**
     * 安卓 imei MD5值
     */
    private String imeimd5;
    /**
     * 安卓 ID
     */
    private String aid;
    /**
     * 设备的 MAC 地址
     */
    private String mac;
    /**
     * IOS 的 idfv
     */
    private String idfv;
    /**
     * IOS 的 idfa
     */
    private String idfa;
    /**
     * ios 中的 openudid
     */
    private String oid;
    /**
     * 设备品牌
     */
    private String brand;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 屏幕密度
     */
    private Double density;
    /**
     * 屏幕宽度
     */
    private Integer sw;
    /**
     * 屏幕高度
     */
    private Integer sh;
    /**
     * 横竖屏 0：未知、1：竖屏、2：横屏
     */
    private Integer so;
    /**
     * 经度
     */
    private Double lon;
    /**
     * 纬度
     */
    private Double lat;
    /**
     * 安卓10 ID，获取不到imei时必填
     */
    private String oaid;
    /**
     * ios的caid
     */
    private String acid;
    /**
     * 系统启动标识，例如：iOS：1623815045.970028， Android：ec7f4f33-411a-47bc-8067-744a4e7e0723
     */
    private String boot_mark;
    /**
     * 系统更新标识，例如：iOS:1581141691.570419583，Android：1004697.709999999
     */
    private String update_mark;
    /**
     * 华为安卓设备的HMS Core 的版本号，保留原始值（华为必传）
     */
    private String hms_ver;
    /**
     * 应用商店版本号(huawei、oppo、vivo 必传)
     */
    private String appstore_version;
}
