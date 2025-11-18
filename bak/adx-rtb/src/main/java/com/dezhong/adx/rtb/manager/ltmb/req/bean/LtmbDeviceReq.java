package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/4/2 10:54.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbDeviceReq {
private String mac;
private String mac_md5;
    /**
     * Android 设备的 android id
     */
    private String android_id;
    /**
     * Android 设备的 android id 的 md5
     */
    private String androidId_md5;
private String oaid;
private String oaid_md5;
private String imsi;
    /**
     * 苹果 idfa，苹果设备必填
     */
    private String idfa;
private String idfa_md5;
    /**
     * 苹果 openudid,苹果设备必填
     */
    private String openudid;
    /**
     * 苹果设备 idfv
     */
    private String idfv;
private String imei;
private String imei_md5;
    /**
     * 广告协会生成的 CAID,iOS14 后选择填入
     */
    private String caid;
    /**
     * 阿里生成的 AAID,iOS14 后选择填入
     */
    private String aaid;
    /**
     * 0：未知， 1：竖屏，2：横屏
     */
    private Integer screen_orientation;
    /**
     * 设备屏幕密度， 如： 2.0
     */
    private Double screen_density;
    /**
     * 表示屏幕的物理高度，以像素为单位
     */
    private Integer screenHeight;
    /**
     * 表示屏幕的物理宽度，以像素为单位
     */
    private Integer screenWidth;
    /**
     * 应用商城版本
     */
    private String appstoreVersion;
    /**
     * 操作系统类型	1-Unknown  2 -Android 3-IOS
     */
    private Integer ost;
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 设备类型， 取值范围：0:Unknown，1: 移动端， 2: PC，3: 互联网电视， 4: 其他
     */
    private Integer device_type;
    /**
     * user_agent
     */
    private String user_agent;
    /**
     * 表示以像素每英寸表示的屏幕尺寸
     */
    private Integer ppi;
    /**
     * 设备制造商
     */
    private String make;
    /**
     * 设备硬件型号， 例如 iPhone
     */
    private String model;
    /**
     * 手机品牌， 例如：X80
     */
    private String brand;
    /**
     * 华为生成的匿名设备标识符 Open Advertising ID。华为手机是由 HMS 生成的可变设备标识， 用户可重置，例如
     * 2bbfb5ff-fafa-e806-f9ef-65f7e9cf0d3f
     */
    private String hwoaid;
    /**
     * 负责的跟踪标识：0：用户不允许跟踪。1：用户允许跟踪。注： hwoaid 与该参数成对
     * 🎧现。采集到 OAID，传值 1 ，采集不到，无需传值。
     */
    private String hwisTrackingEnabled;
    /**
     * 华为设备的 HMS Core 版本号， 实现被推广应用的静默安装依赖 HMS Core 能力。华为设备必填。 hwverCodeOfHms >=
     * 50200100
     */
    private String hwverCodeOfHms;
    /**
     * 客户端的时间。格式为 yyyyMM-dd HH:mm:ss.SSSZ{+|-}HhMm 格式的字符
     * 串， 例如 2018-11-02 16:34:07.981+1300。
     * 其中： {+|-}HhMm，表示本地时间
     * yyyy-MM-dd HH:mm:ss.SSSZ 相对于 UTC时间的偏移。{+|-}为偏移方向， 表示本地时间相对 UTC 时间的偏移方向。如果本地时间快于 UTC 时间， 则用‘+’；否则用‘-’。 Hh 表示偏移时间中的小时部分，由两位十进制数组成，范围从 00 到 14。Mm 表示偏移时间中的分钟部 分，由两位十进制数组成，范围从 00 到 59。如果是夏令时期间，需要将夏令时的偏移也算上。
     */
    private String hwclientTime;
    /**
     * 华为应用市场的版本号， 与下载类广告的转化路径有关。华为设备必填。 hwverCodeOfAG >= 110002000 填写可增加华为预算的填充
     */
    private String hwverCodeOfAG;
    /**
     * 安卓手机rom版本号，非必填，vivo或oppo预算时需要
     */
    private String romversion;
    /**
     * 开机时长，非必填。vivo 或oppo 预算时需要
     */
    private String elapsetime;
    /**
     * 安卓手机 rom 编译时间， 非必填
     */
    private String syscompilingtime;
    /**
     * 电商预算新增， 增加此参数可获得更高的填充和单价
     */
    private String boot_mark;
    /**
     * 电商预算新增， 增加此参数可获得更高的填充和单价；
     */
    private String update_mark;
    /**
     * 系统启动标识， 影响阿里系的广告推荐传，否则无法填充。例如： iOS： 1623815045.970028;安卓：
     * xsdsld-411a-47bc -sdds-744a4e7e0723
     */
    private String startup_time;
    /**
     * 系统版本更新时间， 影响阿里系的广告推荐传， 否则无
     * 法填充.例如： iOS： 1581141691.570419583；安卓：
     * 1004697.709999999
     */
    private String mb_time;
    /**
     * 系统总内存空间，单位：字节，如
     * “ 17179869184 ” ，仅 ios 需要回传，安卓可不填
     * 写该字段
     */
    private Integer mem_total;
    /**
     * 磁盘总空间，单位：字节，如 “250685575168 ” ，仅 ios 需要回传，安卓可不填
     * 写该字段
     */
    private Integer disk_total;
    /**
     * local 地区，如“CN ”， ios 需要回传，安卓建议填
     * 写该字段
     */
    private String country_code;
    /**
     * local 时区，如"28800"， ios 需要回传，安卓建议
     * 填写该字段
     */
    private String local_tz_name;
    /**
     * 设备设置的语言： 如"zh -Hans-CN" ， ios
     * 需要
     * 回传，安卓建议填写该字段
     */
    private String language;
    /**
     * 设备名称(X 的 iphone )
     */
    private String phone_name;
    /**
     * CPU 数目， 如 4，仅 ios 需要回传，安卓可不填
     * 写该字段
     */
    private String cpu_num;
    /**
     * 安卓系统版本系统级别
     */
    private Integer osl;
    /**
     * 拼多多的 PAID，如媒体支持可直接传入
     */
    private String paid;
}
