package com.dezhong.adx.rtb.manager.fengfei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl Created on 2022/11/21 10:41.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FengFeiDeviceReq {
    /**
     * 浏览器 user agent
     */
    private String ua;
    /**
     * IP 地址
     */
    private String ip;
    /**
     * 0.未知;1.pc;2.phone;3.pad;4.tv
     */
    private Integer devicetype;
    /**
     * 安卓对应包名或 iOS 对应商店ID
     * 注：移动资源请求必填
     */
    private String bundle;
    /**
     * 设备匿名设备标识符
     * 注：Android 资源请求，oaid、imei、imeimd5 三选一必填；
     */
    private String oaid;
    /**
     * 设备 IMEI 号
     * 注：Android 资源请求，oaid、imei、imeimd5 三选一必填；
     */
    private String imei;
    /**
     * 设备 IMEI 号,MD5 加密
     * 注：Android 资源请求，oaid、imei、imeimd5 三选一
     * 必填；
     */
    private String imeimd5;
    /**
     * iOS 终端设备的 identifier for advertising 明文，保持字母大写。
     * 注：iOS 资源请求，ifa 信息为必填；
     */
    private String ifa;
    /**
     * Android 终端设备的 AndroidID
     */
    private String dpid;
    /**
     * Android 终端设备的 AndroidID，MD5 加密
     */
    private String dpidmd5;
    /**
     * 终端网卡 MAC 地址
     */
    private String mac;
    /**
     * 终端网卡 MAC 地址，MD5 加密
     */
    private String macmd5;
    /**
     * 网络连接类型。0.未知;1.WIFI;2.2G;3.3G;4.4G;5.5G
     */
    private Integer connectiontype;
    /**
     * 运营商。0.未知;1.中国移动;2.中国联通;3.中国电信;
     */
    private Integer carrier;
    /**
     * 设备制造商(例如：HUAWEI)
     */
    private String make;
    /**
     * 设备品牌(例如：honor)
     */
    private String brand;
    /**
     * 设备型号(例如：FRD-AL00)
     */
    private String model;
    /**
     * 设备操作系统(例如：Android；iOS)
     */
    private String os;
    /**
     * 操作系统硬件版本(安卓 API 等级)(例如：28)
     */
    private String osv;
    /**
     * 操作系统用户可视版本(例如：9.0.0)
     */
    private String osr;
    /**
     * 设备屏幕像素高
     */
    private Integer h;
    /**
     * 设备屏幕像素宽
     */
    private Integer w;
    /**
     * 设备像素密度
     */
    private Integer ppi;
    /**
     * 经度
     */
    private Float lon;
    /**
     * 纬度
     */
    private Float lat;
    /**
     * 开发者匿名设备标识符，Android Q 以上会有该值
     */
    private String vaid;
    /**
     * vivo 应用商店版本号，如果是vivo 则必填
     */
    private String vivostorever;
    /**
     * 系统所在时区(例如：Asia/Shanghai)
     */
    private String ostimezone;
    /**
     * 系统编译时间戳
     * 注：Android 资源请求，syscpmtime 信息为必填；
     */
    private Long syscpmtime;
    /**
     * 系统开机时间戳
     */
    private Long startuptime;
    /**
     * 系统版本更新时间戳
     */
    private Long mbtime;
    /**
     * 设备的 cpu 核心数量
     */
    private Integer cpunum;
    /**
     * 磁盘总空间，单位 Byte
     */
    private Long disktotal;
    /**
     * 内存总空间，单位 Byte
     */
    private Long memtotal;
    /**
     * 无线网 ssid 名称
     */
    private String ssid;
    /**
     * wifi 路由的mac 地址
     */
    private String wifi_mac;
    /**
     * Ios 设备的应用开发商标识符
     * 注：iOS 资源请求，idfv 信息为必填；
     */
    private String idfv;
    /**
     * Ios 设备的广告标识授权情况(例如：3，代表
     * authorized)
     * 注：iOS 资源请求，authstatus 信息为必填；
     */
    private String authstatus;
    /**
     * 系统更新标识，原值传输，取值参见附录一，iOS：
     * 1581141691.570419583
     * Android：1004697.70999999
     */
    private String update_mark;
    /**
     * 系统启动标识，原值传输，取值参见附录一，iOS：
     * 1623815045.970028，
     * Android：ec7f4f33-411a-47bc-8067-744a 4e7e072
     */
    private String boot_mark;
    /**
     * HMS Core 版本号，实现被推广
     * 应用的静默安装依赖 HMS Core 能力。华为设备且投放华为平台必填。verCodeOfHms >= 50200100，参考附录二
     */
    private String verCodeOfHms;
    /**
     * 应用市场版本号。与下载类广告的转化路径有关。
     * 华为设备且投放华为平台必填。
     * verCodeOfAG >= 11000200，参考附录二
     */
    private String verCodeOfAG;
    /**
     * Ipv6 地址
     */
    private String ipv6;
}
