package com.dezhong.adx.rtb.manager.yiguang.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yiguang.req.bean.YiGuangDeviceReq;
import com.dezhong.adx.rtb.manager.yiguang.req.bean.YiGuangExtReq;
import lombok.*;

/**
 * @author by szl on 2023/10/10 18:03.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiGuangReq extends BasicBidRequest {
    /**
     * 接⼝版本号,⽬前为 2.0
     */
    private String version;
    /**
     * 请求的 unix 时间戳,精确到毫秒(13 位), 服务器端会使⽤time 作 tonken 校验**(与媒体⽣成 token 的时间数值相同)**
     */
    private String time;
    /**
     * 流量校验码 见 1.1.4 流量 token 生成规则
     */
    private String token;
    /**
     * 此次请求的 id,使⽤uuid 格式, 见附录
     */
    private String reqid;
    /**
     * https 媒体必填 支持是否返回 https 物料 1:支持 http	2： https
     * 默认 1
     */
    private Integer protocol_type;
    /**
     * APP 的 id(媒体管理系统中，创建好媒体后，会⾃动⽣成 APP id)
     */
    private String appid;
    /**
     * APP 的Name
     */
    private String appname;
    /**
     * APP 的版本号，如 2.3.1
     */
    private String appver;
    /**
     * 是否支持 deepLink 0：不支持，1：支持
     */
    private Integer deeplink_mode;
    /**
     * APP 的包名,	iOS 和安卓设备必传
     */
    private String bundle;
    /**
     * 竞价底价，单位:分，默认币种 CNY，默认：0
     */
    private Long bidPrice;
    /**
     * ⼴告位的 id(媒体管理系统中，创建好⼴告位后，会⾃动⽣成
     * ⼴告
     */
    private String adspotid;
    /**
     * 设备 IP 地址，⼀般为 ipv4 地址，ip 和 ipv6 两个字段必填⼀
     * 个
     */
    private String ip;
    /**
     * 设备的ipv6 地址，ip 和 ipv6 两个字段必填⼀个
     */
    private String ipv6;
    /**
     * user agent 信息 参考附录
     */
    private String ua;
    /**
     * 设备制造商
     */
    private String make;
    /**
     * 设备机型
     */
    private String model;
    /**
     * 设备品牌
     */
    private String brand;
    /**
     * 操作系统类型,0:未识别, 1:ios, 2:android, 3:windows
     */
    private Integer os;
    /**
     * 操作系统版本号,取前两位(安卓)或者三位(ios)数字表示。
     * 如:8.1/12.1.1
     */
    private String osv;
    /**
     * 运营商信息, 使⽤标准 MCC/MNC 码。国内运营商示例编码请参考附录
     */
    private String carrier;
    /**
     * ⽹络连接类型, 0:未识别, 1:WIFI, 2: 2G, 3: 3G, 4:4G, 5: 5G,
     * 6:以太⽹, 7:蜂窝-未识别.
     */
    private Integer network;
    /**
     * 设备屏幕宽度,物理像素
     */
    private Integer sw;
    /**
     * 设备屏幕高度,物理像素
     */
    private Integer sh;
    /**
     * 设备屏幕密度,物理像素,屏幕每英寸像素数目 eg:300、256, 480
     */
    private Integer ppi;
    /**
     * 屏幕像素密度 此数据影响广告返回的清晰度，eg:150、440
     */
    private Integer dpi;
    /**
     * 设备屏幕密度 Android 参 考 DisplayMetrics.density
     * iOS 参考 UIScreen.scale;
     */
    private Float density;
    /**
     * 匿名设备标识符(只适⽤于 android，ios 设备不需要填写)，安
     * 卓 10.0 以上版本会有该字段，必须填写。
     */
    private String oaid;
    /**
     * imei(只适⽤于 android，必须填写，ios 设备不需要填写)，由
     * 15-17 位数字组成。注：安卓 10.0 版本以上没有该字段，不需要传。
     */
    private String imei;
    /**
     * imei 的 MD5 值，只适⽤于 android，如果获取不到请不填，
     * 安卓 10.0 版本以上没有该字段，不需要传。
     */
    private String imei_md5;
    /**
     * mac 地址(只适⽤于 android)。注：安卓 10.0 版本以上没有该
     * 字段，不需要传。
     */
    private String mac;
    /**
     * androidid(只适⽤于 android，ios 设备不需要填写)。
     */
    private String androidid;
    /**
     * androidid 的MD5 值，只适⽤于 android，如果获取不到请不填
     */
    private String androidid_md5;
    /**
     * 国际移动客户识别码(只适⽤于 android)。注：安卓 10.0 版本以上
     */
    private String imsi;
    /**
     * idfa(只适⽤于 ios，android 设备不需要填写)。
     */
    private String idfa;
    /**
     * idfa 的MD5 值，只适⽤于ios，如果获取不到请不填
     */
    private String idfa_md5;
    /**
     * idfv(只适⽤于ios，android 设备不需要填写)
     */
    private String idfv;
    /**
     * idfv 的MD5 值，只适⽤于ios，如果获取不到请不填
     */
    private String idfv_md5;
    /**
     * 屏幕方向 0：未知，1：竖屏 2：横屏
     */
    private Integer orientation;
    /**
     * 请求⼴告的数量，默认是 1
     */
    private Integer impsize;
    /**
     * 纬度
     */
    private Float lat;
    /**
     * 经度
     */
    private Float lon;
    /**
     * 设备类型, 0:未识别,1:⼿机,2:平板,3:机顶盒
     */
    private Integer devicetype;
    /**
     * 个性化⼴告开关 0: (默认)允许 1: 禁⽌
     */
    private Integer donottrack;
    /**
     * 视频最⼤时长
     */
    private Integer max_duration;
    /**
     * 设备唯⼀标识
     */
    private String unique_id;
    /**
     * app_store_ver
     */
    private String app_store_ver;
    /**
     * 设备参数(iOS 14 及以上 设备必填)
     */
    private YiGuangDeviceReq device;
    /**
     * 附加字段, 媒体可以根据需求进⾏扩展
     */
    private YiGuangExtReq ext;
}
