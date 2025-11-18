package com.dezhong.adx.rtb.controller.yueyou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 16:53.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouDeviceReq {
    /**
     * 系统平台 1=IOS, 2=Android, 3=PC_Web,4=H5,5=PC_Cl
     * ient6=OTT
     */
    private Integer platform;
    /**
     * User-Agent
     */
    private String ua;
    /**
     * androidid
     */
    private String androidid;
    /**
     * 用户安卓终端的 androidid
     * md5 加密值
     */
    private String androididmd5;
    /**
     * 设备类型 0=phone，1=pad，
     * 2=pc，3=OTT
     */
    private Integer devicetype;
    /**
     * 设备操作 系统， 例如：
     * android、ios、windows
     */
    private String os;
    /**
     * 设备操作系统版本
     */
    private String osv;
    /**
     * 屏幕像素密度
     */
    private String dpi;
    /**
     * 每英寸所拥有的像素数量
     */
    private String ppi;
    /**
     * 屏幕密度
     */
    private String density;
    /**
     * 设备⽅向 0 未知, 1 纵向, 2
     * 横向, 默认是 0
     */
    private String orientation;
    /**
     * 设备分辨率，高，单位像素
     */
    private Integer h;
    /**
     * 设备分辨率，宽，单位像素
     */
    private Integer w;
    /**
     * 运营商，0:未知 1:中国移动2:中国联通 3:中国电信 4:
     * 中国铁通
     */
    private String carrier;
    /**
     * 联网类型 0：未知 1 Ethernet 2： wifi 3 蜂窝网络，未知代
     * 4：2G 5：3G 6：4G 7：5G
     */
    private Integer connectiontype;
    /**
     * 设备包名列表
     * 需根据文档中的报名，映射成相应的值，英文逗号分割，映射详情请查看文档： https://docs.qq.com/sheet/DTk9UT0R4
     * dFVGV2NW?tab=BB08J2
     */
    private String applist;
    /**
     * Idfa 原值
     */
    private String idfa;
    /**
     * idfamd5
     */
    private String idfamd5;
    /**
     * idfv 原值
     */
    private String idfv;
    /**
     * idfvmd5
     */
    private String idfvmd5;
    /**
     * mac 地址 如果不能传明文，传加密的
     */
    private String mac;
    /**
     * mac md5 加密
     */
    private String macmd5;
    /**
     * 设备生产商，如“Apple”
     */
    private String make;
    /**
     * 设备型号，如“iPhone 7”
     */
    private String model;
    /**
     * 设备品牌
     */
    private String brand;
    /**
     * imei
     */
    private String imei;
    /**
     * Imei md5
     */
    private String imeimd5;
    /**
     * oaid
     */
    private String oaid;
    /**
     * oaidmd5
     */
    private String oaidmd5;
    /**
     * ipv4
     */
    private String ipv4;
    /**
     * Ipv6
     */
    private String ipv6;
    /**
     * 有线mac 地址 ott 专用
     */
    private String mac3;
    /**
     * 蓝牙mac 地址 ott 专用
     */
    private String mac4;
    /**
     * 系统启动标识,取原值回传
     */
    private String bootmark;
    /**
     * 系统更新标识,取原值回传
     */
    private String updatemark;
    /**
     * 设备最近一次开机时间，
     * iOS 必传，秒级时间戳，小数点后保留 6 位
     */
    private String boottime;
    /**
     * 设备名称
     */
    private String devicename;
    /**
     * 设备名称md5
     */
    private String devicenamemd5;
    /**
     * 物理内存大小：KB
     */
    private String memory;
    /**
     * 物理硬盘大小：KB
     */
    private String harddisk;
    /**
     * 系统当前时区
     */
    private String timezone;
    /**
     * 广告协会生成的 CAID ，
     * Ios14 后选择填入
     */
    private String caid;
    /**
     * 阿里生成的 aaid， Ios14 后
     * 选择填入
     */
    private String aaid;
    /**
     * 语言
     */
    private String language;
    /**
     * 开机时长
     */
    private String startupTime;
    /**
     * 地理位置纬度，例：
     * 31.232949
     */
    private Double lat;
    /**
     * 地理位置经度，例：
     * 121.418011
     */
    private Double lon;

    private String deviceStartSec;
    private String elapseTime;
    private Integer sysCpuNum;
    private Integer batteryState;
    private Integer battery;
    private String romVersion;
    private String sdFreeSpace;
    /**
     * 系统更新时间
     */
    private String updatetime;
    /**
     * vivo 应用商店版本号，如果
     * 是 vivo 手机则必填
     */
    private String vivostorever;
    /**
     * oppo 应用商店版本号，如果
     * 是 oppo 手机则必填
     */
    private String oppostorever;
    /**
     * 如果是华为手机必填 HMS
     * Core 版本号
     */
    private String vercodeofhms;
    /**
     * 如果是华为手机必填应用市
     * 场版本号
     */
    private String vercodeofag;
    /**
     * IOS 设备初始化时间
     */
    private String iosinittime;
    /**
     * IOS 设备系统更新时间
     */
    private String iosupdateios;
    /**
     * IOS 国家代码
     */
    private String country;
    /**
     * IOS 设备 machine 值
     */
    private String machine;
    /**
     * IOS 硬件型号版本
     */
    private String hardwaremodelversion;
}
