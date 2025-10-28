package com.dezhong.adx.rtb.manager.leyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: szl
 * @date: 2023/02/13 10:40
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeYiDeviceReq {
    /**
     * 必填，描述发起当前请求的
     * 浏览器User Agent
     */
    private String ua;
    /**
     * 必填，当前设备的IP 信息
     */
    private String ip;
    /**
     * 可选，当前设备的 IPv6 信息可以获取的时候，推荐同时
     * 填充ip 和 Iρv6 字段
     */
    private String ipv6;
    /**
     * 条件必填，Android Q 以后
     * 的手机唯一标识符。当请求发自Android 设备时，必填
     */
    private String oaid;
    /**
     * 条件必填，设备号(IMEI)信
     * 息。当请求发自 Android 设备时，必填
     */
    private String did;
    /**
     * 条件必填，Androidid 信息。当请求发自 Android 设备
     * 时，必填
     */
    private String dpid;
    /**
     * 条件必填，设备MAC 信息。
     */
    private String mac;
    /**
     * 条件必填，Apple 设备 的
     * IDFA 信息。 当请求发自
     * Apple 设备时，必填
     */
    private String idfa;
    /**
     * 必填，提供完整的 Carrier 对
     * 象来描述当前运营商信息
     */
    private Integer carrier;
    /**
     * 必填，填充完整的 make 信息来描述当前设备的制造商
     * 信息
     */
    private String make;
    /**
     * 必填，填充完整的model 信息来描述当前设备的型号信
     * 息
     */
    private String model;
    /**
     * 必填，描述当前设备的操作
     * 系统信息
     */
    private Integer os;
    /**
     * 必填，当前设备操作系统的
     * 版本号信息
     */
    private String osv;
    /**
     * 必填，当前设备显示屏的宽
     * 度
     */
    private Integer w;
    /**
     * 必填，当前设备显示屏的高
     * 度
     */
    private Integer h;
    /**
     * 必填，发起当前请求的设备
     * 网络连接类型信息
     */
    private Integer connection_type;
    /**
     * 必填，发起当前请求的设备
     * 类型信息
     */
    private Integer device_type;
    /**
     * 选填，设备纬度
     */
    private Float lat;
    /**
     * 选填，设备经度
     */
    private Float lon;
    /**
     * 选填，设备PPI
     */
    private Integer ppi;
    /**
     * 安卓系统启动标识
     */
    private String boot_mark;
    /**
     * 安卓系统更新标识
     */
    private String update_mark;
    /**
     * 应用商店版本号
     */
    private String store_ver;
    /**
     * 广告协会生成的CAID
     */
    private String caid;
    /**
     * iOS 时:阿里设备 AAID, 安卓 设 备 时 :	Android
     * Advertsing ID
     */
    private String aaid;
    /**
     * ios 设备唯一-标志码， idfa
     * 关闭时使用
     */
    private String openudid;
}
