package com.dezhong.adx.rtb.manager.jugao.req;


import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JuGaoReq extends BasicBidRequest {

    // @formatter:off
    /**
     * 广告位唯一ID	例如：8830e74ad3cc4450，由聚告媒介人员提供
     */
    private String adid;
    /**
     * 广告位底价 竞价模式必传，单位(分/CPM)，例如：100
     */
    private Integer min_cpm_price;
    /**
     * 广告类型	1：横幅广告2：开屏广告3：原生信息流广告4：插屏广告5：激励视频6：原生视频
     */
    private Integer adtype;
    /**
     * 广告位宽度
     */
    private Integer width;
    /**
     * 广告位高度
     */
    private Integer height;
    /**
     * 应用程序主包名	对于 Android 是应用的 PackageName，对于 iOS 是 Bundle Identifier
     */
    private String pkgname;
    /**
     * 应用程序名称app 名称，需要 UrlEncode 处理
     */
    private String appname;
    /**
     * 系统webview的User-Agent	需要 UrlEncode 处理
     */
    private String ua;
    /**
     * 设备系统类型	0：Android 1：Ios2：Windows Phone3：Others
     */
    private Integer os;
    /**
     * 操作系统版本号
     */
    private String osv;
    /**
     * APP 版本号， Android 需要获取versionName， 而不是versionCode
     */
    private String appv;
    /**
     * 网络运营商类型 1：中国移动 2：中国联通 3：中国电信 4：其他
     */
    private Integer carrier;
    /**
     * 网络连接类型	0：5g 1：2g 2：3g 3：4g 4：wifi 5：other
     */
    private Integer conn;
    /**
     * 请求设备的公网 出口IPv4 地址
     */
    private String ip;
    /**
     * 手机设备厂商
     */
    private String brand;
    /**
     * 手机设备型号
     */
    private String model;
    /**
     * 设备唯一标识 对于 IOS 设备，该值为 idfa,对于 Android 设备，该值为 imei，纯数字
     */
    private String uuid;
    /**
     * Android Id 安卓设备必填
     */
    private String anid;
    /**
     * Android 系统10 以上版本必传
     */
    private String oaid;
    /**
     * mac 地址，安卓设备必填
     */
    private String mac;
    /**
     * IDFV，iOS 设备推荐填写
     */
    private String idfv;
    /**
     * OpenUDID， iOS 推荐填写
     */
    private String openudid;
    /**
     * 设备唯一标识的MD5 值，对于安卓设备是IMEI 的MD5 值，对于iOS 是 IDFA 的MD5 值
     */
    private String uuidmd5;
    /**
     * MAC 网卡地址的MD5 值
     */
    private String macmd5;
    /**
     * Android ID 的MD5 值，仅限安卓
     */
    private String anidmd5;
    /**
     * 国际移动用户识别码
     */
    private String imsi;
    /**
     * 是否是https 流量	0：http 1：https 不传默认 http 流量
     */
    private Integer secure;
    /**
     * 是否支持deeplink	0：不支持； 1：支持；不填默认不支持
     */
    private Integer isdeeplink;
    /**
     * 经度
     */
    private Double lon;
    /**
     * 纬度
     */
    private Double lat;
    /**
     * 设备物理屏幕宽度
     */
    private Integer pw;
    /**
     * 设备物理屏幕高度
     */
    private Integer ph;
    /**
     * 用户性别	501：男 502：女 500：未知
     */
    private Integer gender;
    /**
     * 用户年龄	601：0-20 岁 602：21-25 岁 603：26-30 岁 604：31-35 岁 605：36-40 岁 606：40-99 岁 600：未知
     */
    private Integer age;
    /**
     * 用户兴趣	详见附录，传二级 ID，多个兴趣中间以逗号“，”分隔
     */
    private String interests;
    /**
     * 设备屏幕密度， 如果无法获取，请统一 1 写.0
     */
    private Double density;
    /**
     * 设备屏幕方向	0：未知； 1：竖屏； 2：横屏
     */
    private Integer orientation;
    /**
     * 设备类型	0：未知；1：移动手机；2：平板电脑；
     */
    private Integer devicetype;
    /**
     * 是否支持universallink	0：不支持；1：支持； 不填默认不支持
     */
    private Integer isul;
    /**
     * wifi 路由器 mac 地址
     */
    private String wifimac;
    /**
     * ⽆线⽹ssid 名称
     */
    private String ssid;
    /**
     * 手机rom 的版本号
     */
    private String romversion;
    /**
     * 系统编译时间  时间戳(毫秒值)
     */
    private String syscompilingtime;
    /**
     * 设备的名称 (*的iPhone)(ios 建
     * 议传)
     */
    private String sys_name;
    /**
     * 设备操作系统时
     * 区(ios 建议传)
     */
    private String sys_time_zone;
    /**
     * 设备开机时间
     * (秒)(ios 建议传)
     */
    private String sys_boot_time;
    /**
     * 设备距离上次更新时间(秒)(ios
     * 建议传)
     */
    private String sys_update_time;
    /**
     * 设备运行内存，
     * 单位： GB(ios建议传)
     */
    private Integer sys_memory_size;
    /**
     * 设备存储空间， 单位： GB(ios
     * 建议传)
     */
    private Integer sys_disk_size;
    /**
     * 设备cpu 核数
     * (ios 建议传)
     */
    private Integer sys_cpu_num;
    /**
     * 设备cpu 频率， 单位： GHz(ios
     * 建议传)
     */
    private Float sys_cpu_freq;
    /**
     * 设备idfa 授权策略状态(ios 建议
     * 传)
     */
    private Integer sys_idfa_policy;
    /**
     * 设备当前充电状
     * 态(ios 建议传)
     */
    private Integer sys_battery_status;
    /**
     * 设备当前充电状
     * 态(ios 建议传)
     */
    private Integer sys_battery_power;
    /**
     * 定位精准度(ios
     * 建议传)
     */
    private Integer laccu;
    /**
     * 设备型号码(ios
     * 建议传)
     */
    private String model_code;
    /**
     * 系统启动标识
     */
    private String boot_mark;
    /**
     * 系统更新标识
     */
    private String update_mark;
    /**
     * 中国广告协会互
     * 联网广告标识
     */
    private String caid;
    /**
     * CAID 生成算法
     * 的版本
     */
    private String caid_v;
    /**
     * 华为安卓设备的HMS Core 的版本号，保留原始
     * 值（华为必传）
     */
    private String hms_ver;
    /**
     * 应用商店版本号(huawei、oppo、
     * vivo 必传)
     */
    private String appstore_version;
    /**
     * 设备 machine
     * 值，系统型号
     * (iOS 为必传项) 示例：iPhone11,4
     */
    private String hardwareMachine;
    /**
     * 开机时长时间
     * (毫秒)
     */
    private String elapseTime;
    /**
     * 移动设备序列号
     */
    private String serialno;
    /**
     * 拼多多广告 id
     * （拼多多广告必
     * 传）
     */
    private String paid;
    /**
     * 已安装列表 示例：1002,1003,1004(以逗号分割)
     */
    private String pkg_list;
    /**
     * 人群标签 示例：1002,1003,1004(以逗号分割)
     */
    private String user_tags;
    // @formatter:on


}
