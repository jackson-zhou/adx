package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiDeviceReq {
    /**
     * 浏览器 useragent
     */
    private String ua;
    /**
     * 地域信息
     */
    private XianTuiGeoReq geo;
    /**
     * “DoNotTrack”标记false – cantrack true – don’ttrack
     */
    private Boolean dnt;
    /**
     * ipv4
     */
    private String ip;
    /**
     * ipv6
     */
    private String ipv6;
    /**
     * 设备类型
     * 1–Mobile 移动设备
     * 2– PC 个人电脑
     * 3–TV 电视
     * 4–Phone 手机
     * 5–Tablet 平板
     * – BOX 盒子
     */
    private Integer devicetype;
    /**
     * 设备制造商 (例如: apple, 小写)
     */
    private String make;
    /**
     * 设备品牌 (例如: iphone, 小写)
     */
    private String brand;
    /**
     * 设备型号 (例如：iphone6, ipad2 小写)
     */
    private String model;
    /**
     * 操作系统unknown iOS Android Windows
     */
    private String os;
    /**
     * 操作系统版本号 (例如：3.1.2)
     */
    private String osv;
    /**
     * 物理屏幕高度
     */
    private Integer h;
    /**
     * 物理屏幕宽度
     */
    private Integer w;
    /**
     * 运营商
     * 0–未知
     * 1 - China Mobile 2 - China Unicom 3 - ChinaTelecom
     */
    private Integer carrier;
    /**
     * 网络类型0
     * – 未知
     * 1– 有线网络
     * 2–wifi
     * 3– 移动网络(未知具体类型)
     * 4 – 移动网络(2G)
     * 5 – 移动网络(3G)
     * 6 – 移动网络(4G)
     * 7 – 移动网络(5G)
     */
    private Integer connectiontype;
    /**
     * 设备号(IMEI)
     */
    private String imei;
    /**
     * 设备号(IMEI)的 sha1 哈希值
     */
    private String imeisha1;
    /**
     * 设备号(IMEI)的 md5 哈希值
     */
    private String imeimd5;
    /**
     * Androidid
     */
    private String androidid;
    /**
     * Androidid 的 sha1 哈希值	16
     */
    private String androidsha1;
    /**
     * Andoridid 的 md5 哈希值
     */
    private String androidmd5;
    /**
     * idfa
     */
    private String idfa;
    /**
     * idfa 的 sha1 哈希值
     */
    private String idfasha1;
    /**
     * idfa 的 md5 哈希值
     */
    private String idfamd5;
    /**
     * mac(大写，去掉分割符)
     */
    private String mac;
    /**
     * mac 的 sha1 哈希值(在明文基础上取大写，
     * 去掉分割符取 sha1)
     */
    private String macsha1;
    /**
     *mac 的 md5 哈希值(在明文基础上取大写，
     * 去掉分割符取 md5)
     */
    private String macmd5;
    /**
     * 国际移动用户识别码
     */
    private String imsi;
    /**
     * 设备标识符,Android 系统 10 版本以上必传
     */
    private String oaid;
    /**
     * Dots Per Inch,点密度，例如 300
     */
    private Integer dpi;
    /**
     * 手机 ROM 的版本号
     */
    private String romversion;
    /**
     * 系统编译时间
     */
    private String syscompilingtime;
    /**
     * 无线网 SSID 名称
     */
    private String ssid;
    /**
     * WIFI 路由器 MAC 地址
     */
    private String wifimac;
    /**
     * WIFI 热点名称，用于判断用户当前所处场所
     */
    private String wifiname;
    /**
     * 屏幕尺寸, 例如 6.67
     *                5
     */
    private Float screen_inch;
    /**
     * Pixels Per Inch, 像素密度
     */
    private Integer ppi;
    /**
     * 系统启动标识,例:
     * Ios: 1623815045.970028
     * Android: ec7f4f33-411a-47bc-8067- 744a4e0723
     */
    private String boot_mark;
    /**
     * 系统更新标识,例:
     * Ios: 1581141691.570419583
     * Android: 1004697.709999999
     */
    private String update_mark;
    /**
     * 系统硬件版本,例: Ios(iphone 7s): 7s Android(安卓 api 版本): 28
     */
    private String os_hv;
    /**
     * 系统内存大小,单位:GB. 例: 4
     */
    private Integer sys_memory_size;
    /**
     * 系统存储空间大小, 单位:GB.例: 128
     */
    private Integer sys_disk_size;
    /**
     * 设备 cpu 核数,例: 4
     */
    private Integer sys_cpu_num;
    /**
     * 设备 cpu 频率，单位: GHz,例: 2.2
     */
    private Float sys_cpu_freq;
    /**
     * 密度.等于 dpi/inch, 常见取值 1.5,1.0.
     */
    private Float density;
    /**
     * 屏幕逻辑像素宽度
     */
    private Integer logic_w;
    /**
     * 屏幕逻辑像素高度
     */
    private Integer logic_h;
    /**
     * ios 唯一设备码
     */
    private String open_udid;
    /**
     * 移动设备序列号
     */
    private String serialno;
    /**
     * 设备名称
     */
    private String phone_name;
}
