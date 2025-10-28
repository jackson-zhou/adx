package com.dezhong.adx.rtb.bean;

import com.dezhong.adx.rtb.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/04/06.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LogData {

    // @formatter:off
    // =============== 竞价信息 ===============
    /** rtb规范，req#imp#id */
    private String impId;
    /** rtb规范，res#seatbid#bid#id */
    private String bidId;
    // =============== 应用信息 ===============
    /** 应用编号 */
    private int appId;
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
    private int devicetype;
    /** 设备制造商，例如 "Apple" */
    private String make;
    /** 设备型号，例如 "iphone" */
    private String model;
    /** 设备操作系统(Android/IOS) */
    private String os;
    /** 设备操作系统版本 */
    private String osv;
    /** 安卓系统版本系统级别 */
    private int osl;
    /** 屏幕宽度, 像素 */
    private int h;
    /** 屏幕高度, 像素 */
    private int w;
    /** 广告位宽 */
    private int sw;
    /** 广告位高 */
    private int sh;
    /** 屏幕尺寸（ppi，每英寸包含像素） */
    private int ppi;
    /** 移动设备屏幕物理像素密度，常见的取值 1.5，1.0 */
    private String dip;
    /** 运营商, 参考<br />0-未知 <br/>46000-移动 <br/>46001-联通 <br/>46003-电信 */
    private int carrier;
    /** 网络连接类型<br />0- 未知<br/>1- Ethernet以太网<br/>2- WIFI <br/>3- 移动网络-2G<br/>4- 移动网络-2G  <br/>5- 移动网络-3G  <br/>6- 移动网络-4G  <br/>7- 移动网络-5G */
    private int connectiontype;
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
    private int orientation;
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
    // =============== 内部信息 ===============

    /** 渠道广告位请求数  真实请求数*/
    private int realReq;
    /** 渠道广告位真实响应数  真实响应给渠道的数*/
    private int realRes;

    /** Channel编号 */
    private int channelId;
    /** DSP编号 */
    private int dspId;
    /** 内部广告位 */
    private Integer slotId;
    /** Dsp广告位 */
    private Integer dspSlotId;
    /** 广告受众id(优先device_did) */
    private String userId;
    /** 媒体竞价出价,单位0.0000001rmb */
    private int bidPrice;
    /** dsp的基础出价, 单位0.0000001rmb */
    private int basePrice;
    /** ADX竞价出价,单位0.0000001rmb */
    private int bidDspPrice;
    /** dsp获胜价格，单位0.0000001rmb */
    private int winPrice;
    /** 我们出价给媒体的，dsp 出价 - rofit */
    private int realBidPrice;
    /** 最终拍卖价格,单位0.0000001rmb */
    private int auctionPrice;
    /** 数据对应的竞价请求时间(分钟) */
    private String timeKeyReq;
    /** 数据对应的上报请求时间(分钟) */
    private String timeKeyRes;
    /** 请求时长，(毫秒) */
    private int reqDuration;
    /** 超时数量, (毫秒) */
    private int timeoutNumber;
    /** 填充dp连接数 */
    private int deeplinkNumber;
    /** 添加时间（分钟） */
    private String timeMinute;
    /** 请求携带过来的关键字 */
    private String keyword;
    /** 请求命中量 */
    private int hit;
    /** DSP响应应用名 */
    private String dspAppName;
    /** 应用包名 */
    private String appPkg;
    /** DAU请求统计：dsp_slot_id+slot_id */
    private int dauReqSmt;
    /** DAU请求统计：dsp_slot_id */
    private int dauDspSlotReqSmt;
    /** DAU请求统计：slot_id */
    private int dauSlotReqSmt;
    /** DAU配置ID*/
    private int dauConfId;
    private int reqSmt;
    private int resSmt;
    // 有效的填充。（DSP响应的价格 > channel价格+利润 )
    private int effectiveResSmt;
    private int winSmt;
    private int uniWinSmt;
    /** 广告曝光 */
    private int impSmt;
    /** 广告曝光 (去重) */
    private int uniImpSmt;
    /** 广告点击 */
    private int clkSmt;
    /** 广告点击 (去重) */
    private int uniClkSmt;
    /** 广告关闭 */
    private int closeSmt;
    /** deeplink 开始调起 */
    private int dpstSmt;
    /** deeplink 调起成功 */
    private int dpsuSmt;
    /** deeplink 调起失败 */
    private int dpfaSmt;
    /** 应用开始下载 */
    private int adsSmt;
    /** 应用开始完成 */
    private int adeSmt;
    /** 应用开始安装 */
    private int aisSmt;
    /** 应用安装完成 */
    private int aieSmt;
    /** 视频开始播放 */
    private int vstSmt;
    /** 视频播放结束 */
    private int venSmt;
    /** 视频点击 */
    private int vclkSmt;
    /** 视频关闭 */
    private int vclsSmt;
    /** 视频跳过播放 */
    private int vskSmt;
    /** 视频静音播放 */
    private int vmuSmt;
    /** 视频取消静音播放 */
    private int vunmSmt;
    /** 视频暂停播放 */
    private int vpaSmt;
    /** 视频取消暂停继续播放 */
    private int vreSmt;
    /** 视频全屏播放 */
    private int vfuSmt;
    /** 视频退出全屏播放 */
    private int vunfSmt;
    /** 视频加载成功 */
    private int vlsSmt;
    /** 视频加载失败 */
    private int vlfSmt;
    /** 视频播放 1/4 */
    private int voqSmt;
    /** 视频播放 1/2 */
    private int vhaSmt;
    /** 视频播放 3/4 */
    private int vtqSmt;
    /** 创意Id */
    private int creativeId;
    // @formatter:on

    /** DP点击上报*/
    private int dpClkSmt;

    /** oppo渠道号*/
    private String oppoChannel;

    /** dspCpd 应用MD5*/
    private String md5;

    /** 异常数据类型1未替换｜2值超出范围｜3非数字*/
    private Integer errType;

    // =============== 宏替换数据 ===============
    /** 当前的时间戳,单位秒（Unix时间戳）*/
    private String ts;
    /** 当前的时间戳,单位毫秒（Unix时间戳13位）*/
    private String tss;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点*/
    private String dx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点*/
    private String dy;
    /** 用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值)*/
    private String ux;
    /** 用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)*/
    private String uy;
    /** 用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值)*/
    private String pdx;
    /** 用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值)*/
    private String pdy;
    /** 用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值)*/
    private String pux;
    /** 用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值)*/
    private String puy;
    /** 扩展字段1,SLD'*/
    private String extra1;
    /** 原始值不做任何处理*/
    private String dxOrig;
    private String dyOrig;
    private String uxOrig;
    private String uyOrig;

    public String getTs() {return StringUtil.subIsNumber(ts,13); }

    public String getTss() {
        return StringUtil.subIsNumber(tss,13);
    }

    public String getDx() {
        return StringUtil.subIsNumber(dx,10);
    }

    public String getDy() {
        return StringUtil.subIsNumber(dy,10);
    }

    public String getUx() {
        return StringUtil.subIsNumber(ux,10);
    }

    public String getUy() {
        return StringUtil.subIsNumber(uy,10);
    }

    public String getPdx() {
        return StringUtil.subIsNumber(pdx,10);
    }

    public String getPdy() {
        return StringUtil.subIsNumber(pdy,10);
    }

    public String getPux() {
        return StringUtil.subIsNumber(pux,10);
    }

    public String getPuy() {
        return StringUtil.subIsNumber(puy,10);
    }

    public String getImpId() {
        return StringUtil.checkStrLength(impId,50);
    }

    public String getBidId() {
        return StringUtil.checkStrLength(bidId,50);
    }

    public String getOs() {
        return StringUtil.checkStrLength(os,10);
    }

    public String getOsv() {
        return StringUtil.checkStrLength(osv,10);
    }

    public String getAppName() {
        return StringUtil.checkStrLength(appName,20);
    }

    public String getAppBundle() {
        return StringUtil.checkStrLength(appBundle,50);
    }

    public String getAppVer() {
        return StringUtil.checkStrLength(appVer,20);
    }

    public String getRegion() {
        return StringUtil.checkStrLength(region,20);
    }

    public String getCity() {
        return StringUtil.checkStrLength(city,20);
    }

    public String getUa() {
        return StringUtil.checkStrLength(ua,500);
    }

    public String getIp() {
        return StringUtil.checkStrLength(ip,15);
    }

    public String getRepIp() {
        return StringUtil.checkStrLength(repIp,15);
    }

    public String getModel() {
        return StringUtil.checkStrLength(model, 32);
    }

    public String getMake() {
        return StringUtil.checkStrLength(make, 32);
    }

    public String getDid() {
        return StringUtil.checkStrLength(did, 50);
    }

    public String getDidmd5() {
        return StringUtil.checkStrLength(didmd5, 40);
    }

    public String getOaid() {
        return StringUtil.checkStrLength(oaid, 100);
    }

    public String getOaidmd5() {
        return StringUtil.checkStrLength(oaidmd5, 40);
    }

    public String getDpid() {
        return StringUtil.checkStrLength(dpid, 50);
    }

    public String getDpidmd5() {
        return StringUtil.checkStrLength(dpidmd5, 40);
    }

    public String getMac() {
        return StringUtil.checkStrLength(mac, 50);
    }

    public String getMacmd5() {
        return StringUtil.checkStrLength(macmd5, 40);
    }

    public String getIdfa() {
        return StringUtil.checkStrLength(idfa, 50);
    }

    public String getIdfamd5() {
        return StringUtil.checkStrLength(idfamd5, 40);
    }

    public String getCaid() {
        return StringUtil.checkStrLength(caid, 50);
    }

    public String getOpenudid() {
        return StringUtil.checkStrLength(openudid, 50);
    }

    public String getIdfv() {
        return StringUtil.checkStrLength(idfv, 50);
    }

    public String getImsi() {
        return StringUtil.checkStrLength(imsi, 50);
    }

    public String getLat() {
    return StringUtil.checkStrLength(lat,10) ;
}

    public String getLon() {
    return  StringUtil.checkStrLength(lon,10);
}

    public int getH() {
        return Math.min(32767,h);
    }

    public int getW() {
        return Math.min(32767,w);
    }

    public int getSw() {
        return Math.min(32767,sw);
    }

    public int getSh() {
        return Math.min(32767,sh);
    }

    public int getPpi() {
        return Math.min(32767,ppi);
    }

    public String getDip() {
        return StringUtil.checkStrLength(dip, 10);
    }

    public String getExtra1() {
        return StringUtil.checkStrLength(extra1, 50);
    }
}
