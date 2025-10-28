package com.dezhong.adx.rtb.manager.meitu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/1/9 10:55.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuDeviceReq {
    /**
     * 设备类型，可选值：0-未知；1-手机；2-平板；3-电视设备；99-其他；
     */
    private Integer device_type;
    /**
     * 设备生产商，示例值：Xiaomi
     */
    private String brand;
    /**
     * 设备型号，示例值：MI 3W
     */
    private String model;
    /**
     * 设备 MAC 地址，示例值：00:0A:02:0B:03:0C
     */
    private String mac;
    /**
     * iOS 设备 IDFA（广告标志），不能与 idfv 同时为空
     */
    private String idfa;
    /**
     * iOS 设备 IDFV（应用开发商标志），不能与 idfa 同时为空
     */
    private String idfv;
    /**
     * 手机 IMEI
     */
    private String imei;
    /**
     * 安卓匿名设备标志符，集成 oaid_sdk 后可获取
     */
    private String oaid;
    /**
     * Andorid 设备 id
     */
    private String android_id;
    /**
     * 屏幕宽度
     */
    private Integer screen_width;
    /**
     * 屏幕高度
     */
    private Integer screen_height;
    /**
     * 操作系统，取值：1-Android；2-iOS
     */
    private Integer os_type;
    /**
     * 操作系统版本，示例值：6.0
     */
    private String os_version;
    /**
     * 操作系统语言，示例值：zh
     */
    private String language;
    /**
     * 客户端 UA
     */
    private String user_agent;
    /**
     * 设备 IP，多个 IP 只取一个，优先级为：wifi、4G、3G、2G，当设备处于内网时，请使用内网 ip
     */
    private String ip;
    /**
     * 当前网络环境，0-未知，1-WIFI，2-2G，3-3G，4-4G，5-5G
     */
    private Integer connect_type;
    /**
     * 运营商
     */
    private MeiTuCarrierReq carrier;
    /**
     * 设备时区，示例值：GMT+08:00
     */
    private String timezone;
    /**
     * 设备 app 安装列表，值为已安装应用包名数组
     */
    private List<String> applist;
}
