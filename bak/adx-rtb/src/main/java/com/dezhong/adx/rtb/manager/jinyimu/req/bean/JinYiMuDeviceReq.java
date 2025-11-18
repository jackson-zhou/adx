package com.dezhong.adx.rtb.manager.jinyimu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/08/28 11:40
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JinYiMuDeviceReq {
    /**
     * 系统浏览器useragent
     */
    private String ua;
    /**
     * 地域信息
     */
    private JinYiMuGeoReq geo;
    /**
     * 广域网的ipv4
     */
    private String ip;
    /**
     * ipv6
     */
    private String ipv6;
    /**
     * 设备类型
     * <p>
     * 1  – Mobile移动设备
     * <p>
     * 2  – PC个人电脑
     * <p>
     * 3  – TV电视
     * <p>
     * 4  – Phone手机
     * <p>
     * 5  – Tablet平板
     * <p>
     * 6  – BOX盒子
     */
    private Integer devicetype;
    /**
     * 设备制造商 (例如: apple,  小写)
     */
    private String make;
    /**
     * 设备品牌 (例如: iphone,  小写)
     */
    private String brand;
    /**
     * 设备型号 (例如：iphone6, ipad2  小写)
     */
    private String model;
    /**
     * 操作系统
     * <p>
     * unknown
     * <p>
     * iOS
     * <p>
     * Android
     * <p>
     * Windows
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
     * 设备序列号Build.SERIAL
     */
    private String serialno;
    /**
     * 分辨率 - eg:3.0. 安卓平台参考： DisplayMetrics.density ; 苹果平台参考： UIScreen.scale
     */
    private Float density;
    /**
     * 每英寸的显示点数量 eg: 340、360、400、420、440、480、560、640
     */
    private Integer dpi;
    /**
     * 每英寸的显示像素数量 eg: 326、476、460、458
     */
    private Integer ppi;
    /**
     * 设备屏幕尺寸 eg: 5.8
     */
    private Float inch;
    /**
     * 运营商
     * <p>
     * 0–未知
     * <p>
     * 1 - China Mobile
     * <p>
     * 2 - China Unicom
     * <p>
     * 3 –China Telecom
     */
    private Integer carrier;
    /**
     * 网络类型
     * <p>
     * 0 – 未知
     * <p>
     * 1 – 有线网络
     * <p>
     * 2 –wifi
     * <p>
     * 3 – 移动网络(未知具体类型)
     * <p>
     * 4 – 移动网络(2G)
     * <p>
     * 5 – 移动网络(3G)
     * <p>
     * 6 – 移动网络(4G)
     * <p>
     * 7 – 移动网络(5G)
     */
    private Integer connectiontype;
    /**
     * 设备号(IMEI)安卓10以下必传
     */
    private String imei;
    /**
     * imei(原值小写),再md5小写
     */
    private String imeimd5;
    /**
     * 安卓Androidid
     */
    private String androidid;
    /**
     * idfa
     */
    private String idfa;
    /**
     * idfa(原值大写),再md5小写。
     */
    private String idfamd5;
    /**
     * caid 如果idfa不传，必须传。
     */
    private String caid;
    /**
     * caid md5值(iOS请求填写)
     */
    private String caidmd5;
    /** caid_version 版本号(iOS请求填写)。*/
    private String caidver;
    /**
     * mac(大写，去掉分割符)
     */
    private String mac;
    /**
     * 国际移动用户识别码
     */
    private String imsi;
    /**
     * 设备标识符,Android系统10版本以上必传
     */
    private String oaid;
    /**
     * oaid(原值小写),再md5小写
     */
    private String oaidmd5;
    /**
     * 手机 ROM 的版本号
     */
    private String romversion;
    /**
     * iOS,IDFV(identifierForVendor)
     */
    private String idfv;
    /**
     * iOS,硬盘大小 ,单位:B,eg:63900340224
     */
    private String disksize;
    /**
     * iOS,内存大小 ,单位:B,eg:3955589120
     */
    private String memorysize;
    /**
     * iOS,cpu个数 eg:4
     */
    private String cpunum;
    /**
     * iOS,电池电量百分比 ，eg:60
     */
    private String battery;
    /**
     * iOS,⼿机名，如：XXX的iPhone
     */
    private String phonename;
    /**
     * iOS,⼿机名md5加密哈希值，和phonename可以提供其中一个
     */
    private String phonenamemd5;
    /**
     * 参考获取示例 例设备最近⼀次开机时间，iOS必传，秒级时间戳，⼩数点后保留6 位，如：1595214620.383940
     */
    private String sysboottime;
    /**
     * 参考获取示例设备初始化时间, 如：1649783466.444164583
     */
    private String sysinittime;
    /**
     * 参考获取示例 例⼿机系统的更新时间（时间戳）
     */
    private String sysupdatetime;
    /**
     * 系统编译时间
     */
    private String syscompilingtime;
    /**
     * iOS必传，设备语⾔代码,eg: zh_CN
     */
    private String language;
    /**
     * iOS必传，当前设备时区,eg: GMT+08:00
     */
    private String timezone;
    /**
     * ⼴告标识授权情况 (受限制:1,未允许:0,授权通过:3,拒绝:2)
     */
    private String authstatus;
    /**
     * 设备machine值，取值对齐device JSON对象的model字段示例："iPhone10,3"
     */
    private String hardwaremachine;
    /**
     * 设备model值示例："D22AP"
     *
     *  (iOS请求填写)
     */
    private String hardwaremodel;
    /**
     * 设备硬件型号版本，如：iPhone 5S中的 5S
     */
    private String hwv;
    /**
     * 无线网 SSID 名称
     */
    private String ssid;
    /**
     * WIFI 路由器 MAC 地址
     */
    private String wifimac;
    /**
     * WIFI 热点名称，用于判断用户当前所
     * <p>
     * 处场所
     */
    private String wifiname;
    /**
     * 安卓API-Level - Android API Level （苹果流量可传空）
     */
    private String apilevel;
    /**
     * 应⽤商店版本号 - oppo、vivo、华为、小米等机型，强烈建议传
     */
    private String appstorever;
    /**
     * 影响阿里系的广告推荐传，否则无法填充,下载示例
     */
    private String bootmark;
    /**
     * 影响阿里系的广告推荐传，否则无法填充,下载示例
     */
    private String updatemark;
    /**
     * 用户安装应用列表，传包名
     */
    private List<String> inspkg;
    /**
     * 深度因子 T2，ios 选填,下载示例
     */
    private String k2;
    /**
     * 深度因子 T8，ios 选填,下载示例
     */
    private String k8;
    /**
     * keychain 持久化 ID，ios 选填,下载示例
     */
    private String kid;
}

