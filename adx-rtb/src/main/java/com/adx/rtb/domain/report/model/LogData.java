package com.adx.rtb.domain.report.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 上报日志数据模型
 * 迁移自旧代码的 LogData
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogData {
    // =============== 竞价信息 ===============
    /** rtb规范，req#imp#id */
    private String impId;
    /** rtb规范，res#seatbid#bid#id */
    private String bidId;
    // =============== 应用信息 ===============
    /** 应用编号 */
    private Integer appId;
    /** 应用名称 */
    private String appName;
    /** 应用包名 */
    private String appBundle;
    /** 应用版本 */
    private String appVer;
    // =============== 地理信息 ===============
    /** 纬度 */
    private String lat;
    /** 经度 */
    private String lon;
    /** 地区 */
    private String region;
    /** 城市 */
    private String city;
    // =============== 设备信息 ===============
    /** 浏览器User-Agent字符串 */
    private String ua;
    /** 客户端ip（IPv4） */
    private String ip;
    /** 上报 header ip（IPv4） */
    private String repIp;
    /** 设备类型：0-未知，1-手机，2-平板 */
    private Integer devicetype;
    /** 设备制造商 */
    private String make;
    /** 设备型号 */
    private String model;
    /** 设备操作系统(Android/IOS) */
    private String os;
    /** 设备操作系统版本 */
    private String osv;
    /** 屏幕宽度, 像素 */
    private Integer h;
    /** 屏幕高度, 像素 */
    private Integer w;
    /** 广告位宽 */
    private Integer sw;
    /** 广告位高 */
    private Integer sh;
    /** 运营商 */
    private Integer carrier;
    /** 网络连接类型 */
    private Integer connectiontype;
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
    /** 横竖屏 0-未知，1-竖屏，2-横屏 */
    private Integer orientation;
    // =============== 内部信息 ===============
    /** Channel编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 内部广告位 */
    private Integer slotId;
    /** Dsp广告位 */
    private Integer dspSlotId;
    /** 广告受众id(优先device_did) */
    private String userId;
    /** 媒体竞价出价,单位0.0000001rmb */
    private Integer bidPrice;
    /** dsp的基础出价, 单位0.0000001rmb */
    private Integer basePrice;
    /** ADX竞价出价,单位0.0000001rmb */
    private Integer bidDspPrice;
    /** dsp获胜价格，单位0.0000001rmb */
    private Integer winPrice;
    /** 我们出价给媒体的，dsp 出价 - rofit */
    private Integer realBidPrice;
    /** 最终拍卖价格,单位0.0000001rmb */
    private Integer auctionPrice;
    /** 数据对应的竞价请求时间(分钟) */
    private String timeKeyReq;
    /** 数据对应的上报请求时间(分钟) */
    private String timeKeyRes;
    /** 当前的时间戳,单位秒（Unix时间戳） */
    private String ts;
    /** 当前的时间戳,单位毫秒（Unix时间戳13位） */
    private String tss;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点 */
    private String dx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点 */
    private String dy;
    /** 用户手指抬起时 x 相对坐标 */
    private String ux;
    /** 用户手指抬起时 y 屏幕坐标 */
    private String uy;
    /** 用户手指按下时 x 屏幕坐标 */
    private String pdx;
    /** 用户手指按下时 y 屏幕坐标 */
    private String pdy;
    /** 用户手指抬起时 x 屏幕坐标 */
    private String pux;
    /** 用户手指抬起时 y 屏幕坐标 */
    private String puy;
    /** 创意ID */
    private Integer creativeId;
    /** 扩展字段1 */
    private String extra1;
    // =============== 事件统计 ===============
    /** 竞价量 */
    private Integer winSmt;
    /** 展示量 */
    private Integer impSmt;
    /** 点击量 */
    private Integer clkSmt;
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
}

