package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.models.auth.In;
import lombok.*;

import java.math.BigInteger;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_dist_bid")
@EqualsAndHashCode(callSuper = true)
public class LogDistBid extends Model<LogDistBid> {
    // 数据对应的竞价请求时间(分钟)
    private String timeKeyReq;
    // 数据对应的上报请求时间(分钟)
    private String timeKeyRes;
    //数据对应的上报请求时间(小时)
    private Integer timeHourRes;
    // 数数据对应的上报请求时间(天)
    private Date dateRes;
    // Channel编号
    private Integer channelId;
    // DSP编号
    private Integer dspId;
    // 广告位编号
    private Integer slotId;
    // DSP广告位编号
    private Integer dspSlotId;
    // 应用编号
    private Integer appId;
    // 应用名称
    private String appName;
    // 应用包名
    private String appBundle;
    // 应用版本号
    private String appVer;
    // 投放应用编号
    private String apkName;
    // 投放应用包名
    private String apkBundle;
    // 投放版本号
    private String apkVer;
    // 投放md5
    private String apkMd5;
    // adx参与竞价Id
    private String bidId;
    // 广告受众Id(优先device_did)
    private String UserId;
    // 纬度
    private String lat;
    // 经度
    private String lon;
    // 地区
    private String region;
    // 城市
    private String city;
    // ua
    private String ua;
    // IP地址
    private String ip;
    // 上报 header ip
    private String repIp;
    // 设备类型：0-未知，1-手机，2-平板
    private Integer deviceType;
    // 设备制造商，例如 "Apple"
    private String deviceMake;
    // 设备型号，例如 "iphone"
    private String deviceModel;
    // 设备操作系统(Android/IOS)
    private String deviceOs;
    // 设备操作系统版本
    private String deviceOsv;
    // 安卓系统版本系统级别
    private String deviceOsl;
    // 屏幕宽度, 像素
    private Integer deviceH;
    // 屏幕高度, 像素
    private Integer deviceW;
    // 屏幕尺寸, 像素
    private Integer devicePpi;
    // 移动设备屏幕物理像素密度
    private String deviceDip;
    // 运营商代码,MCC(Mobile Country Code)和 MNC （Mobile Network Code）的组合，参考 http://en.wikipedia.org/wiki/Mobile_Network_Code。 具体描述为：0 未知, 46000：中国移动（China Mobile） 46001：中国联通（China Unicom） 46003：中国电信（China Telecom） 46020：中国铁通（China Tietong）',
    private Integer carrier;
    // 网络连接类型 Unknown = 0, Ethernet  = 1  WIFI  = 2, Cellular Network – Unknown Generation = 3  2G = 4, 3G = 5  4G = 6, 5G = 7
    private Integer connectiontype;
    // 横竖屏 0-未知，1-竖屏，2-横屏
    private Integer orientation;
    // 硬件设备ID(例如 IMEI)
    private String deviceDid;
    // imei md5 值，安卓设备
    private String deviceDidmd5;
    // oaid
    private String deviceOaid;
    // oaid md5 值，安卓设备
    private String deviceOaidmd5;
    // 设备平台ID(例如 Android ID)
    private String deviceDpid;
    // Android ID MD5
    private String deviceDpidmd5;
    // MAC地址
    private String deviceMac;
    // MAC地址 MD5
    private String deviceMacmd5;
    // idfa
    private String deviceIdfa;
    // idfa MD5
    private String deviceIdfamd5;
    // openudid，iOS 设备
    private String deviceOpenudid;
    // idfv，iOS 设备
    private String deviceIdfv;
    // imsi，安卓设备
    private String deviceImsi;


    //cpc 请求量
    private Integer cpcReqSmt;
    //cpc 返回量
    private Integer cpcResSmt;
    //app 请求量
    private Integer appReqSmt;
    //app 返回量
    private Integer appResSmt;
    //请求时长
    private Integer reqDuration;
    //展示量
    private Integer showSmt;
    //有效展示量
    private Integer uniShowSmt;
    //应用开始下载
    private Integer adsSmt;
    //有效应用开始下载
    private Integer uniAdsSmt;
    //应用开始完成
    private Integer adeSmt;
    //有效应用开始完成
    private Integer uniAdeSmt;
    //应用开始安装
    private Integer aisSmt;
    //有效应用开始安装
    private Integer uniAisSmt;
    //应用安装完成
    private Integer aieSmt;
    //有效应用安装完成
    private Integer uniAieSmt;

    // deeplink 开始调起
    private Integer dpstSmt;
    // deeplink 调起成功
    private Integer dpsuSmt;
    // deeplink 调起失败
    private Integer dpfaSmt;

    //dsp的基础出价,单位0.0000001rmb
    private BigInteger basePrice;
    //我们出价给媒体的,单位0.0000001rmb
    private BigInteger realBidPrice;

    // 当前的时间戳,单位秒（Unix时间戳）
    private String ts;
    // 当前的时间戳,单位毫秒（Unix时间戳13位）
    private String tss;
    // 实际⼴告位的宽，单位为像素
    private Integer sw;
    // 实际⼴告位的宽，单位为像素
    private Integer sh;

}
