package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/12/28 11:23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangDeviceReq {
    /**
     * 浏览器User-Agent属性
     */
    private String ua;
    /**
     * 设备用户信息
     */
    private WangXiangGeoReq geo;
    /**
     * 浏览器标准中的“不跟踪”标志，其中0=跟踪是不受限制的，1=不跟踪。
     */
    private Integer dnt;
    /**
     * 设备IP
     */
    private String ip;
    /**
     * 设备IPv6
     */
    private String ipv6;
    /**
     * 屏幕方向
     * 0：未知
     * 1：竖屏
     * 2：横屏
     */
    private Integer orientation;
    /**
     * 设备类型，
     * 1.Mobile/Tablet Version 2.0
     * 2.Personal Computer Version 2.0
     * 3.Connected TV Version 2.0
     * 4.Phone New for Version 2.2
     * 5.Tablet 	New for Version 2.2
     * 6.Connected Device  New for Version 2.2
     * 7.Set Top Box 	New for Version 2.2
     */
    private Integer devicetype;
    /**
     * 设备制造商
     */
    private String make;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 设备操作系统，值填为：ios 或者 android
     */
    private String os;
    /**
     * 设备操作系统版本
     */
    private String osv;
    /**
     * 当OS为Android时，oaid与imei其中一项必填
     */
    private String oaid;
    /**
     * 设备的oaid md5值(安 卓需要)
     */
    private String oaid_md5;
    /**
     * 硬件型号版本，例如iPhone5S中的 5S
     */
    private String hwv;
    /**
     * 设备屏幕高，单位像素
     */
    private Integer h;
    /**
     * 设备屏幕宽，单位像素
     */
    private Integer w;
    /**
     * 每英寸屏幕大小，单位像素
     */
    private Integer ppi;
    /**
     * 物理像素和设备独立像素的比例
     */
    private Float pxratio;
    /**
     * Browser language using ISO-639-1-alpha-2.
     */
    private String language;
    /**
     * 运营商，空=不限，1=移动，2=联通，3=电信
     */
    private String carrier;
    /**
     * 连接网络类型，0=未识别，1=WIFI，2=2G，3=3G，4=4G，5=5G
     */
    private Integer connectiontype;
    /**
     * 当OS为Android时，oaid与imei其中一项必填
     */
    private String imei;
    /**
     * Device ID(IMEI)SHA1加密
     */
    private String didsha1;
    /**
     * Device ID(IMEI)MD5加密
     */
    private String didmd5;
    /**
     * 安卓ID，操作系统为安卓时必填
     */
    private String androidid;
    /**
     * Device ID(Android ID),SHA1加密
     */
    private String dpidsha1;
    /**
     * Device ID(Android ID),MD5加密
     */
    private String dpidmd5;
    /**
     * Mac地址
     */
    private String mac;
    /**
     * Mac,SHA1加密
     */
    private String macsha1;
    /**
     * Mac,MD5加密
     */
    private String macmd5;
    /**
     * ios标识，操作系统为iOS时必填
     */
    private String idfa;
    /**
     * MD5（32位大写）
     */
    private String ifamd5;
    /**
     * Caid数组对象
     */
    private List<WangXiangCaidReq> caid;
    /**
     * 设备的idfv(ios需要)
     */
    private String idfv;
    /**
     * 设备的idfv md5(ios需 要)
     */
    private String Idfvmd5;
    /**
     * open_udid(ios需要
     */
    private String openudid;
    /**
     * open_udid md5值 (ios需要
     */
    private String openudidmd5;
    /**
     * 移动设备序列号，Build.SERIAL
     */
    private String Serialno;
    /**
     * 扩展字段
     */
    private Object ext;
    /**
     * 设备启动时间，单位秒。1685078555
     */
    private String device_start_sec;
    /**
     * 系统更新时间，单位:秒1595214620.383940
     */
    private String device_update_soc;
    /**
     * md5 后的设备名称
     */
    private String hwname;
    /**
     * 系统启动标识，原值 传输
     */
    private String bootmark;
    /**
     * 系统更新标识，原值 传输，
     */
    private String updatemark;
    /**
     * 系统型号
     */
    private String hwmachine;
    /**
     * 国家代码。代码参考见附录
     */
    private String countrycode;
    /**
     * 系统内存。代码参考见附录
     */
    private String sysmemory;
    /**
     * 硬盘容量。代码参考见附录
     */
    private String sysdisksize;
    /**
     * 机器类型，IPad，模拟器
     */
    private String machinetype;
    /**
     * 是否越狱.0否，1是
     */
    private String jailbreak;
}
