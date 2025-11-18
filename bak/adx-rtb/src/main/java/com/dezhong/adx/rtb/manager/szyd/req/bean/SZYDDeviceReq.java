package com.dezhong.adx.rtb.manager.szyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/1/3 9:06.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SZYDDeviceReq {
    /**
     * "操作系统，1 :Android, 2: ios
     */
    private Integer os;
    /**
     *操作系统硬件版本， Android API 等级（例如：28）
     */
    private String osv;
    /**
     * Android 设备的 IMEI
     */
    private String did;
    /**
     * "Android 设备的 IMEI 使⽤ MD5 后的值
     */
    private String didmd5;
    /**
     * "Android 设备的 IMEI 使
     * ⽤ SHA1 后的值"
     */
    private String didsha1;
    /**
     * "Android 设备的 OAID 明
     * ⽂"
     */
    private String oid;
    /**
     * "Android 设备的 OAID 使
     * ⽤MD5后的值"
     */
    private String oidmd5;
    /**
     * Android 设备 Android ID
     */
    private String dpid;
    /**
     * Android 设备 Android ID使⽤ MD5 后的值
     */
    private String dpidmd5;
    /**
     * Android 设备 Android ID使⽤ SHA1 后的值
     */
    private String dpidsha1;
    /**
     * iOS 设备的 IDFA，需⼤写
     */
    private String ifa;
    /**
     * iOS设备的IDFA使⽤MD5后的值
     */
    private String ifamd5;
    /**
     * 设备 IP 地址
     */
    private String ip;
    /**
     * 设备 IPv6 地址
     */
    private String ipv6;
    /**
     * User Agent，需使⽤系统 webview 的 ua
     */
    private String ua;
    /**
     * 设备链接类型，可选值参考附录
     */
    private Integer connectiontype;
    /**
     * 设备类型，可选值参考附录
     */
    private Integer devicetype;
    /**
     * 设备制造商（例如： HUAWEI）
     */
    private String make;
    /**
     * "设备硬件型号，品牌号
     * （例如：honor）"
     */
    private String model;
    /**
     * 硬件型号版本（例如： FRD-AL00）
     */
    private String hwv;
    /**
     * 运营商名称，可选值参考附录
     */
    private Integer carrier;
    /**
     *设备 MAC 地址的 MD5 后的值
     */
    private String macmd5;
    /**
     *设备 MAC 地址的 SHA1后的值
     */
    private String macsha1;
    /**
     *设备 MAC 地址的 原值
     */
    private String mac;
    /**
     *屏幕的物理⾼度，单位： px
     */
    private Integer h;
    /**
     *屏幕的物理宽度，单位： px
     */
    private Integer w;
    /**
     *每英⼨像素个数，单位： ppi
     */
    private Integer ppi;
    /**
     *设备的位置信息
     */
    private SZYDGeoReq geo;
    /**
     *⽆线⽹ ssid 名称
     */
    private String ssid;
    /**
     *wifi 路由器的 Mac 地址
     */
    private String wifi_mac;
    /**
     *⼿机 ROM 版本
     */
    private String rom_version;
    /**
     *⽤⼾已安装的app
     */
    private List<String> installed_app;
    /**
     *系统更新标识
     */
    private String update_mark;
    /**
     *ios系统更新时间
     */
    private String update_time;
    /**
     *系统启动标识
     */
    private String boot_mark;
    /**
     *ios系统启动时间
     */
    private String boot_time;
    /**
     *"系统编译时间 getLong(“ro.build.date
     * .utc”) * 1000"
     */
    private String sys_compiling_time;
    /**
     *设备启动时间
     */
    private String birth_time;
    /**
     *拼多多设备ID
     */
    private String paid_1_4;
    /**
     *华为安卓设备的 HMS Core的版本号，保留原始
     */
    private String hms_ver;
    /**
     * "华为安卓设备的 AG（应
     * ⽤市场）的版本号，保留原始值"
     */
    private String hwag_ver;
    /**
     * Caid 原值
     */
    private String caid;
    /**
     * Caid md5 值
     */
    private String caid_md5;
    /**
     * Caid 的版本
     */
    private String caid_version;

}
