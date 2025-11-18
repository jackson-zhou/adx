package com.dezhong.adx.rtb.manager.puxing.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/27 18:04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingDeviceReq {
    /**
     * 非必填，iOS时：阿里设备AAID，安卓设备时：Android Advertising ID
     */
    private String aaid;
    /**
     * 必填，原始 Android ID，当os为android时，可通过此字段传输安卓id。示例：8f029bd7bcf2942
     */
    private String androidId;
    /**
     * 必填，安卓API等级：安卓系统版本系统级别示例 29。Level>=29时，视为安卓系统为 Android Q 及以上
     */
    private Integer apiLevel;
    /**
     * 非必填，应用商店带点版本号名称；(vovi、小米、华为、oppo 等必传)；例如：8.2.9
     */
    private String app_store_version;
    /**
     * 非必填，应用商店不带点版本号；(vovi、小米、华为、oppo 等必传)；例如：8
     */
    private String app_store_version_code;
    /**
     * 非必填，电池电量比例（iOS 设备必填）例如: 60 代表 60%，80 代表80%
     */
    private Integer battery_power;
    /**
     * 非必填，电池充电状态（iOS 设备必填）1 - 未知状态 2 - 不在充电 3 - 正在充电 4 - 满电状态
     */
    private Integer battery_status;
    /**
     * 非必填，oppo必填，系统启动标识：<br/>iOS 例子：1623815045.970028 <br/>Android 例 子 ： ec7f4f33-411a-47bc-80 67-744a4e7e0723 <br/>跑 tanx 预算必填，否则不计费
     */
    private String bootMark;
    /**
     * 必填，⼿机品牌，Apple，Huawei, 未知填unknown
     */
    private String brand;
    /**
     * 非必填，广告协会生成的CAID，当os为ios设备时， idfa字段和caid字段⼆选⼀传⼊。
     */
    private String caid;
    /**
     * 非必填，处理器主频（iOS 设备必填）
     */
    private Integer cpu_freq;
    /**
     * 非必填，处理器核数（iOS 设备必填）
     */
    private Integer cpu_num;
    /**
     * 必填，设备类型： 0 - 未知 ；1 - 手机 ；2 - 平板 ；3 - 智能 TV ；4 - PC ；5 - wap ；6 - server
     */
    private Integer dType;
    /**
     * 必填，设备屏幕密度,Android 参考 DisplayMetrics.density,iOS 参考 UIScreen.scale
     */
    private Integer density;
    /**
     * 非必填，设备名称（iOS 设备必填）列如张三的iphone
     */
    private String device_name;
    /**
     * 非必填，设备名称（iOS 设备必填）
     */
    private String device_name_md5;
    /**
     * 必填，移动设备屏幕物理像素密度，常⻅的取值 1.5，1.0 2.5 3.0
     */
    private Integer dpi;
    /**
     * 非必填，应用市场版本（华为设备必填）
     */
    private String hag;
    /**
     * 非必填，物理硬盘大小，单位：byte（iOS 设备必填）
     */
    private Integer hard_disk;
    /**
     * 非必填，鸿蒙内核版本（华为设备必填）
     */
    private String hms;
    /**
     * 必填，硬件型号版本 （例如： FRD-AL00，7S，默认值：unkown）
     */
    private String hwv;
    /**
     * 非必填，当os为ios设备时， idfa字段和caid字段⼆选⼀传⼊。 idfa明⽂为16进 制32位⻓度全⼤写的字符串，按8-4-4-4-12的⻓度分布：9C287922-EE26-4501-94B5-DDE6F83E1475
     */
    private String idfa;
    /**
     * 非必填，IDFA 授权策略（iOS 设备必填）0 - 未确定 1 - 受限制 2 - 被拒绝 3 - 已授权
     */
    private Integer idfa_policy;
    /**
     * 非必填，原始 IDFV 值（iOS 设备必须
     */
    private String idfv;
    /**
     * 必填，安卓设备的imei号明⽂，⻓度<=16位，数字或字符,优先取imei；如果没有，则填写meid；如果meid没有则留空。当os为android时， imei、imeiMd5、oaid作为必选字段，可以三选⼀。其中imei字段传输明⽂值，示例：861916030230770或A01234567890FF
     */
    private String imei;
    /**
     * 非必填，移动⽤户识别码，标准的IMSI卡串信息，必须为460开头的，总长度不超过15位
     */
    private String imsi;
    /**
     * 必填：原始MAC地址，安卓获取不到100%没填充，格式例：02:02:02:02:02:02
     */
    private String mac;
    /**
     * 必填，MCC+MNC，详见 Mobile country code：46000、46002、46007 - 中国移动；46001、46006 - 中国联通；46003、46005 - 中国电信
     */
    private String mccmnc;
    /**
     * 必填，Android ID 的 MD5 值，示例：0bdf3a4ca9c5f01ba01f59cc2f986cad
     */
    private String md5AndroidId;
    /**
     * 非必填，idfa的Md5值，iOS设备必填
     */
    private String md5Idfa;
    /**
     * 非必填，原始 IDFV md5 值（iOS 设备必须
     */
    private String md5Idfv;
    /**
     * 必填，imei使⽤md5加密，全⼤写的字符串。当os为android时， imei、imeiMd5、oaid作为必选字段，可以三选⼀。其中imei字段传输明⽂值，示例：ED5B86E6771370C5C172829975E684DC
     */
    private String md5Imei;
    /**
     * 非必填：原始MAC地址 的md5加密，格式例：02:02:02:02:02:02
     */
    private String md5Mac;
    /**
     * 原始oaid md5必填
     */
    private String md5Oaid;
    /**
     * 非必填，原始 openUDID MD5 值（iOS 设备必填）
     */
    private String md5Openudid;
    /**
     * 非必填，手机设备的meid号
     */
    private String meid;
    /**
     * 非必填，物理内存大小，单位：byte（iOS 设备必填）
     */
    private Integer memory;
    /**
     * 必填，设备硬件型号，示例：P7，honor
     */
    private String model;
    /**
     * 必填，原始 oaid 值（Android 10 以上设备必填）移动安全联盟推出的匿名设备标识符http://www.msa-alliance.cn
     */
    private String oaid;
    /**
     * 非必填，原始 openUDID 值（iOS 设备必填）
     */
    private String openudid;
    /**
     * 必填，设备操作系统不可以为空，全部小写“ios”，“android”，“other”,“harmonyos”
     */
    private String os;
    /**
     * 必填，⼿机操作系统版本，未知填unknown,例如：”10.0.1”
     */
    private String ov;
    /**
     * 必填，屏幕尺⼨(ppi，每英⼨包含像素)
     */
    private Integer ppi;
    /**
     * 必填，设备屏幕的分辨率，例如:720*1280
     */
    private String resolution;
    /**
     * 建议填写，ROM版本号(OriginOS, colorOS, MIUI等ROM版本号)
     */
    private String rom_version;
    /**
     * 必填，⼿机屏幕⾼度，以像素为单位
     */
    private Integer screenHeight;
    /**
     * 必填，横竖屏，0:未知，1: 竖屏 ，2:横屏
     */
    private Integer screenOrientation;
    /**
     * 必填，⼿机屏幕尺寸，例:4.7 , 5.5 单位:英寸
     */
    private String screenSize;
    /**
     * 必填，⼿机屏幕宽度，以像素为单位
     */
    private Integer screenWidth;
    /**
     * 非必填，系统设备序列号Build.SERIAL
     */
    private String serialno;
    /**
     * 建议，Android ID 的 SHA1 值
     */
    private String sha1AndroidId;
    /**
     * 非必填，idfa的sha1值，iOS设备必填
     */
    private String sha1Idfa;
    /**
     * 建议，IMEI 的 SHA1 值
     */
    private String sha1Imei;
    /**
     * 非必填：原始MAC地址 的sha1加密，格式例：02:02:02:02:02:02
     */
    private String sha1Mac;
    /**
     * 必填：⼿机浏览器的user-agent(不支持自定义)
     */
    private String ua;
    /**
     * 非必填，oppo必填，系统启动标识：<br/>iOS 例子：1623815045.970028 <br/>Android 例 子 ： ec7f4f33-411a-47bc-80 67-744a4e7e0723 <br/>跑 tanx 预算必填，否则不计费
     */
    private String updateMark;
    /**
     * 必填，制造厂商 XiaoMi,HUAWEI, 未知填unknown
     */
    private String vendor;
}
