package com.dezhong.adx.rtb.bean.bid;

import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.annotation.EnumCheck;
import com.dezhong.adx.rtb.constant.enums.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * 设备属性
 *
 * @author by cjf on 2020/3/23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    // @formatter:off
    /** 浏览器User-Agent字符串 */
    @NotEmpty(message = "device#ua不能为空")
    private String ua;
    /** 地理位置 */
    private Geo geo;
    /** 客户端ip（IPv4） */
    @NotEmpty(message = "device#ip不能为空")
    private String ip;
    /** 设备类型：0-未知，1-手机，2-平板, 3-电视 */
    @EnumCheck(enumClass = DeviceTypeEnum.class,enumMethod = "isValidDefault",message =  "device#devicetype不能为空")
    private DeviceTypeEnum devicetype;
    /** 设备制造商，例如 "Apple" */
    @NotEmpty(message = "device#make不能为空")
    private String make;
    /** 设备型号，例如 "iphone" */
    @NotEmpty(message = "device#model不能为空")
    private String model;
    /** 设备操作系统(Android/IOS) */
    @EnumCheck(enumClass = OsTypeEnum.class,enumMethod = "isValidDefault",message =  "device#os不能为空")
    private OsTypeEnum os;
    /** 设备操作系统版本 */
    @NotEmpty(message = "device#osv不能为空")
    private String osv;
    /** 安卓系统版本系统级别 */
    private Integer osl;
    /** 屏幕宽度, 像素 */
    @NotNull(message = "device#h不能为空")
    private Integer h;
    /** 屏幕高度, 像素 */
    @NotNull(message = "device#w不能为空")
    private Integer w;
    /** 屏幕尺寸（ppi，每英寸包含像素） */
    private Integer ppi;
    /** 移动设备屏幕物理像素密度，常见的取值 1.5，1.0 */
    private Double dip;
    /** 运营商, 参考<br />0-未知 <br/>46000-移动 <br/>46001-联通 <br/>46003-电信 */
    @EnumCheck(enumClass = CarrierTypeEnum.class,enumMethod = "isValidDefault",message = "device#carrier不能为空")
    private CarrierTypeEnum carrier;
    /** 网络连接类型<br />0- 未知<br/>1- Ethernet以太网<br/>2- WIFI <br/>3- 移动网络-2G<br/>4- 移动网络-2G  <br/>5- 移动网络-3G  <br/>6- 移动网络-4G  <br/>7- 移动网络-5G */
    @EnumCheck(enumClass = ConnectionTypeEnum.class,enumMethod = "isValidDefault",message = "device#connectiontype不能为空")
    private ConnectionTypeEnum connectiontype;
    /** imei，安卓设备 */
    private String did;
    /** imei md5 值，安卓设备 */
    private String didmd5;
    /** oaid，安卓设备 */
    private String oaid;
    /** oaid md5 值，安卓设备 */
    private String oaidmd5;
    /** android id，安卓设备 */
    private String dpid;
    /** android id md5，安卓设备 */
    private String dpidmd5;
    /** mac，安卓设备 */
    private String mac;
    /** mac md5，安卓设备 */
    private String macmd5;
    /** idfa，IOS设备 */
    private String idfa;
    /** idfa md5，IOS设备 */
    private String idfamd5;
    /** 中国广告协会互联网广告标识（CAID），idfa 获取不到必填 */
    private String caid;
    /** openudid，iOS 设备必填 */
    private String openudid;
    /** idfv，iOS 设备填写 */
    private String idfv;
    /** imsi，安卓设备 */
    private String imsi;
    /** 横竖屏 0-未知，1-竖屏，2-横屏 */
    private OrientationTypeEnum orientation;
    /** 当前连接 WiFi 的 SSID */
    private String ssid;
    /** 当前连接 WiFi 的 MAC */
    private String bssid;
    /** 客户端 Referer */
    private String referer;
    /** 移动设备序列号 */
    private String serialno;
    /** 系统编译时间，时间戳，精确到毫秒，如：1545362006000 */
    private String syst;
    /** 手机ROM版本 */
    private String romv;
    /** 系统启动标识，影响阿里系的广告推荐传，否则无法填充。例如：iOS：1623815045.970028;安卓：xsdsld-411a-47bc-sdds-744a4e7e0723 84*/
    @JSONField(alternateNames = {"bootmark","startup_time"} )
    private String bootmark;
    /** 系统更新标识，影响阿里系的广告推荐传，否则无法填充.例如：iOS：1581141691.570419583；安卓：1004697.709999999 */
    @JSONField(alternateNames = {"updatemark","mb_time"} )
    private String updatemark;
    /** CPU数⽬，如“4” ，仅ios需要回传，安卓可不 填写该字段 */
    private Integer cpu_num;
    /** 磁盘总空间，单位：字节， 如“250685575168” ， 仅ios需要回传，安卓可 不填写该字段 */
    private Long disk_total;
    /** 系统总内存空间，单位：字节， 如“17179869184”
     ，仅ios需要回传，安卓可 不填写该字段 */
    private Long mem_total;
    /** 广告标识授权情况，如“3 ”(代表authorized) ，仅
     ios需要回传，安卓可不填写该字段 */
    private Integer auth_status;
    /** 厂商应用商店版本号(vovi、小米、华为、oppo 等厂商应 用商店) */
    private String appstore_ver;
    /** 华为 HMS Core 版本号 */
    private String hmscore;
    /** 设备启动时间，单位：毫秒 示例："1545362006000" (iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String device_start_sec;
    /** 设备名称的MD5值，取小写16进制的结果，长度为32个字节 示例："e910dddb2748c36b47fcde5dd720eec1" (iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String device_name_md5;
    /** 取值对齐device JSON对象的model字段 示例："iPhone10,3" (iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String hardware_machine;
    /** 系统更新时间，单位：毫秒 示例："1545362006000"(iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String system_update_sec;
    /** iOS设备model值 示例："D22AP"(与上面的model一致)(iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String hardware_model;
    /** 国家 示例："CN"(iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String country;
    /** 语言 示例："zh-Hans-CN"(iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String language;
    /** 时区 示例："28800"(iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String time_zone;
    /** caid_version 版本号(iOS请求必须填写否则影响填充，不支持请报备！！！安卓可忽略。) */
    private String caid_version;
    /** 设备初始化时间。格式:"1649783466.444164583" */
    private String system_init_time;
    /** 设备系统启动时间，精确到纳秒，格式：1649783466.444164583 */
    private String device_start_nano_sec;
    /** 设备系统更新时间, 精度纳秒，格式：1621329481::433642666, :: 前部分为秒，::后部分为纳秒 */
    private String system_update_nano_sec;
    /** caid 集合 */
    private List<Caid> caids;
    /** 阿里 标识 */
    private String aaid;
    /** 拼多多 标识 */
    private String paid;
    // @formatter:on


    public String getUa() {
        return ObjectUtils.isEmpty(ua) ? "" : ua;
    }

    public String getDid() {
        if (StringUtils.hasText(did)) {
            return did;
        }
        return "";
    }

    public String getDidmd5() {
        if (StringUtils.hasText(didmd5) && !"d41d8cd98f00b204e9800998ecf8427e".equals(didmd5)) {
            return didmd5;
        }
        return "";
    }

    public String getUserId() {

        if (StringUtil.isNotEmpty(oaid)) {
            return oaid;
        }else  if (StringUtil.isNotEmpty(caid)) {
            return caid;
        }else if (StringUtil.isNotEmpty(did)) {
            return did;
        }else if (StringUtil.isNotEmpty(idfa)) {
            return idfa;
        } else if (StringUtil.isNotEmpty(didmd5)) {
            return didmd5;
        }
        return "";
    }

    public CarrierTypeEnum getCarrier() {
        return carrier == null ? CarrierTypeEnum.UNKNOWN : carrier;
    }

    public OrientationTypeEnum getOrientation() {
        return orientation == null ? OrientationTypeEnum.UNKNOWN : orientation;
    }

    public ConnectionTypeEnum getConnectiontype() {
        return connectiontype == null ? ConnectionTypeEnum.CONNECTION_UNKNOWN : connectiontype;
    }

    public Geo getGeo() {
        return geo == null ? new Geo() : geo;
    }

    public DeviceTypeEnum getDevicetype() {
        return devicetype == null ? DeviceTypeEnum.PHONE : devicetype;
    }
}
