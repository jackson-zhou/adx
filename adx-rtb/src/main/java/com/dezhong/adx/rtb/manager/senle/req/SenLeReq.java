package com.dezhong.adx.rtb.manager.senle.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/17
 */
@Data
@Builder
@Accessors(chain = true)
@AllArgsConstructor
public class SenLeReq extends BasicBidRequest {
    /*必填	广告位唯一 ID 例如：123456789，由媒介人员提供*/
    private String id;
    /*必填	广告类型 1：横幅广告；2：开屏广告；3：原生信息流广告；4：插屏广告；5：激励视频；6: 原生视频*/
    private String type;
    /*必填	广告位宽度例如：640*/
    private String adw;
    /*必填	广告位高度例如：100*/
    private String adh;
    /*必填	应用程序主包名对于 Android 是应用的 PackageName， 对于 iOS 是 Bundle Identifier*/
    private String pkg;
    /*必填	APP 版本号 Android 需要获取 versionName，而不是versionCode， 推荐填写例如：1.1.1*/
    private String appv;
    /*必填	应用程序名称 app 名称，需要 UrlEncode 处理*/
    private String aname;
    /*必填	系统 webview 的 User-Agent 注意需要UrlEncode 处理*/
    private String ua;
    /*必填	设备系统类型0：Android； 1：Ios；2：Windows Phone； 3：Others；*/
    private String os;
    /*必填	操作系统版本号例如：6.0*/
    private String osv;
    /*必填	网络运营商类型1：中国移动；2：中国联通；3：中国电信；4：其他*/
    private String mnc;
    /*必填 网络连接类型0：5g 1：2g 2：3g 3：4g 4：wifi 5：other*/
    private String conn;
    /*必填	请求设备的公网出口 IPv4 地址例如：211.136.28.18*/
    private String ip;
    /*必填	手机设备厂商，例如：xiaomi，huawei*/
    private String maker;
    /*必填	设备品牌*/
    private String brand;
    /*必填	手机设备型号例如：notemi，v8*/
    private String model;
    /*必填	设备唯一标识对于 IOS 设备，该值为 idfa， 对于 Android 设备，该值为 imei，纯数字*/
    private String uuid;
    /*必填	Android Id，安卓设备必填格式要求[0-9A-Za-z]{16}*/
    private String anid;
    /*选填	Android 系统 10 以上版本必传安卓手机的 oaid*/
    private String oaid;
    /*选填	mac 地址，安卓设备必填例如：e8:bb:a8:1b:d5:51*/
    private String mac;
    /*必填 IDFV，iOS 设备推荐填写例如：E2DFA89-496A-47FD-9941-DF1FC4E6484A*/
    private String idfv;
    /*选填 针对 ios14 获取不到 idfa 的情况下必填*/
    private String caid;
    /*必填	OpenUDIDiOS 推荐填写*/
    private String oudid;
    /*选填	设备唯一标识的 MD5 值，对于安卓设备是 IMEI 的MD5 值，对于 iOS 是 IDFA 的MD5 值，如无法传递明文，可使用该字段*/
    private String umd5;
    /*选填	MAC 网卡地址的 MD5 值如无法传递明文，可使用该字段*/
    private String mmd5;
    /*选填	Android ID 的 MD5 值仅限安卓，如无法传递明文，可使用该字段*/
    private String amd5;
    /*选填	国际移动用户识别码例如：460023192787105*/
    private String imsi;
    /*选填	是否是 https 流量0：http; 1：https;不传默认 http 流量*/
    private String ssl;
    /*选填	是否支持 deeplink 0：不支持；1：支持；不填默认不支持*/
    private String isdp;
    /*必填	设备物理屏幕宽度例如：720*/
    private String pw;
    /*必填	设备物理屏幕高度例如：1280*/
    private String ph;
    /*选填	设备屏幕密度，例如：2.0*/
    private String den;
    /*选填	设备像素密度(每英寸像素个数)*/
    private String ppi;
    /*选填	设备屏幕方向0：未知；1：竖屏；2：横屏*/
    private String ori;
    /*选填	设备类型0：未知；1：移动手机；2：平板电脑；*/
    private String dtype;
    /*选填	是否支持 universallink 0：不支持；1：支持；不填默认不支持*/
    private String isurl;
    /*选填	wifi 路由器 mac 地址例如：08:9b:4b:99:6a:18*/
    private String wmac;
    /*选填	⽆线⽹ssid 名称例如：test-wifi*/
    private String ssid;
    /*选填	手机 rom 的版本号例如：8.1.0*/
    private String rver;
    /*选填	系统编译时间时间戳(毫秒值)*/
    private String sysc;
    /*选填	miui 版本(小米设备建议填写)*/
    private String miuiver;
    /*建议	华为安卓设备的 HMS Core 的版本号，保留原始值。华为手机必填*/
    private String hmsver;
    /*建议	华为安卓设备的 AG（应用市场）的版本号，保留原始值。*/
    private String hwagver;
    /*建议	应用商店带点版本号(vivo、小米、华为、oppo 等必传)；例如：8.2.1*/
    private String appsver;
    /*建议	应用商店不带点版本号(vivo、小米、华为、oppo 等必传)；例如：8*/
    private String appsvercode;
    /*建议	系统启动标识 例如：iOS：1623815045.970028;安卓：ec7f4f33-411a-47bc-8067-744a4e7e0723*/
    private String bootmark;
    /*建议	系统更新标识 例如：iOS：1581141691.570419583；安卓：1004697.709999999*/
    private String updatemark;
    /*建议	经度例如：111.467*/
    private String lon;
    /*建议	纬度例如：49.667*/
    private String lat;
    // 2022.10.20 新增的参数
    /*选填	系统最近一次启动时间戳(秒)ios 建议填写*/
    private String btime;
    /*选填	系统最近一次更新时间戳(秒)ios 建议填写*/
    private String uptime;
    /*选填	时区，ios 建议填写*/
    private String tzone;
    /*选填	物理内存大小，ios 建议填写*/
    private String memory;
    /*选填	物理硬盘大小，ios 建议填写*/
    private String hdisk;
    /*选填	处理器核数，ios 建议填写*/
    private String cpunum;
    /*选填	处理器主频，ios 建议填写*/
    private String cpufreq;
    /*选填	IDFA 授权策略， 0:未确定 1:受限制 2: 被拒绝 3:已授权 ios 建议填写*/
    private String idfapolicy;
    /*选填	电池充电状态，1:未知 2:不在充电 3:正在充电 4:满電 ios 建议填写*/
    private String bstatus;
    /*选填	电池电量比例，例如: 60 代表 60%，80 代表 80% ios 建议填写*/
    private String bpower;
    /*选填	设备名称的 MD5 值 ios 建议填写*/
    private String dnmd5;
    /*选填	hardware_machine 值 设备 machine 值 ios 建议填写*/
    private String hwm;
    /**
     * 阿里广告设备唯一标识
     */
    private String aaid;
    /**
     * skan 版本，iOS14 以上必传
     */
    private List<String> skanver;
    /**
     * 设备初始化时间。格式:1649783466.444164583 ios 建议填写
     */
    private String dftime;
}
