package com.dezhong.adx.rtb.manager.zixuan.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.*;

/**
 * @author by cjf on 2021/05/26.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZiXuanReq extends BasicBidRequest {

    /** 本次请求唯一标识 */
    private String id;
    /** 广告位id，联系商务对接人员获取 */
    private Integer slot_id;
    /** 广告位宽度，单位：像素 */
    private Integer slot_width;
    /** 广告位高度，单位：像素 */
    private Integer slot_height;
    /** CPM 底价，单位：分 */
    private Integer bid_floor;
    /** 价格单位；USD：美元，CNY：人民币默认：CNY */
    private String bid_floor_cur;
    /** App的名称 */
    private String app_name;
    /** App的包名，需要和在提交注册的 AppStoreURL中App的包名⼀致 */
    private String app_package;
    /** App的版本号 */
    private String app_ver;
    /** App的应用商店下载地址 */
    private String app_store_url;
    /** 公网 ip 地址 */
    private String ip;
    /** webview 原始 user-agent,不支持自定义格式 */
    private String user_agent;
    /** 操作系统类型1：Android，2：iOS */
    private Integer os_type;
    /** 操作系统版本，如：10.2.1 */
    private String os_version;
    /** Android 必填，IMEI */
    private String imei;
    /** Android 10以上 必填，OAID */
    private String oaid;
    /** Android 必填，Android ID */
    private String android_id;
    /** 国际移动用户识别码 */
    private String imsi;
    /** iOS 必填，IDFA */
    private String idfa;
    /** iOS 建议，IDFV */
    private String idfv;
    /** iOS 建议，OpenUDID */
    private String openudid;
    /** iOS 建议，CAID */
    private String caid;
    /** 设备 MAC 地址 如：B8:37:65:F1:86:2D */
    private String mac;
    /** IMEI 地址的 MD5 值，全部小写 */
    private String imei_md5;
    /** Android ID 的 MD5 值，全部小写 */
    private String android_id_md5;
    /** MAC 地址的 MD5 值，全部小写 */
    private String mac_md5;
    /** 设备制造商 */
    private String vendor;
    /** 设备型号 */
    private String model;
    /** 设备序列号 */
    private String serialno;
    /** 设备屏幕朝向 0：未知，1：竖屏，2：横屏 */
    private Integer screen_orientation;
    /** 设备屏幕宽度，单位：像素 */
    private Integer screen_width;
    /** 设备屏幕高度，单位：像素 */
    private Integer screen_height;
    /** 设备屏幕像素密度，如：160 */
    private Integer screen_dpi;
    /** 设备屏幕密度，如：2.0 */
    private Double screen_density;
    /** 网络连接类型 0:未知,1:wifi,2:2g,3:3g,4:4g,5:5g */
    private Integer connection_type;
    /** 设备类型 1:手机,2:平板,3:智能 TV,4:PC */
    private Integer device_type;
    /** 网络运营商类型 1:中国移动，2:中国联通，3:中国电信 */
    private Integer carrier;
    /** 网络运营商ID, MCC+MNC，如:46000 */
    private Integer mccmnc;
    /** ⽆线⽹SSID 名称 */
    private String ssid;
    /** WIFI 路由器 MAC 地址 */
    private String wifi_mac;
    /** 手机 ROM 版本 */
    private String rom_version;
    /** 系统编译时间，时间戳 */
    private String sys_compiling_time;
    /** 应用商店版本号 vivo和oppo⼴告必填 */
    private String app_store_version;
    /** 经度 */
    private Double longitude;
    /** 纬度 */
    private Double latitude;
    /** 系统启动标识，原值传输 */
    private String boot_mark;
    /** 系统更新标识，原值传输 */
    private String update_mark;

}


