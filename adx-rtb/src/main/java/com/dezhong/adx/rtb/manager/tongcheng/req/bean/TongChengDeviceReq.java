package com.dezhong.adx.rtb.manager.tongcheng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/2/6 19:49.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengDeviceReq {
    /**
     * 设备ip
     */
    private String ip;
    /**
     * 设备唯一标识
     */
    private String deviceId;
    /**
     * ios设备需传
     */
    private String idfa;
    /**
     * android10以下需传
     */
    private String imei;
    /**
     * android10以上需传
     */
    private String oaid;
    /**
     * 设备mac地址
     */
    private String mac;
    /**
     * 设备类型 0-手机;1-平板;2-PC;3-互联网电视
     */
    private Integer deviceType;
    /**
     * 操作系统ios、android
     */
    private String os;
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 0-未识别,1-wifi,2-2g,3-3g,4-4g,5-5g
     */
    private Integer network;
    /**
     * 网络运营商 0-未知,1-移动,2-联通,3-电信
     */
    private Integer operator;
    /**
     * 设备宽
     */
    private Integer width;
    /**
     * 设备高
     */
    private Integer height;
    /**
     * 设备密度，单位ppi
     */
    private Integer pixelRatio;
    /**
     * 屏幕方向 0-未知,1-竖屏,2-横屏
     */
    private Integer orientation;
    /**
     * 设备品牌
     */
    private String brand;
    /**
     * 设备型号
     */
    private String model;
    /**
     * UA
     */
    private String userAgent;
    /**
     * 经度
     */
    private Double lon;
    /**
     * 纬度
     */
    private Double lat;
    /**
     * 所在屏数0-未知,1~5-一~五屏,6- 五屏以上
     */
    private Integer pos;
    /**
     * androidId,android设备必传
     */
    private String adid;
    /**
     * 安卓设备imei MD5值
     */
    private String imeiMd5;
    /**
     * ios设备idfa MD5值
     */
    private String idfaMd5;
    /**
     * 安卓设备oaid MD5值
     */
    private String oaidMd5;
    /**
     * 已安装的 APP 列表，详细字段参见 UserAppInfo
     */
    private List<TongChengUserAppInfoReq> userAppInfo;
    /**
     * 应用商店版本号，参见九，应用商店版本号获取方式
     */
    private String appStoreVersion;
    /**
     * 鸿蒙操作系统版本号，参见九，获取 HMS Core 和 AG 版本号
     */
    private String hmsCoreVersion;
    /**
     * 华为应用市场version，参见九，获取 HMS Core 和 AG 版本号
     */
    private String agHwVersion;
}
