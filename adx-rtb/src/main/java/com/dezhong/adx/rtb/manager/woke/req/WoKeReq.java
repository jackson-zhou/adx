package com.dezhong.adx.rtb.manager.woke.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.woke.req.bean.WoKeLabelReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class WoKeReq extends BasicBidRequest {
    /*是   对接 api 版本*/
    private String apiVersion;
    /*是   在本平台注册的广告位 ID*/
    private String pid;
    /*是  媒体使用 HTTP 类型  1–只支持 http(默认) 2–只支持 https*/
    private Integer secure;
    /*是   设备类型  -1-未知0-phone 1–pad 2–pc 3–tv 4–wap 5–server*/
    private String device_type;
    /*是   客户端操作系统  取值：Android、IOS、Others*/
    private String device_os;
    /*是  操作系统版本号*/
    private String device_type_os;
    /*是  IOS 设备的 OpenUDID（仅 IOS  必填）*/
    private String device_ios_openudid;
    /*是  AndroidID（仅 Android 必填）*/
    private String device_adid;
    /*是  (andorid 版本>=10 必填)移动安  全联盟匿名设备标识符*/
    private String device_oaid;
    /*是  oaid 加密方式。0：原值 1：MD5  2：SHA1*/
    private String device_oaid_enc;
    /*是  客户端操作系统设备号  （仅 Android 必填）*/
    private String device_imei;
    /*是  imei 加密方式。0：原值 1：MD5  2：SHA1*/
    private String device_imei_enc;
    /*是  IOS 设备IDFA（仅IOS 必填）*/
    private String device_ios_idfa;
    /*是  idfa 加密方式。0：原值 1：MD5  2：SHA1*/
    private String device_ios_idfa_enc;
    /*是  iOS 设备的 IDFV（仅 IOS 必填）*/
    private String device_ios_idfv;
    /*是  idfv 加密方式。0：原值 1：MD5  2：SHA1*/
    private String device_ios_idfv_enc;
    /*是  客户端的 MAC 地址*/
    private String device_mac;
    /*是  设备序列号*/
    private String device_serial;
    /*是  移动用户识别码*/
    private String device_imsinum;
    /*是  设备 ppi，表示以像素每英寸表  示的屏幕尺寸*/
    private String device_density;
    /*是  网络运营商，取值： “46000”（即中国移动） “46001”（即中国联通）  “46003”（即中国电信）*/
    private String device_imsi;
    /*是  联网类型，取值： 0—未知1—Ethernet 2—WIFI  3—蜂窝网络，未知代  4—2G  5—蜂窝网络，3G  6—蜂窝网络，4G  7—蜂窝网络，5G*/
    private String device_network;
    /*是  客户端外网  IP 地址，当广告请  求从服务器端发🎧时，该字段必填*/
    private String device_ip;
    /*是  User-Agent*/
    private String device_ua;
    /*是  移动设备屏幕物理像素密度，常  见的取值 1.5，1.0*/
    private String device_dpi;
    /*是  客户端屏幕宽度，以像素为单位*/
    private String device_width;
    /*是  客户端屏幕高度，以像素为单位*/
    private String device_height;
    /*是  屏幕方向，取值：  0–竖屏  1–横屏*/
    private String device_orientation;
    /*是  设备生产商*/
    private String device_vendor;
    /*是  设备品牌*/
    private String device_brand;
    /*是  设备型号*/
    private String device_model;
    /*否  目前使用的语言-国家，如 zh-CN*/
    private String device_lan;
    /*否  设备是否越狱/root，取值：  0-否/未知  1-是*/
    private String device_isroot;
    /*否  地理位置，经度*/
    private String device_geo_lon;
    /*否  地理位置，纬度*/
    private String device_geo_lat;
    /*否  系统启动标识：  iOS 例子：1623815045.970028  Android 例子：ec7f4f33-411a- 47bc-80 67-744a4e7e0723  跑 tanx 预算必填，否则不计费*/
    private String device_bootMark;
    /*否  系统更新标识：  iOS 例子：1581141691.570419 583  Android   例  子  ：  004697.709999999  跑 tanx 预算必填，否则不计费*/
    private String device_updateMark;
    /*否  华为 HMS Core 版本号*/
    private String hmscore;
    /*否  厂商应用商店版本*/
    private String appstoreVer;
    /*否  音频广告位请求时上传播放的  上下文，即  3-5 条播放内容信息*/
    private List<WoKeLabelReqBean> label;
    /*否           音频广告请求时应用在前台还  是后台 1：应用在前台 2：应用在后台*/
    private Integer reception;
    /*是        系统编译时间，时间  戳，精确到  毫秒，如 ：1655350416000*/
    private String sys_compilingTime;
    /*否        设备名称 md5 值*/
    private String device_name_md5;
    /*否        设备 machine 值*/
    private String hardware_machine;
    /*否        物理内存*/
    private String physical_memory_byte;
    /*否        磁盘大小*/
    private String harddisk_size_byte;
    /*否        系统更新时间*/
    private String system_update_sec;
    /*否        国家 如:CN*/
    private String country;
    /*否        语言*/
    private String language;
    /*否        时区*/
    private String time_zone;
    /*否        设备启动时间  （秒）*/
    private String device_start_sec;
    /*否        深度因子 t2（ios 选填）*/
    private String t2;
    /*否        深度因子 t8 （ios 选填）*/
    private String t8;
    /*否        keychain 持久化id （ios 选填）*/
    private String kid;
}
