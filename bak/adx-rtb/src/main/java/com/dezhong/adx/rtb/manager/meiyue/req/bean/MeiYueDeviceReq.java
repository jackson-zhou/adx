package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/24 11:07.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueDeviceReq {
    /**
     * ua地址
     */
    private String ua;
    /**
     * Imei
     */
    private String did;
    /**
     * Imie md5 值
     */
    private String didmd5;
    /**
     * Android id
     */
    private String dpid;
    /**
     * Android id 的 md5 值
     */
    private String dpidmd5;
    /**
     * mac 地址
     */
    private String mac;
    /**
     * mac 地址的 md5 值
     */
    private String macmd5;
    /**
     * oaid 与 did 必须存在其中之一
     */
    private String oaid;
    /**
     * 苹果设备 idfv
     */
    private String vaid;
    /**
     * 苹果设备 idfa
     */
    private String ifa;
    /**
     * 客户端出口公网 ip
     */
    private String ip;
    /**
     * 设备厂商
     */
    private String make;
    /**
     * 设备型号
     */
    private String model;
    /**
     * android、ios
     */
    private String os;
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 操作系统版本 api 版本
     */
    private String osav;
    /**
     * 屏幕高度
     */
    private Integer h;
    /**
     * 屏幕宽度
     */
    private Integer w;
    /**
     * 网络类型： 1:unknown 2:wifi 4:2G
     * 5:3G
     * 6:4G
     * 7:5G
     */
    private Integer connectiontype;
    /**
     * 屏幕像素密度
     */
    private Integer ppi;
    /**
     * 运营商：cm 中国移动，cu 中国联通，ct 中国电信，unknow 未知
     */
    private String carrier;
    /**
     * 运营商 mcc 和 mnc
     */
    private String mccmnc;
    /**
     * 设备系统语言
     */
    private String language;
    /**
     * 位置信息
     */
    private MeiYueGeoReq geo;
    /**
     * Tanx 反作弊参数-设备启动时间；
     * 见文档对接附件：《Tanx SSP API 新增参数说明》
     */
    private String bootmark;
    /**
     * Tanx 反作弊参数-设备系统更新时间；
     * 见文档对接附件：《Tanx SSP API 新增参数说明》
     */
    private String updatemark;
}
