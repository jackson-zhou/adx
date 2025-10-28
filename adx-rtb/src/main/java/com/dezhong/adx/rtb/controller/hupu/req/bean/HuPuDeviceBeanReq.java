package com.dezhong.adx.rtb.controller.hupu.req.bean;

import com.dezhong.adx.rtb.controller.hupu.enums.HuPuCarrierEnum;
import com.dezhong.adx.rtb.controller.hupu.enums.HuPuConnectionTypeEnum;
import com.dezhong.adx.rtb.controller.hupu.enums.HuPuDeviceTypeEnum;
import com.dezhong.adx.rtb.controller.hupu.enums.HuPuOsEnum;
import lombok.Data;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuDeviceBeanReq {
    /** user agent */
    private String ua;
    /** 使用的是"123.123.123.123"格式。如果是IPV6，格式类似"98:FA:E3:5C:C6:4B"。 */
    private String ip;
    /** 操作系统，例如 “ios” */
    private HuPuOsEnum os;
    /** 操作系统版本号，例如 “3.1.2” */
    private String osv;
    /** 设备类型，0–手机，1–平板 */
    private HuPuDeviceTypeEnum devicetype;
    /** 当os = ’ios’时有效, 明文传输，默认为空字符串 */
    private String idfa;
    /** 当os = ’ios’时有效, 明文传输，默认为空字符串 */
    private String openudid;
    /** 当os = ’android’时有效，明文传输，默认为空字符串 */
    private String androidid;
    /** IMEI, 明文传输，默认为空字符串 */
    private String imei;
    /** OAID, 明文传输，默认为空字符串 */
    private String oaid;
    /** 设备制造商，例如 “Apple” */
    private String make;
    /** 设备型号，例如 “iphoneA1530” */
    private String model;
    /** 0-未知，1-以太网，2-wifi，3-移动网络未知，4-移动网络2G，5-移动网络3G，6-移动网络 */
    private HuPuConnectionTypeEnum connectiontype;
    /** 4G */
    private HuPuCarrierEnum carrier;
    /** 运营商, 0：wifi；1：中国移动；2：中国联通：3：中国电信；4：其他；5：未识别 */
    private Integer screenheight;
    /** 屏幕的物理高度， 以像素为单位 */
    private Integer screenwidth;
    /** 屏幕的物理宽度，以像素为单位 */
    private String device_start_sec;
    /** 当os = ’ios’时有效, 设备启动时间（秒） */
    private String country;
    /** 当os = ’ios’时有效, 国家 */
    private String language;
    /** 当os = ’ios’时有效, 语言 */
    private String device_name_md5;
    /** 当os = ’ios’时有效, 设备名称的MD5值 */
    private String hardware_machine;
    /** 当os = ’ios’时有效, 设备machine值 */
    private String hardware_model;
    /** 当os = ’ios’时有效, 设备model值 */
    private String physical_memory_byte;
    /** 当os = ’ios’时有效, 物理内存 */
    private String harddisk_size_byte;
    /** 当os = ’ios’时有效, 硬盘大小 */
    private String system_update_sec;
    /** 当os = ’ios’时有效, 系统更新时间 */
    private String time_zone;
}
