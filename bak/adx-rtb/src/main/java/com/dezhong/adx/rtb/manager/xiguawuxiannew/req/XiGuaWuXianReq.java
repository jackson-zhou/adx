package com.dezhong.adx.rtb.manager.xiguawuxiannew.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.*;

/**
 * @author zby  2023/2/1 10:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XiGuaWuXianReq extends BasicBidRequest {
    /**
     * 后台创建的应用id
     */
    private String appid;

    /**
     * 后台创建的应用id
     */
    private Integer tagid;

    /**
     * AES加密的设备信息如需
     * {
     *      'os':'android',
     *      'imei':'xxxx',
     *      'idfa':'xxxxx',
     *      'oaid':''xxxx,
     *      'androidid':''
     * }
     * 将设备信息编码为json字符串后使用AES加密后的值，秘钥从后台获取
     */
    private String info;


    /**
     * ios设备为idfa
     */
    private String idfa;


    /**
     * 	ios设备idfa 的md5加密
     */
    private String idfa_md5;


    /**
     * 	Ios 设备的应用开发商标识符， IOS 系统必填
     */
    private String idfv;


    /**
     * IOS 备的 openudid 值
     */
    private String openudid;


    /**
     * 	中国广告协会互联网广告标识（CAID)
     */
    private String caid;


    /**
     * Android设备为androidid
     */
    private String androidid;



    /**
     * Android设备为androidid的md5加密
     */
    private String androidid_md5;


    /**
     * android设备imei
     */
    private String imei;

    /**
     * android设备imei 的 md5加密
     */
    private String imei_md5;

    /**
     * android设备oaid，匿名设备标识符
     */
    private String oaid;


    /**
     * 	设备广告 id，当 os 类型为 Android 时，表示 Android Advertising ID ，当 os 类型为 IOS 时，表示阿里巴巴广告标识
     */
    private String aaid;

    /**
     * 包名：
     * iOS填写bundleID
     * Android填写包名
     * */
    private String bundle;

    /**
     * 	app版本号
     * */
    private String appv;


    /**
     * 用户ip
     * */
    private String ip;

    /**
     * 	Browser User Agent
     * */
    private String ua;


    /**
     * 华为安卓设备的 HMS Core的版本号，保留原始值。华为手机必填
     * */
    private String hms_ver;


    /**
     * 华为安卓设备的 AG（应用市场）的版本号，保留原始值。华为手机必填
     * */
    private String hwag_ver;

    /**
     * 位置信息，GPS 或者网络位置，经纬度逗号分隔（经度在 前，纬度在后），WGS-84 坐标系
     * */
    private String ll;

    /**
     * 经纬度精确度，单位：米。若当前获取的 ll（位置信息）为 小数点后 3 位/4 位小数，则填为 100 米/10 米，以此类推
     * */
    private String lla;

    /**
     * 	纬度
     * * */
    private String lat;

    /**
     * 	经度
     * * */
    private String lon;

    /**
     * 	坐标类型。
     * 0：未知；
     * 1= WGS84(全球卫星定位系统坐标系)；
     * 2= GCJ02（国家测绘局坐标系）；
     * 3= BD09（百度坐标系）；
     * * */
    private String gps_type;

    /**
     * 定位所用的 provider，n(network) 为网络定位，g(gps) 为 gps 定位,p(passive) 为其他 app 里面的定位信息，f(fused) 为系统返回的最佳定位
     * * */
    private String llp;

    /**
     * 获取位置信息的时间与发起广告请求的时间差，单位为分钟
     * * */
    private String llt;

    /**
     * 操作系统（ios/android）
     * * */
    private String os;


    /**
     * 	操作系统版本
     * * */
    private String osv;


    /**
     * 系统编译时间戳
     * 注： Android 资源请求， syscpmtime 信息为必填；
     * * */
    private Long syscpmtime;


    /**
     * 	IOS必填，系统开机时间戳
     * * */
    private Long startuptime;

    /**
     * 	IOS必填，系统版本更新时间戳
     * * */
    private Long mbtime;

    /**
     * 	设备的 cpu 核心数量
     * * */
    private Integer cpunum;


    /**
     * IOS必填，磁盘总空间，单位 Byte
     * * */
    private Long disktotal;

    /**
     * 	IOS必填，内存总空间，单位 Byte
     * * */
    private Long memtotal;


    /**
     * IOS必填，设备名称：；例如张三的iPhone
     * * */
    private String device_name;


    /**
     * 	mac地址
     * * */
    private String mac;
    /**
     * 	手机imsi
     * * */
    private String imsi;
    /**
     * 	手机设备例如：nokia，samsung
     * * */
    private String brand;

    /**
     * 操作系统硬件版本，例如 iPhone 中的 7S，默认值："unkown"
     * (安卓API等级) 例：28  ov预算必传
     * * */
    private String hwv;

    /**
     * 	系统设备序列号（获取不到需要报备）
     * * */
    private String serialno;

    /**
     * 	手机的ROM版本号（OV广告不能为空）
     * * */
    private String rom_version;


    /**
     * 	国家运营商编码
     * 46000、46002、46007 中国移动
     * 46001、46006 中国联通
     * 46003、46005、46011 中国电信
     * * */
    private String mccmnc;

    /**
     * 手机厂商，例如 Vivo
     * * */
    private String make;
    /**
     * 设备硬件型号，例如 iPhone
     * * */
    private String model;
    /**
     * 联网方式
     * unkown
     * ethernet
     * wifi
     * 2G
     * 3G
     * 4G
     * 5G
     * * */
    private String connectiontype;

    /**
     *运营商，例如：中国移动
     * * */
    private String carrier;


    /**
     *	wifi 名称ssid
     * * */
    private String wssid;


    /**
     *用户id
     * * */
    private String uid;


    /**
     *性别 M-男 F-女 O-未知
     * * */
    private String gender;


    /**
     *	屏幕宽：像素
     * * */
    private String width;

    /**
     *	屏幕高：像素
     * * */
    private String height;


    /**
     *	屏幕方向
     * 1竖屏
     * 2横屏
     * * */
    private String screentype;


    /**
     *	像素密度，表示每英寸的像素数。eg:401
     * * */
    private Integer ppi;


    /**
     *	屏幕密度指数例如120，160，240
     * * */
    private Integer dpi;

    /**
     *	屏幕像素密度例如1.5 ， 1.0
     * * */
    private String dip;

    /**
     * 是否支持deeplink
     * 0不支持 1支持
     * * */
    private Integer dplink;


    /**
     * 系统启动标识。建议获取，影响填充，获取示例参见下文
     * * */
    private String bootmark;


    /**
     * 	系统更新标识。建议获取，影响填充，获取示例参见下文
     * * */
    private String upgrademark;

    /**
     * 应用商店版本号(huawei、oppo、vivo 必传)
     * 样例:oppo:5500,vivo:10700 手机自带的应用商店的版本（OV广告不能为空）
     * * */
    private String appstore_version;

    /**
     * 应用商店版本号编码(huawei、oppo、vivo 必传)
     * * */
    private String appstore_version_code;

    /**
     * 	系统UI版本，保留原始值。如小米设备的 MIUI的版本号，华为、OV、魅族等设备版本号
     * * */
    private String sys_ui_ver;

    /**
     * 	交易id。竞价广告时必须
     * * */
    private String bidid;
}
