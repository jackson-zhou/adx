package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/22 20:52
 */
@Data
public class SanLiuLingDeviceReq {
    /**
     * 设备唯一 ID，详见 2.1.1.4
     */
    private String deviceId;
    /**
     * 用户所在的网络环境 2 2g,3 3g,4 4g, 5 5g, 6 wifi, 1 unknown
     */
    private Integer network;
    /**
     *设备类型 1 手机 2 平板 3 OTT 终端 4 PC 9 其他。注：
     * OTT 终端包括互联网电视和电视机顶盒
     */
    private Integer deviceType;
    /**
     * 安卓设备的 imei 号明文，长度<=16 位，数字或字符,优先
     * 取 imei；如果没有，则填写 meid；如果 meid 没有则留
     * 空。当 os 为 android 时， imei、imeiMd5 作为必选字
     * 段，可以二选一。其中 imei 字段传输明文值
     * 根据Android版本问题，imei和oaid相关参数可以二选一
     */
    private String imei;
    /**
     * imei 使用 md5 加密，全大写的字符串串。当 os 为
     * android 时， imei、imeiMd5 作为必选字段，可以二选
     * 一。其中
     * imei 字段传输明⽂文值
     */
    private String imeiMd5;
    /**
     * 当 os 为 ios 设备时， idfa 字段为必填。 idfa 明文为 16 进
     * 制
     * 32 位⻓长度，按 8-4-4-4-12 的⻓长度分布
     */
    private String idfa;

    /**
     * 当设备为 IOS 时，idfaMd5 字段为必填，32 位小写
     */
    private String idfaMd5;
    /**
     * 当 os 为 android 时，可通过此字段传输安卓 id。值为 16
     * 位
     * 16 进制全大写字符串
     */
    private String androidId;
    /**
     * 当 os 为 android 时，此字段填充为 androidId 的 md5 值
     */
    private String androidIdMd5;
    /**
     * 当 os 为 android 时，此字段填充为手机的 oaid
     */
    private String oaid;
    /**
     * 当 os 为 android 时，此字段填充为手机的 oaidMd5 值
     */
    private String oaidMd5;
    /**
     * 设备品牌。deviceType 为 1 或 2 时，该字段必填，iOS 系统
     * 设备请统一填写为 Apple
     */
    private String brand;
    /**
     * 设备型号。deviceType 为 1 或 2 时，该字段必填
     */
    private String model;
    /**
     * 设备操作系统版本号。deviceType 为 1 或 2 时，该字段必填。android 系统请填 android，ios 系统请填 ios，其它系
     * 统请按实际情况填写
     */
    private String os;
    /**
     * 设备操作系统版本。deviceType 为 1 或 2 时，该字段必填
     */
    private String osVersion;
    /**
     * 设备运营商信息，1 中国移动 2 中国联通 3 中国电信 9
     * 其他，如果有多个运营商，请传第⼀一个即可。deviceType
     * 为 1 时，该字段必填
     */
    private Integer carrier;
    /**
     * 设备 mac 标识，大写明文(保留冒号)。
     */
    private String mac;
    /**
     * 设备 mac 标识的 md5 值。接口版本 2.5.3 及以后该字段必填
     */
    private String macMd5;
    /**
     * 请求的设备 ip。设备的公网 IP。校验规则：必须是公网IP，不允许传输类似 10 打头的内网 ip 或服务器器 ip
     */
    private String ip;
    /**
     * IP 的 MD5 值
     */
    private String ipMd5;
    /**
     * 设备的客户端 UA,传输设备的webview 标准 ua，优先使用userAgent，若传空，则使用 header 中的 userAgent
     */
    private String userAgent;
    /**
     * 地理理位置信息
     */
    private SanLiuLingGeoReq geo;
    /**
     * 设备横竖屏，1：竖屏，2：横屏。
     */
    private Integer orientation;
    /**
     * 设备宽度
     */
    private Integer screenWidth;
    /**
     * 设备⾼高度
     */
    private Integer screenHeight;
    /**
     * 系统启动标识，获取方法见附件 2.3.1
     */
    private String boot_mark;
    /**
     * 系统启动标识， 获取方法见附件 2.3.2
     */
    private String update_mark;
}
