package com.dezhong.adx.rtb.manager.guangdiantong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/30 12:05
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuangDianTongDeviceBeanReq {
    /**
     * 操作系统。不填将不返回广告，填写错误会影响流量变现效果。
     * 可能取值：
     * 1. ios(小写）
     * 2. android(小写）	操作系统。不填将不返回广告，填写错误会影响流量变现效果。
     */
    private String os;
    /**
     * os版本。不填将不返回广告，填写错误或填写unknown会影响流量变现效果。
     * 三段式或两段式版本号。如果获取不到，填写unknown(小写）。
     */
    private String os_version;
    /**
     * 设备型号。不填将不返回广告，填写错误或填写unknown会影响流量变现效果。
     * 1. android设备:可调用系统接口android.os.Build.MODEL直接获得。
     * 2. ios设备：系统接口返回值。
     * 注意：早期版本文档要求对系统接口返回原始值做转换，映射表见附录ios设备型号取值列表。如果流量已经接入腾讯广告联盟并做了转换，可以保持现状。但映射表不再更新，对在映射表中查不到映射值的流量（ios系统新版本流量），请填系统接口返回原始值。
     * 3. 如果获取不到，填写unknown(小写）。
     */
    private String model;
    /**
     * 设备厂商。安卓设备不填将不返回广告，填写错误或填写unknown会影响流量变现效果。
     * 1. android设备：可调用系统接口android.os.Build.MANUFACTURER直接获得。如果获取不到，填写unknown(小写）。
     * 2. ios设备：无需填写。
     */
    private String manufacturer;
    /**
     * 设备类型。不填将不返回广告，填写错误或填写unknown会影响流量变现效果。
     * 可能取值：
     * 0 – 未知
     * 1 – 手机（包括iTouch）
     * 2 – 平板
     */
    private Integer device_type;
    /**
     * 设备竖屏状态时的屏幕宽。取设备物理像素。
     */
    private Integer screen_width;
    /**
     * 设备竖屏状态时的屏幕高。取设备物理像素。
     */
    private Integer screen_height;
    /**
     * APP横竖屏。
     * 激励视频广告位该参数为必填。
     * 可能取值：
     * 0 - 竖屏
     * 90 - 横屏
     */
    private Integer orientation;
    /**
     * android设备的imei，保留原始值。在能取到的情况下必须填写，不填写或填写错误会严重影响流量变现效果。
     * 仅限安卓设备
     */
    private String imei;
    /**
     * android设备的imei（如果出现字母，转为小写），取md5sum摘要，摘要小写，32位。例如：imei为100000239060471，则该参数应填写md5(100000239060471)=df895d8ed25548b603fddf94fecdd7cc。该参数用来替补imei，两者传其一即可，强烈建议优先填写imei。
     * 32个字符，仅限安卓设备
     */
    private String imei_md5;
    /**
     * android设备的Android ID，保留原始值。在能取到的情况下必须填写，不填写或填写错误会影响流量变现效果。
     * 32个字符，仅限安卓设备
     */
    private String android_id;
    /**
     * 	android设备的Android Advertising ID，保留原始值。大陆大部分设备无法获取，在保证取值正确有效的前提下填写，后续腾讯广告联盟会将其用于定向优化。
     * 	36个字符，仅限安卓设备
     */
    private String android_id_md5;
    /**
     * android设备的OAID，保留原始值，部分厂商部分安卓系统版本提供，MSA官方链接为：http://msa-alliance.cn/
     * 	仅限安卓设备
     */
    private String android_ad_id;
    /**
     * ios设备的idfa，保留原始值。不填将不返回广告，填写错误会严重影响流量变现效果。
     * 36个字符，仅限ios设备
     */
    private String oaid;
    /**
     * 	ios设备的idfa（如果出现字母，转为大写），取md5sum摘要，摘要小写，32位。该参数用来替补idfa，两者传其一即可，强烈建议优先填写idfa。
     * 	32个字符，仅限ios设备
     */
    private String idfa;
    /**
     * ios设备的idfa（如果出现字母，转为大写），取md5sum摘要，摘要小写，32位。该参数用来替补idfa，两者传其一即可，强烈建议优先填写idfa。
     * 32个字符，仅限ios设备
     */
    private String idfa_md5;
    /**
     * 设备启动时间（秒）
     */
    private String device_start_sec;
    /**
     * 国家
     */
    private String country;
    /**
     * 语言
     */
    private String language;
    /**
     * 设备名称的MD5值
     */
    private String device_name_md5;
    /**
     * 设备machine值
     */
    private String hardware_machine;
    /**
     * 设备model值
     */
    private String hardware_model;
    /**
     * 物理内存
     */
    private String physical_memory_byte;
    /**
     * 硬盘大小
     */
    private String harddisk_size_byte;
    /**
     * 系统更新时间
     */
    private String system_update_sec;
    /**
     * 时区
     */
    private String time_zone;
    /**
     * 微信内部SDK版本，详见附录微信小程序/小游戏广告处理逻辑
     */
    private Long wx_api_ver;
    /**
     * 是否已安装微信，详见附录微信小程序/小游戏广告处理逻辑
     */
    private Boolean wx_installed;
    /**
     * 微信open SDK版本，详见附录微信小程序/小游戏广告处理逻辑
     */
    private String opensdk_ver;
    /**
     * ios caid
     */
    private String qaid;
    /**
     * caid版本号
     */
    private String qaid_version;

    private List<GuangDianTongMultiBeanReq> multi_qaid;
}
