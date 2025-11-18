package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 11:55
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouDeviceInfoBeanReq {
    /**
     * ios 设备标识，必填。
     */
    private String idfa;
    /**
     * android 设备标识，主流手机的安卓10 以下必填，安卓 10 以上非必填。
     */
    private String imei;
    /**
     * md5 加密后的 imei 号，建议尽量填
     * 写，如果不填写会影响流量变现效率， imei 和imeiMd5 至少填写一个，建议优先填写 imei
     */
    private String imeiMd5;
    /**
     * android 设备标识，主流手机的安卓10 以上必填
     */
    private String oaid;
    /**
     * 操作系统类型， 0: Unknown; 1:
     * Android; 2: iOS
     */
    private Integer osType;
    /**
     * 操作系统版本号
     */
    private String osVersion;
    /**
     * 系统语言
     */
    private String language;
    /**
     * 已安装 app 列表，详细字段参见AppPackageName
     */
    private List<KuaiShouAppPackageNameBeanReq> appPackageName;
    /**
     * 手机屏幕宽度
     */
    private Integer screenWidth;
    /**
     * 手机屏幕高度l
     */
    private Integer screenHeight;
    /**
     * android id，必填。
     */
    private String androidId;
    /**
     * md5 加密后 android id，建议尽量填写，如果不填写会影响流量变现效率， androidId 和androidIdMd5 至少填写一个，建议优先填写 androidId
     */
    private String androidIdMd5;
    /**
     * 设备型号，系统原始值，不要做修改。例：
     * ios：iPhone9,1 android：vivo y83a、mi 8
     */
    private String deviceModel;
    /**
     * 设备品牌
     */
    private String deviceBrand;
    /**
     * 设备厂商。1) android 设备： 可调用系统接
     * 口android.os.Build.MANUFACTURER 直接获得。如果获取不到，填写unknown( 小写）。
     * 2) ios 设备：无需填写。
     */
    private String deviceVendor;
    /**
     * 平台类型, 1:iphone,2:ipad,3:android_phone,4:android_pad
     */
    private Integer platform;
    /**
     * 设备名称的 MD5
     */
    private String deviceNameMd5;
    /**
     * 物理内存 单位 KB
     */
    private Long physicalMemoryKBytes;
    /**
     * 硬盘大小 单位 KB
     */
    private Long hardDiskSizeKBytes;
    /**
     * 国家，中国：CHN
     */
    private String country;
    /**
     * 时区 北京时间 “GTM+0800”
     */
    private String timeZone;
    /**
     * 设备系统更新时间, 精度纳秒，格式
     * 为：1621329481::433642666, :前部 分为秒，:后部分为纳秒
     */
    private String systemUpdateTimeNanoSec;
    /**
     * 设备系统启动时间,精度毫秒
     */
    private String systemBootTimeMilliSec;
    /**
     * 设备初始化时间。格
     * 式:"1649783466.444164583"
     */
    private String deviceFileTime;
}
