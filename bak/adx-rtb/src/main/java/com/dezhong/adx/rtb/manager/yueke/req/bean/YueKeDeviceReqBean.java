package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeDeviceReqBean {
    /* Y    用户代理         移动设备的 WebView User- Agent，务必是合理有效的*/
    private String ua;
    /* Y    定位信息         该字段务必填写，目前我们仅接受 中国在内的地区   */
    private YueKeGeoReqBean geo;
    /* Y    Ipv4 地址        设备的公网 IPV4 地址，该地址务必是移动客户端的网络地址 */
    private String ip;
    /* N    Ipv6 地址        设备的公网 IPV6 地址，该地址务必是移动客户端的网络地址 */
    private String ipv6;
    /* Y    设备类型         pc:2, tv:3, 手机:4, 平板:5, 机顶盒:7, 未知:0    */
    private Integer devicetype;
    /* Y    生产厂商         例如:HUAWEI       */
    private String make;
    /* Y    设备型号         设备 machine 信息，例如:iPhone10,3 */
    private String model;
    /* Y    操作系统         苹果设备:“ios” 安卓设备:"android"  */
    private String os;
    /* Y    系统版本         例如: 1.0.0. 1.0.1*/
    private String osv;
    /* N    硬件版本                           */
    private String hwv;
    /* Y    设备屏幕高度     单位:像素 px， 例如: 1920 * 1080   */
    private Integer h;
    /* Y    设备屏幕宽度     单位:像素 px， 例如: 1920 * 1080   */
    private Integer w;
    /* Y    屏幕逻辑分辨率宽 例如:320*480 详见 */
    private Integer sw;
    /* Y    屏幕逻辑分辨率高 例如:320*480 详见 */
    private Integer sh;
    /* Y    像素密度         移动设备屏幕像素密度, 每英寸屏幕上显示的像素数量*/
    private Integer ppi;
    /* Y 屏幕像素密度 移动设备屏幕物理像素密度，常见的取值 1.5，1.0 */
    private Integer dpi;
    /* Y 广协 caid 苹果设备 caid 与 ifa 必须存在其一    */
    private String caid;
    /* Y 广协 caid 版本 中国广告协会 caid 算法版本   */
    private String caidVer;
    /* Y 苹果 idfa 苹果设备 caid 与 ifa 必须存在其一     */
    private String ifa;
    /* Y 苹果 idfa MD5(idfa)，针对苹果设备无法传递明文时必填 */
    private String ifamd5;
    /* N 苹果 idfv 苹果 idfv     */
    private String ifv;
    /* N 苹果 idfv MD5(idfv)  */
    private String ifvmd5;
    /* N 苹果 udid 苹果 openUdid*/
    private String udid;
    /* N 苹果 udid MD5(udid) */
    private String udidmd5;
    /* Y 设备 imei 安卓设备 did 与 oaId 必须存在其一     */
    private String did;
    /* Y 设备 imei MD5( imei ) ，针对安卓设备无法传递明文时必填 */
    private String didmd5;
    /* Y AndroidId AndroidId 针对安卓设备必填    */
    private String dpid;
    /* Y AndroidId MD5(AndroidId ) 针对安卓设备无法传递明文时必填 */
    private String dpidmd5;
    /* Y 安卓 oaid 安卓设备 did 与 oaid 必须存在其一    */
    private String oaid;
    /* Y Mac 地址 苹果默认:" 02:00:00:00:00:00 "; 安卓必填 */
    private String mac;
    /* Y Mac 地址 MD5( Mac ) 安卓必填          */
    private String macmd5;
    /* Y 运 营 商 移动:46000 , 46002 , 46007 联通:46001 , 46006 电信:46003 , 46005 铁通:46020 */
    private String carrier;
    /* Y 网络类型 未知: 0 , 以太网: 1 , WIFI: 2 ， 2G: 4，3G: 5，4G: 6，5G: 7 */
    private Integer connectiontype;
    /* N 设备卡串 IMSI 卡串信息，必须以 460 开头，总长度不超过 15 位 */
    private String imsi;
    /* Y 屏幕方向 0:竖屏 1:横屏            */
    private Integer orientation;
    /* N 应用集合 本机上已经安装的应用包的集合 (包名) */
    private List<String> apps;
    /* N 应用商店版本 Huawei、oppo、vivo 必传*/
    private String appstore;
    /* N 华为鸿蒙版本 Huawei HMS Core 版本号      */
    private String hms;
    /* N 设备开机时间 (IOS 必填) 单位秒 例如:1595643553 */
    private String startupTime;
    /* N 系统更新时间 (IOS 必填) 单位秒 例如:1595214620.383940，参考代码 */
    private String updateTime;
    /* N 国家代码 (IOS 必填) 国家代码 例如:CN ，参考代码 */
    private String country;
    /* N 系统默认语言 (IOS 必填) 默认:“zh-Hans-CN” ，参考代码 */
    private String language;
    /* N    设备时区       (IOS 必填) 例如:28800   */
    private String timeZone;
    /*  N    设备内存大小   (IOS 必填) 单位 KB ，参考代码        */
    private Integer memorySize;
    /*  N    设备硬盘大小   (IOS 必填) 单位 KB ，参考代码        */
    private Integer diskSize;
    /* N    设备名称的 MD5 (IOS 必填) ，参考代码   */
    private String phoneNameMd5;
    /*  N    idfa 授权状态  (IOS 必填) 0:未确定，1:受限制，2:被拒绝，3:已授权     */
    private Integer idfaPolicy;
    /* Y    系统启动标识   系统启动标识，原值传输，参考代码 iOS:1623815045.970028， Android:ec7f4f33-411a-47bc-8067-744a 4e7e072 */
    private String boot_mark;
    /* Y    系统更新标识   系统更新标识，原值传输，参考代码 iOS:1581141691.570419583 Android:1004697.70999999 */
    private String update_mark;
}
