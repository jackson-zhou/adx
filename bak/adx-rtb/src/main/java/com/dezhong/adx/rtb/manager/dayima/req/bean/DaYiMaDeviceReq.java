package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/24 14:50
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaDeviceReq {
    /**
     * 设备屏幕宽度，单位：px
     */
    private Integer w;
    /**
     * 设备屏幕高度，单位：px
     */
    private Integer h;
    /**
     * 浏览器属性，User Agent
     */
    private String ua;
    /**
     * 设备的公网ip地址
     */
    private String ip;
    /**
     * 设备的当前地理位置信息
     */
    private DaYiMaGeoReq geo;
    /**
     * 设备IMEI（仅Android）
     */
    private String did;
    /**
     * IMEI的md5值，与didmd5二选一，可同时存在
     */
    private String didmd5;
    /**
     * Android ID（仅Android）
     */
    private String dpid;
    /**
     * Android ID的md5值，与dpid二选一，可同时存在
     */
    private String dpidmd5;
    /**
     * android 匿名设备标识符，安卓10以上必填
     */
    private String oaid;
    /**
     * android 开发者匿名设备标识符
     */
    private String vaid;
    /**
     * MAC地址（仅Android）
     */
    private String mac;
    /**
     * MAC的md5值，与mac二选一，可同时存在
     */
    private String macmd5;
    /**
     * IDFA（仅iOS）
     */
    private String ifa;
    /**
     * IDFA的md5值，与ifa二选一，可同时存在
     */
    private String ifamd5;
    /**
     * 设备生产商，如“Samsung”
     */
    private String make;
    /**
     * 设备型号，如“SM-A7100”
     */
    private String model;
    /**
     * 设备品牌，如“Samsung”
     */
    private String brand;
    /**
     * 国际移动用户识别码，存储在SIM卡中
     */
    private String imsi;
    /**
     * 操作系统，大小写不敏感
     * Android
     * iOS
     */
    private String os;
    /**
     * 操作系统版本，如“4.4.2”
     */
    private String osv;
    /**
     * 运营商编号，可留空，例如：
     * 46000-中国移动
     * 46001-中国联通
     * 46003-中国电信
     * 46020-中国铁通
     */
    private String carrier;
    /**
     * 浏览器语言，使用ISO-639-1-alpha-2
     */
    private String language;
    /**
     * 是否启用JavaScript
     * 0-否
     * 1-是（默认）
     */
    private Integer js;
    /**
     * Tanx 反作弊参数-设备启动时间；
     */
    private String bootMark;
    /**
     * Tanx 反作弊参数-设备系统更新时间；
     */
    private String updateMark;
    /**
     * 网络连接类型：
     * 0-Unknow
     * 1-Ethernet
     * 2-WiFi
     * 3-2G
     * 4-3G
     * 5-4G
     */
    private Integer connectiontype;
    /**
     * 设备类型：
     * 0-手机
     * 1-平板
     */
    private Integer devicetype;
    /**
     * 像素密度，每英寸表示的屏幕尺寸
     */
    private Integer ppi;
    /**
     * 分辨率值，2.0、3.0
     */
    private Integer density;
    /**
     * 拼多多获取的系统更新时间
     */
    private String pddUpdateMark;
    /**
     * 见文档对接附件：《Tanx SSP API 新增参数说明》
     */
    private String verCodeOfHms;
    /**
     * HMS Core版本，实现被推广的应用的默然暗账依赖HMS Core能力，华为设备必填
     */
    private String verCodeOfAG;
}
