package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import com.dezhong.adx.rtb.controller.dongqiudi.enums.*;
import lombok.Data;

import java.math.BigInteger;
import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiDeviceReqBean {

    /** 浏览器	移动终端访问时的 User-Agent 信息，务必是合理有效的浏览器代理信息 */
    private String ua;
    /** 定位信息	该字段务必填写，目前我们仅接受 中国在内的地区，海外地区不支持 */
    private DongQiuDiGeoReqBean geo;
    /** Ipv4 地址	备注：绝对的公网 IP 地址，杜绝内网 IP，该地址务必是移动客户端的网络地址 */
    private String ip;
    /** Ipv6 地址	备注：绝对的公网 IP 地址，杜绝内网 IP，该地址务必是移动客户端的网络地址 */
    private String ipv6;
    /** 设备类型	移动设备类型，pc:2, tv:3, 手机:4, 平板:5, 机顶盒:7, 未知:0 */
    private DongQiuDiDeviceTypeEnum deviceType;
    /** 生产厂商	备注: 一个媒体一个设备不应该存在采集信息不一致问题，包括: 大小写 */
    private String make;
    /** 设备型号	备注: 一个媒体一个设备不应该存在采集信息不一致问题，包括: 大小写 */
    private String model;
    /** 操作系统	苹果设备 -> “ ios ” 或者 安卓设备 -> " ANDROID " */
    private DongQiuDiOsEnum os;
    /** 系统版本	例如: 1.0.0. 1.0.1 等， 格式务必合理有效 */
    private String osv;
    /** ROM 版本号	手机 ROM 的版本号 */
    private String rvs;
    /** 系统编译时间	手机操作系统的编译时间（时间戳） */
    private String sct;
    /** 安卓 API-Level	Android API Level （苹果流量不用填写） */
    private String anal;
    /** 硬件版本 */
    private String hwv;
    /** 屏幕分辨率高度	例如: 1920 * 1080 */
    private Integer h;
    /** 屏幕分辨率宽度	例如: 1920 * 1080 */
    private Integer w;
    /** 屏幕物理宽度	例如: 320 * 480 */
    private Integer sw;
    /** 屏幕物理高度	例如: 320 * 480 */
    private Integer sh;
    /** 像素密度	移动设备屏幕像素密度, 每英寸屏幕上显示的像素数量，相关资料可点击“参考”按钮查阅 */
    private Integer ppi;
    /** 分辨率值	例如: 3.0. 安卓平台参考: DisplayMetrics.density ; 苹果平台参考: UIScreen.scale */
    private Float density;
    /** 屏幕像素密度	移动设备屏幕物理像素密度，常见的取值 1.5，1.0， 相关资料可点击“参考”按钮查阅 */
    private Double dpi;
    /** 苹果 idfa	苹果 IDFA，针对苹果设备时，该字段为必填项 */
    private String ifa;
    /** 苹果 idfa	MD5（苹果IDFA），针对苹果设备时，该字段为必填项 */
    private String ifaMd5;
    /** 苹果 idfa	SHA1 (苹果 IDFA) ，针对苹果设备时，该字段为必填项 */
    private String ifaSha1;
    /** 苹果 idfv	苹果 IDFV，针对苹果设备时，该字段为必填项 */
    private String ifv;
    /** 苹果 idfv	MD5（苹果IDFV) ，针对苹果设备时，该字段为必填项 */
    private String ifvMd5;
    /** 苹果 idfv	SHA1 (苹果 IDFV) ，针对苹果设备时，该字段为必填项 */
    private String ifvSha1;
    /** 设备编号	MD5( 设备编号 ) ，针对安卓设备时，该字段为必填项 */
    private String did;
    /** 设备编号	SHA1(设备编号 ) ，针对安卓设备时，该字段为必填项 */
    private String didMd5;
    /** 安卓广告编号	针对安卓设备时，该字段为必填项 */
    private String didSha1;
    /** 安卓广告编号	MD5(安卓广告编号) 针对安卓设备时，该字段为必填项 */
    private String dpId;
    /** 安卓广告编号	SHA1(安卓广告编号) 针对安卓设备时，该字段为必填项 */
    private String dpIdMd5;
    /** 设备标识	Android Q 系统无法再获取到IMEI 作为安卓设备唯一 标识，移动联盟推出 OAID 作为设备唯一标识。 OAID(Open Anonymous ID )是由中国信通院联合华为、小 米、OPPO、VIVO 共同推出的设备识别字段。即开放匿名 ID，只能用于广告场景(禁止使用在其他场景) */
    private String dpIdSha1;
    /** 安卓设备 imei, oaId 不能同时为空 */
    private String oaId;
    /** 设备标识 */
    private String oaIdMd5;
    /** 设备标识 */
    private String oaIdSha1;
    /** 苹果设备标识	Ios 操作系统即 14 版本之后，可能会存在获取不到 idfa 的情况。在苹果公布消息后，热云数据第一时间联合众多媒体和广告主共同寻求应对方法，多方合力达成共识的解决方案 CAID（China Anonymization ID：专为移动营销行业定制的匿名化标识方案）应运而生，以帮助广告主在全新生态下得出有效的洞察并作出正确的营销决策。苹果设备 idfa 和 caId 不能同时为空 */
    private String caId;
    /** 苹果设备标识 */
    private String caIdMd5;
    /** 苹果设备标识 */
    private String caIdSha1;
    /** Mac 地址	苹果，默认值" 02:00:00:00:00:00 "; 安卓务必要获取到,如获取不到，不建议发请求 */
    private String mac;
    /** Mac 地址	MD5( MAC 地址 ) */
    private String macMd5;
    /** MAC 地址	SHA1(MAC 地址) */
    private String macSha1;
    /** 运 营 商	移动 46000 , 46002 , 46007 联通 46001 , 46006 电信 46003 , 46005 铁通 46020 */
    private DongQiuDiCarrierEnum carrier;
    /** 网络类型	未知: 0 , 以太网: 1 , WIFI: 2 , 未知: 3，2G: 4，3G: 5，4G: 6，5G: 7 */
    private DongQiuDiConnectionTypeEnum connectionType;
    /** 设备卡串	标准的 IMSI 卡串信息，必须以 460 开头，总长度不超过 15 位 */
    private String ibis;
    /** 屏幕方向	0:竖屏 1:横屏 */
    private DongQiuDiOrientationTypeEnum orientation;
    /** 应用集合	本机上已经安装的应用包的集合 (包名) */
    private List<String> apps;
    /** 系统默认语言	默认值: zh-CN */
    private String language;
    /** 鸿蒙内核版本	如果是华为设备，则该字段为必传项 */
    private String hms;
    /** 应用市场版本	如果是华为设备，则该字段为必传项 */
    private String hag;
    /** 最近启动时间	该字段，IOS 为必传项，最近一次启动时间(秒) */
    private BigInteger startupTime;
    /** 设备名称密文	该字段，IOS 为必传项，设备名称，例如: "xxx 的 iphone" */
    private String name;
    /** 物理内存大小	该字段，IOS 为必传项，物理内存大小 byte */
    private BigInteger memory;
    /** 物理硬盘大小	该字段，IOS 为必传项，物理硬盘大小 byte */
    private BigInteger hardDisk;
    /** 最近升级时间	该字段，IOS 为必传项，系统最近更新时间(秒) */
    private BigInteger upgradeTime;
    /** 系统当前时区	该字段，IOS 为必传项，作系统当前时区 */
    private String timeZone;
    /** 处理器核数	该字段，IOS 为必传项，处理器核数，类似: 8 */
    private Integer cpuNumber;
    /** 处理器主频	该字段，IOS 为必传项，处理器主频，类似: 2.2 */
    private Float cpuFreq;
    /** IDFA 授权策略	该字段，IOS 为必传项，IDFA 授权策略。0:未确定，1:受限制，2:被拒绝，3:已授权 */
    private Integer idfaPolicy;
    /** 电池充电状态	该字段，IOS 为必传项，1:未知状态，2:不在充电，3:正在充电，4:满状态 */
    private Integer batteryStatus;
    /** 电池电量比例	该字段，IOS 为必传项，例如: 60 代表 60%，80 代表 80% */
    private Integer batteryPower;
}





























































