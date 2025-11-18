package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2022/11/22 16:44.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiDeviceReq {
    /**
     * 操作系统，只支持 android 和 ios，大小写都
     * 可以
     */
    private String os;
    /**
     *操作系统版本
     */
    private String osv;
    /**
     *设备的 IMEI
     */
    private String did;
    /**
     *md5（32 位大写）后的 IMEI
     */
    private String didmd5;
    /**
     * md5（32 位大写）后的 IMEI
     */
    private String oid;
    /**
     * iOS设备的IDFA
     */
    private String ifa;
    /**
     * md5（32 位大写）后的IDFA，对于 ios的 ifa 和 ifamd5 至少有一个必填，可同时存在
     */
    private String ifamd5;
    /**
     * android设备的oaid的md5值
     */
    private String oidmd5;
    /**
     * 广告协会生成的CAID,iOS14后选择填入
     */
    private String caid;
    /**
     * 阿里生成的AAID,iOS14后选择填入
     */
    private String aaid;
    /**
     * Android设备的android id
     */
    private String androidid;
    /**
     * Android设备的android id的md5
     */
    private String androididmd5;
    /**
     * iOS 设备唯一标志码，idfa关闭时使用
     */
    private String openudid;
    /**
     * 表示设备 mac 地址
     */
    private String mac;
    /**
     * 表示设备 mac 地址，使用 md5 哈希算法加密
     */
    private String macidmd5;
    /**
     * 设备 ip 地址，客户端的公网IP。如媒体是客户端直接发起请求，可提前告知我方，由我方获
     * 取公网IP。
     */
    private String ip;
    /**
     * 设备 ipv6 地址
     */
    private String ipv6;
    /**
     * user agent。此字段需要客户端生成，切记Android不要生成为“Dalvik/2.1.0 (Linux; U; Android 9; V1938CT Build/PPR1.180610.011)”样式。正确样式为： “Mozilla/5.0 (Linux; Android 9; V1938CT Build/PPR1.180610.011; wv)
     * AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/68.0.3440.91 Mobile
     * Safari/537.36”。
     */
    private String ua;
    /**
     * 设备连接类型，取值范围：
     *
     * 0:Unknown,	1: Ethernet,	2: WiFi, 3: Cellular Network -Unknown, 4: 2G, 5: 3G,
     * 6: 4G，7:5G
     */
    private Integer connectiontype;
    /**
     * 设备类型，取值范围： 0:Unknown；
     * 1: 移动端；
     *
     * 2: PC
     *
     * 3: 互联网电视
     *
     * 4: Phone 5：Tablet
     * 6：Connected Device
     *
     * 7：Set Top Box
     */
    private Integer devicetype;
    /**
     * 设备制造商，Apple
     */
    private String make;
    /**
     * 设备硬件型号，例如 iPhone
     */
    private String model;
    /**
     * 手机品牌，例如：“MI4”
     */
    private String brand;
    /**
     * 设备硬件版本
     */
    private String hwv;
    /**
     * 运营商名称，取值 mobile:中国移动， unicom:
     * 联通， telecom：电信
     */
    private String carrier;
    /**
     * 浏览器支持的flash版本号
     */
    private String flashver;
    /**
     * 表示浏览器语言，使用 ISO-639-1-alpha-2
     */
    private String language;
    /**
     * 表示屏幕的物理高度，以像素为单位
     */
    private Integer screenheight;
    /**
     * 表示屏幕的物理宽度，以像素为单位
     */
    private Integer screenwidth;
    /**
     * 表示屏幕的横屏竖屏，1横屏 2竖屏
     */
    private Integer orientation;
    /**
     * 表示以像素每英寸表示的屏幕尺寸
     */
    private Integer ppi;
    /**
     * 表示像素密度
     */
    private Integer dpi;
    /**
     * Geo 对象，表示用户或用户设备当前地理位置信息
     */
    private HongTuiDongLiGeoReq geo;
    /**
     * 表示扩展信息
     */
    private HongTuDongLiExtReq ext;
    /**
     * 安卓手机rom版本号，非必填，vivo或oppo预
     * 算时需要
     */
    private String romversion;
    /**
     * 安卓手机rom编译时间，非必填。vivo或oppo
     * 预算时需要
     */
    private String syscompilingtime;
    /**
     * 系统更新时长，获取见下文
     */
    private String update_time;
    /**
     * 设备初始化时间，获取见下文
     */
    private String birth_time;
    /**
     * 开机时长，非必填。vivo或oppo预算时需要
     */
    private Long elapsetime;
    /**
     * 华为AG版本号，填写可增加华为预算的填充
     */
    private String ag;
    /**
     * 华为应用时长的版本号，填写可增加华为预算
     * 的填充
     */
    private String hms;
    /**
     * 电商预算新增，增加此参数可获得更高的填充
     * 和单价；获取方法如下
     */
    private String boot_mark;
    /**
     * 电商预算新增，增加此参数可获得更高的填充
     * 和单价；获取方法如下
     */
    private String update_mark;
}
