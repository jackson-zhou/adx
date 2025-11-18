package com.dezhong.adx.rtb.manager.liuyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/29 15:57.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiDeviceInfoReq {
    /**
     * 设备类型 1：未知，2：个人计算机，3：连接电视，4：手机 包括iTouch，5：平板，6：连通装置，7：机顶盒
     */
    private Integer deviceType;
    /**
     * 设备厂商: android.os.Build.MANUFACTURER
     */
    private String manufacturer;
    /**
     * 厂商
     */
    private String vendor;
    /**
     * 品牌 Build.BRAND，IOS使用apple
     */
    private String brand;
    /**
     * 设备型号 android 设备: 可调用系统接 android.os.Bu ild.MODEL 直接获得。
     */
    private String model;
    /**
     * 设备操作系统 android ios wp unknown
     */
    private String os;
    /**
     * Android系统版本（int值）
     */
    private Integer osLevel;
    /**
     * 操作系统版本，三段式或两段式版本号，必须真实来源于客户端。如果获取不到，填写unknown(小写）
     */
    private String osVersion;
    /**
     * Android设备系统ID
     */
    private String androidId;
    /**
     * imei
     */
    private String imei;
    /**
     * idfa iOS系统,推荐使用
     */
    private String idfa;
    /**
     * md5(idfa) iOS系统,推荐使用
     */
    private String idfaMd5;
    /**
     * idfv iOS系统
     */
    private String idfv;
    /**
     * md5(idfv) iOS系统
     */
    private String idfvMd5;
    /**
     * IOS系统必填,设备识别码
     */
    private String openudid;
    /**
     * 中国广告协会互联网广告标识，ios14以上填写
     */
    private String caid;
    /**
     * 移动设备序列号 Build.SERIAL
     */
    private String serialno;
    /**
     * mTelephonyMgr.getSubscriberId()
     */
    private String imsi;
    /**
     * 设备mac号
     */
    private String mac;
    /**
     * 屏幕方向 0:未知;1 竖屏;2、横屏
     */
    private Integer orientation;
    /**
     * 设备屏幕宽度 设备竖屏状态时的屏幕宽。取设备物理 像素。
     */
    private Integer screenWidth;
    /**
     * 设备屏幕高度 设备竖屏状态时的屏幕高。取设备物理 像素
     */
    private Integer screenHeight;
    /**
     * 客户端http请求的user-agent System.getProperty(“http.agent”)
     */
    private String ua;
    /**
     * 屏幕 dpi
     */
    private Double dpi;
    /**
     * 屏幕 density
     */
    private Double density;
    /**
     * android要传
     */
    private String oaid;
    /**
     * md5(oaid)
     */
    private String oaidMd5;
    /**
     * md5(imei)
     */
    private String imeiMd5;
    /**
     * md5(mac)
     */
    private String macMd5;
    /**
     * md5(androidId)
     */
    private String androidIdMd5;
    /**
     * android.os.Build.DISPLAY
     */
    private String displayId;
    /**
     * android.os.Build.VERSION.RELEASE
     */
    private String buildVersion;
    /**
     * android.os.Build.TIME
     */
    private Long buildTime;
    /**
     * android.os.SystemProperties “ro.board.platform”
     */
    private String boardPlatform;
    /**
     * android.os.Build.HARDWARE
     */
    private String hardware;
    /**
     * cpu名称,请参考示例代码
     */
    private String cpuName;
    /**
     * android.os.SystemProperties “ro.product.cpu.abi”
     */
    private String kernalType;
    /**
     * android.os.SystemProperties “ro.yunos.build.version”
     */
    private String yunOs;
    /**
     * android.os.Build.VERSION.SECURITY_PATCH
     */
    private String securityPatchDate;
}
