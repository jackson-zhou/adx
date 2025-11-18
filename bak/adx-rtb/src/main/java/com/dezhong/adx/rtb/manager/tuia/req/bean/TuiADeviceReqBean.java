package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiADeviceReqBean {
    /*Y	设备 IPv4 地址*/
    private String ip;
    /*N	设备 IPv6 地址*/
    private String ipv6;
    /*Y	浏览器 User-agent*/
    private String ua;
    /*N	运营商 ID （46000 中国移动,46001 中国联通,46003 中国电信,-1 未知）*/
    private String carrier;
    /*	N	网络类型 （0 未知,1 Ethernet,2 Wifi,3 蜂窝数据网络-未知,4 蜂窝数据网络-2G,5 蜂窝数据网络-3G,6 蜂窝数据网络-4G,7 蜂窝数据网络-5G ）*/
    private Integer connectiontype;
    /*	N	设备类型 （参照附录 5.3）*/
    private Integer devicetype;
    /*N	imsi*/
    private String imsi;
    /*N for andriod	安卓 ID(请根据长度判断等于32 时为 md5 加密后的值)*/
    private String androidid;
    /*N for android	用户安卓终端的使用 imei_md5	imei 值;优先*/
    private String imei;
    /*N for android	用户安卓终端的密值。	imei md5 加*/
    private String imei_md5;
    /*N for android	用户安卓终端的使用 oaid_md5	oaid 值;优先*/
    private String oaid;
    /*N for android	用户安卓终端的密值	oaid md5 加*/
    private String oaid_md5;
    /*N	明文 mac 地址或者 md5 加密 mac (请根据长度判断等于 32 时为 md5 加密后的值)*/
    private String mac;
    /*N for ios	用户苹果终端的 idfa 值;优先使用 idfa_md5*/
    private String idfa;
    /*N for ios	用户苹果终端的 idfa md5 加密值*/
    private String idfa_md5;
    /*N	H5 页面取不到用户标识时，由媒体侧随机生成的用户 ID*/
    private String uuid;
    /*N	设备生产商例：HuaWei*/
    private String make;
    /*N	设备型号例：Meta 8*/
    private String model;
    /*N	厂商应用商店版本号(vovi、小米、华为、oppo 等厂商应 用商店)*/
    private String appstore_ver;
    /*N	华为 HMS Core 版本号*/
    private String hmscore;
    /*N	系统启动标识（阿里）*/
    private String boot_mark;
    /*N	系统更新标识（阿里）*/
    private String update_mark;
    /*N	当前设备语言例:zh-CH*/
    private String lan;
    /*Y	设备操作系统(Android,iOS,WP,Others) 四种*/
    private String os;
    /*N	操作系统版本*/
    private String osv;
    /*N	设备屏幕高度*/
    private String h;
    /*N	设备屏幕宽度*/
    private String w;
    /*N	设备屏幕像素密度:286*/
    private String ppi;
    /*N	横竖屏(-1:未知，1:横屏，0:竖屏)*/
    private String orientation;
    /*N	设备位置属性*/
    private TuiAGeoReqBean geo;

}
