package com.dezhong.adx.rtb.manager.tianzao.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Builder
@Data
public class TianZaoDeviceReqBean {
    /*	Required	设 备 id, android 为androidId;ios 系统为 idfa */
    private String deviceId;
    /*	Required	设备 IMEI，若 IOS 设备拿不到则填空 */
    private String imei;
    /*	Optional	设备 IMEI 的 MD5 值，仅当安卓设备无法 供设备 IMEI，只能提供 IMEI_MD5 值时需传，其余情况不需填写 */
    private String imeiMd5;
    /*	Required	oaid 的明文，支持获取oaid 的Android 设备必传 */
    private String oaid;
    /*	Optional	IOS 软件生成替代 UDID 的标识 */
    private String openUdid;
    /*	Required	无线网 SSID 名称 */
    private String ssid;
    /*	Required	WIFI 路由器 MAC 地址 */
    private String wifiMac;
    /*	Optional	手机名称 */
    private String phoneName;
    /*	Optional	打开手机到请求广告的时间长度 */
    private String powerOnTime;
    /*	Required	设备 mac 地址 */
    private String mac;
    /*	Required	IMSI(SIM 卡串号)，获取不到完整的值，请获取前五位，imsi前五位是 mcc + mnc 不需要权限获取 */
    private String imsi;
    /*	Required	设备类型型 Unknown=0;Phone/手机=1;Tablet/平板=2;TV/智能电视=3 */
    private Integer deviceType;
    /*	Required	Android;IOS */
    private String os;
    /*	Required	操作系统版本，需与UA中的系统版本号一致。如: 8.0.0 */
    private String osVersion;
    /*	Required	设备厂商，如 Apple, */
    private String vendor;
    /*	Required	设备型号, ios为: Hardware(硬件字符串 如: iPhone11,8) */
    private String model;
    /*	Required	设备设置的语言:中文、英文、其他 */
    private String language;
    /*	Required	设备的网络类型:Unknown=0;Wifi=1;2G=2;3G=3;4G=4,5G=5 */
    private Integer connType;
    /*	Required	运营商:(不要传其他值，影响填充)CHINA_MOBILE=1;CHINA_TE LECOM=2;CHINA_UNICOM=3; */
    private Integer operatorType;
    /*	Required	设备屏宽 */
    private Integer screenWidth;
    /*	Required	设备屏高 */
    private Integer screenHeight;
    /*	Optional	未知=0;竖屏=1;横屏=2 */
    private Integer orientation;
    /*	Optional	用户设备屏幕密度，参考取值 2.5 */
    private Float dpi;
    /*	Required	手机 ROM 版本 */
    private String romVersion;
    /*	Required	系统编译时间:时间戳（系统更新时间） */
    private String sysComplingTime;
    /*	Required	设备最近一次开机时间，IOS操作系统必传;秒级时间戳「我们没有」 */
    private Integer bootTimeSec;
    /*	Required	系统最近一次更新时间，IOS操作系统必传;秒级时间戳「我们没有」 */
    private Integer osUpdateTimeSec;
    /*	Required	手机容量大小，单位:GB 示例:16 . IOS 操作系统必传 */
    private Integer diskSize;
    /*	Required	电池充电状态，IOS操作系统必传0 未知 1 不充电 2 充电 3 满电「我们没有」 */
    private Integer batteryStatus;
    /*	Required	电池电量百分比，IOS 操作系统必传例如:60 「我们没有」*/
    private Integer batteryPower;
    /*	Required	手机运行内存大小，单位 GB; IOS操作系统必传例如:8 */
    private Integer memorySize;
    /*	Required	手机 CPU 个数，IOS 操作系统必传例如:4 */
    private Integer cpuNumber;
    /*	Required	手机 CPU频率，单位:GHzIOS操作系统必传例如:2.2 「我们没有」*/
    private Float cpuFrequency;
    /*	Required	设备型号码，IOS 操作系统必传例如:D22AP 「我们没有」*/
    private String modelCode;
    /*	Required	当前设备时区，IOS操作系统必传例如:28800 「我们没有」*/
    private String timeZone;
    /*	Required	是否允许获取 IDFA，IOS 操作系统必传 0:未确定，开发者尚未请求用户许可;
    1:受限制，用户可以退出 IDFA 在设备级别的所有应用程序;
    2:被拒绝，用户选择退出IDFA;
    3:授权，可以继续获取IDFA */
    private Integer lmt;
    /*	Required	定位精准度，IOS 操作系统必传0:定位精准，可以获取到小数点 4位及以上;1:定位不准确 「我们没有」*/
    private Integer laccu;
    /*	Required	ios14 替 代 idfa */
    private String caid;
    /*	Optional	系统启动标识，请参考附录例如:iOS: 1623815045.970028Android: ec7f4f33-411a-47bc- 8067-744a4e7e0723 */
    private String bootMark;
    /*	Optional	系统更新标识，请参考附录例如:iOS: 1581141691.570419583Android: 1004697.709999999 */
    private String updateMark;
    /*	Optional	手机应用商店版本(推荐) */
    private String appStoreVersion;
    /*	Optional	华为安卓设备的 HMS Core 的版本号 */
    private String hmsVersion;
    /*	Required	屏幕像素密度，每英寸物理像素点数量。例如：一块横向 720 个像素，纵向 1280 个像素，对角线长度 5.0 英寸的屏幕，可以计算 ppi = sqrt(1280^2+720^2)/5.0 = 293.72，取 293*/
    private Integer ppi;
    /*	Required	屏幕尺寸 例:4.7 , 5.5 单位:英寸 「我们没有」*/
    private Float screenSize;
    /*	Required	苹果idfv，针对苹果设备时，该字段为必填项 */
    private String idfv;
    /*	Required	苹果idfv的md5值，针对苹果设备时，该字段为必填项 */
    private String idfvMd5;
    /*	Required	移动国家代码（中国的为460） */
    private String mcc;
    /*	Required	移动网络号码（中国移动为00，中国联通为01）「我们没有」 */
    private String mnc;
}
