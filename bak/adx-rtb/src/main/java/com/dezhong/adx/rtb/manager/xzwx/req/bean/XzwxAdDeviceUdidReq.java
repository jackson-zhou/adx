package com.dezhong.adx.rtb.manager.xzwx.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/16 12:31.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxAdDeviceUdidReq {
    /**
     * 安卓 IMEI 码，可
     * <p>
     * 获取时必填
     */
    private String imei;
    /**
     * IMEI 码 MD5 加
     * <p>
     * 密，可获取时必填
     */
    private String imei_md5;
    /**
     * 安卓 ID
     */
    private String android_id;
    /**
     * 安卓ID MD5 加密
     */
    private String androidid_md5;
    /**
     * 匿名设备标识符
     * （ V2.0  以 上 ， Android10    必填）
     */
    private String oaid;
    /**
     * oaid MD5 加密
     */
    private String oaid_md5;
    /**
     * 设备 id
     */
    private String device_id;
    /**
     * AndroidSerial
     *
     * Number
     */
    private String serial_number;
    /**
     * 设 备 WiFi 网 卡
     *
     * MAC 地址
     */
    private String mac;
    /**
     * MAC 地址 MD5
     *
     * 加密
     */
    private String mac_md5;
    /**
     * 国际移动客户识
     *
     * 别码
     */
    private String imsi;
    /**
     * iOS 设备标识码
     */
    private String idfa;
    /**
     * idfa MD5 加密
     */
    private String idfa_md5;
    /**
     * iOS 设备的 IDFV
     *
     * 值
     */
    private String idfv;
    /**
     * iOS	设  备  的
     *
     * openudid 值
     */
    private String openudid;
    /**
     * 系统更新时间
     */
    private Integer os_update_time;
    /**
     * 硬件型号
     */
    private String hw_model;
    /**
     * 硬件设备名称
     */
    private String hw_name;
    /**
     * 系统内存 iOS14以上必传，单位字
     * 节
     */
    private Long sys_memory;
    /**
     * 硬盘容量 iOS14
     * 以上必传，单位字节
     */
    private Long sys_disk_size;
    /**
     * 手机 ROM 的版
     *
     * 本
     */
    private String rom_version;
    /**
     * 系统编译时间戳
     */
    private Long sys_compiling_time;
    /**
     * 设备最近一次开
     *
     * 机时间
     */
    private Long boot_time;
    /**
     * 系统启动标识
     */
    private String boot_mark;
    /**
     * 系统版本更新时
     *
     * 间
     */
    private String update_mark;
    /**
     * ' 中国广告协会互联 网 广 告 标 识
     * （ CAID ） ， idfa
     *
     * 获取不到必填'
     */
    private String caid;
}
