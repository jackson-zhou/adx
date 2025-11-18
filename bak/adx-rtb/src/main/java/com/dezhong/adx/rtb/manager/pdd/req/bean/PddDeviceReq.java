package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddDeviceReq {
    /**
     * 设备 user-agent
     */
    private String ua;
    /**
     * Ipv4 地址
     */
    private String ip;
    /**
     * Ipv6 地址
     */
    private String Ipv6;
    /**
     * 设备类型 附录 6.4
     */
    private Integer devicetype;
    /**
     * 设备厂商
     */
    private String make;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 操作系统
     */
    private String os;
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 屏幕高；像素
     */
    private Integer h;
    /**
     * 屏幕宽；像素
     */
    private Integer w;
    /**
     * 联网类型 附录 6.2
     */
    private Integer connectiontype;
    /**
     * 运营商 附录 6.3
     */
    private String carrier;
    /**
     * 用户安卓终端的 imei 值；优先使用 imei_md5
     */
    private String imei;
    /**
     * 用户安卓终端的 imei md5 加密值。
     */
    private String imei_md5;
    /**
     * 用户安卓终端的 androidid；优先使用 androidid_md5
     */
    private String androidid;
    /**
     * 用户安卓终端的 androidid md5 加密值。
     */
    private String androidid_md5;
    /**
     * 用户苹果终端的 idfa 值；优先使用 idfa_md5
     */
    private String idfa;
    /**
     * 用户苹果终端的 idfa md5 加密值
     */
    private String idfa_md5;
    /**
     * 用户安卓终端的 oaid 值；优先使用 oaid_md5
     */
    private String oaid;
    /**
     * 用户安卓终端的 oaid md5 加密值
     */
    private String oaid_md5;
    /**
     * China Advertising Identifier for IOS
     */
    private String caid;
    /**
     * Pinduoduo Advertising IDentifier
     */
    private String paid;

    private String pnid;
    /** 设备初始化时间（9 位小数）*/
    private String birth_time;
    /** 系统启动时间（整数） */
    private String boot_time;
    /** 系统更新时间（6 位小数） */
    private String update_time;
    /**
     * 地理位置 geo 对象
     */
    private PddGeoReq geo;
    /**
     * 扩展信息.json 字符串，媒体广告平台和拼多多约定
     */
    private String ext;
}
