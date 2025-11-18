package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * RTB 数据宽表(LogBid)表实体类
 *
 * @author Szl
 * @since 2022-02-14 18:43:51
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_bid")
@EqualsAndHashCode(callSuper = true)
public class LogBid extends Model<LogBid> {
    /** 数据对应的竞价请求时间(分钟) */
    private String timeKeyReq;
    /** 数据对应的上报请求时间(分钟) */
    private String timeKeyRes;
    /** 数据对应的上报请求时间(小时) */
    private Integer timeHourRes;
    /** 数据对应的上报请求时间(天) */
    private String dateRes;
    /** Channel编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 广告位编号 */
    private Integer slotId;
    /** DSP 广告位编号 */
    private Integer dspSlotId;
    /** 应用编号 */
    private Integer appId;
    /** 应用名称 */
    private String appName;
    /** 应用包名 */
    private String appBundle;
    /** 应用版本号 */
    private String appVer;
    /** 版位id */
    private String impId;
    /** adx参与竞价id */
    private String bidId;
    /** 广告受众id(优先device_did) */
    private String userId;
    /** 纬度 */
    private String lat;
    /** 经度 */
    private String lon;
    /** 地区 */
    private String region;
    /** 城市 */
    private String city;
    /** ua */
    private String ua;
    /** IP地址 */
    private String ip;
    /** 上报 header ip */
    private String repIp;
    /** 设备类型：0-未知，1-手机，2-平板 */
    private String deviceType;
    /** 设备制造商，例如 "Apple" */
    private String deviceMake;
    /** 设备型号，例如 "iphone" */
    private String deviceModel;
    /** 设备操作系统(Android/IOS) */
    private String deviceOs;
    /** 设备操作系统版本 */
    private String deviceOsv;
    /** 安卓系统版本系统级别 */
    private String deviceOsl;
    /** 屏幕宽度, 像素 */
    private String deviceH;
    /** 屏幕高度, 像素 */
    private String deviceW;
    /** 屏幕尺寸, 像素 */
    private String devicePpi;
    /** 移动设备屏幕物理像素密度 */
    private String deviceDip;
    /** 运营商代码,MCC(Mobile Country Code)和 MNC （Mobile Network Code）的组合，参考 http://en.wikipedia.org/wiki/Mobile_Network_Code。 具体描述为：0 未知, 46000：中国移动（China Mobile） 46001：中国联通（China Unicom） 46003：中国电信（China Telecom） 46020：中国铁通（China Tietong） */
    private String carrier;
    /** 网络连接类型 Unknown = 0, Ethernet  = 1  WIFI  = 2, Cellular Network – Unknown Generation = 3  2G = 4, 3G = 5  4G = 6, 5G = 7 */
    private Integer connectiontype;
    /** 横竖屏 0-未知，1-竖屏，2-横屏 */
    private String orientation;
    /** 硬件设备ID(例如 IMEI) */
    private String deviceDid;
    /** imei md5 值，安卓设备 */
    private String deviceDidmd5;
    /** oaid */
    private String deviceOaid;
    /** oaid md5 值，安卓设备 */
    private String deviceOaidmd5;
    /** 设备平台ID(例如 Android ID) */
    private String deviceDpid;
    /** Android ID MD5 */
    private String deviceDpidmd5;
    /** MAC地址 */
    private String deviceMac;
    /** MAC地址 MD5 */
    private String deviceMacmd5;
    /** idfa */
    private String deviceIdfa;
    /** idfa MD5 */
    private String deviceIdfamd5;
    /** openudid，iOS 设备 */
    private String deviceOpenudid;
    /** idfv，iOS 设备 */
    private String deviceIdfv;
    /** imsi，安卓设备 */
    private String deviceImsi;
    /** 请求量 */
    private Integer reqSmt;
    /** 返回量 */
    private Integer resSmt;
    /** 竞价量 */
    private Integer winSmt;
    /** 有效竞价量 */
    private Integer uniWinSmt;
    /** 展示量 */
    private Integer showSmt;
    /** 有效展示量 */
    private Integer uniShowSmt;
    /** 点击量 */
    private Integer clkSmt;
    /** 有效点击量 */
    private Integer uniClkSmt;
    /** 广告关闭 */
    private Integer closeSmt;
    /** deeplink 开始调起 */
    private Integer dpstSmt;
    /** deeplink 调起成功 */
    private Integer dpsuSmt;
    /** deeplink 调起失败 */
    private Integer dpfaSmt;
    /** 应用开始下载 */
    private Integer adsSmt;
    /** 应用开始完成 */
    private Integer adeSmt;
    /** 应用开始安装 */
    private Integer aisSmt;
    /** 应用安装完成 */
    private Integer aieSmt;
    /** 视频开始播放 */
    private Integer vstSmt;
    /** 视频播放结束 */
    private Integer venSmt;
    /** 视频点击 */
    private Integer vclkSmt;
    /** 视频关闭 */
    private Integer vclsSmt;
    /** 视频跳过播放 */
    private Integer vskSmt;
    /** 视频静音播放 */
    private Integer vmuSmt;
    /** 视频取消静音播放 */
    private Integer vunmSmt;
    /** 视频暂停播放 */
    private Integer vpaSmt;
    /** 视频取消暂停继续播放 */
    private Integer vreSmt;
    /** 视频全屏播放 */
    private Integer vfuSmt;
    /** 视频退出全屏播放 */
    private Integer vunfSmt;
    /** 视频加载成功 */
    private Integer vlsSmt;
    /** 视频加载失败 */
    private Integer vlfSmt;
    /** 视频播放 1/4 */
    private Integer voqSmt;
    /** 视频播放 1/2 */
    private Integer vhaSmt;
    /** 视频播放 3/4 */
    private Integer vtqSmt;
    /** 媒体竞价出价,单位0.0000001rmb */
    private Integer bidPrice;
    /** ADX竞价出价,单位0.0000001rmb */
    private Integer bidDspPrice;
    /** dsp的基础出价,单位0.0000001rmb */
    private Integer basePrice;
    /** 我们出价给媒体的,单位0.0000001rmb */
    private Integer realBidPrice;
    /** dsp最终拍卖价格,单位0.0000001rmb */
    private Integer winPrice;
    /** 最终拍卖价格,单位0.0000001rmb */
    private Integer auctionPrice;
    /** 请求时长 */
    private Integer reqDuration;
    /** 当前的时间戳,单位秒（Unix时间戳） */
    private String ts;
    /** 当前的时间戳,单位毫秒（Unix时间戳13位） */
    private String tss;
    /** 实际⼴告位的宽，单位为像素 */
    private Integer sw;
    /** 实际⼴告位的宽，单位为像素 */
    private Integer sh;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点 */
    private String dx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点 */
    private String dy;
    /** 用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值) */
    private String ux;
    /** 用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String uy;
    /** 用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String pdx;
    /** 用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String pdy;
    /** 用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String pux;
    /** 用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值) */
    private String puy;
    /** 扩展字段1 */
    private String extra1;
    /** 扩展字段2 */
    private String extra2;
    /** 扩展字段3 */
    private String extra3;

}

