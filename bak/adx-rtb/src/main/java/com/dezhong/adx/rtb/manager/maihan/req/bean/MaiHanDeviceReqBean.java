package com.dezhong.adx.rtb.manager.maihan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanDeviceReqBean {
    /*	必填	IOS设备唯一标识码*/
    private String idfa;
    /*	必填	IOS openudid*/
    private String openudid;
    /*	必填	Android设备唯一标识码*/
    private String imei;
    /*	必填	Android设备系统ID*/
    private String android_id;
    /*	必填	设备WiFi网卡MAC地址*/
    private String mac;
    /*	选填	匿名设备标识符(原始值) Android Q及以上必填 华为设备必填*/
    private String oaid;
    /*	选填	匿名设备标识符的md5 Android Q及以上必填 华为设备必填*/
    private String oaid_md5;
    /*	选填	Android设备的Android Advertising ID，保留原始值*/
    private String android_ad_id;
    /*	选填	idfa经过MD5加密，建议优先传明文，否则影响用户定向精准度*/
    private String idfa_md5;
    /*	选填	imei经过MD5加密，建议优先传明文，否则影响用户定向精准度*/
    private String imei_md5;
    /*	选填	androidid经过MD5加密，建议优先传明文，否则影响用户定向精准度*/
    private String androidid_md5;
    /*	必填	设备型号*/
    private String model;
    /*	必填	设备品牌*/
    private String manufacturer;
    /*	必填	设备类型 0：未知 1：手机 2：平板*/
    private Integer device_type;
    /*	必填	操作系统 ios android*/
    private String os;
    /*	必填	设备系统版本号 注意至少需要填写主版本号major和副版本号minor*/
    private String os_version;
    /*	必填	设备竖屏状态时的屏幕宽*/
    private Integer screen_width;
    /*	必填	设备竖屏状态时的屏幕高*/
    private Integer screen_height;
    /*	必填	横竖屏 0：竖屏 90：横屏*/
    private Integer orientation;
    /*	必填	客户端浏览器UserAgent 不需要 URLEncode*/
    private String ua;
    /*	选填	屏幕密度*/
    private Integer dpi;
    /*	选填	用户SIM卡的imsi号*/
    private String imsi;
    /*	选填	当前剩余电量的百分比 取值范围0-100*/
    private Integer battery;
    /*	选填	用户安装应用列表，传包名*/
    private List<String> ins_pkg;
    /*	选填	HMS Core 版本号(华为设备必填) 形如: 50200113*/
    private String hms_ver_code;
    /*	选填	系统设备启动标识 取原值回传, 形如: IOS : 1623815045.970028 Android : ec7f4f33-411a-47bc-8067-744a4e7e0723*/
    private String boot_mark;
    /*	选填	系统设备更新标识 取原值回传, 形如: IOS : 1581141691.570419583 Android : 1004697.709999999*/
    private String update_mark;
    /**
     * caid 原值
     */
    private String caid;
    /**
     * caid 原值 Md5
     */
    private String caid_md5;
    /**
     * caid 版本 如 20220111
     */
    private String caid_version;
}
