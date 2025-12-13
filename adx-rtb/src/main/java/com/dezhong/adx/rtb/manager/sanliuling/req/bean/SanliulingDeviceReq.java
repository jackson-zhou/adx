package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Device Object - 设备信息对象
 * 媒体能够提供的系统设备信息
 * ▼ 2.3 Device Object详述
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingDeviceReq {

    /**
     * DeviceId对象列表，建议尽可能多填写几个，ios非必须传递
     * Imei for android
     * Idfa、idfa for ios
     */
    private List<SanliulingDeviceIdReq> device_id;

    /**
     * 操作系统类型
     * 类型：int
     * 必填：Y
     * 描述：操作系统类型。取值范围：
     * 0(OS_UNKNOWN-未知)、1(OS_IOS-IOS)、2(OS_ANDROID-Android)、3(OS_WP-Windows Phone)
     * 示例：2
     */
    private Integer os_type;

    /**
     * 操作系统版本号
     * 类型：string
     * 必填：Y
     * 描述：操作系统版本号
     * 示例：4.2
     */
    private String os_version;

    /**
     * 设备品牌
     * 类型：string
     * 必填：Y
     * 描述：设备品牌
     * 示例：Meizu
     */
    private String brand;

    /**
     * 设备型号
     * 类型：string
     * 必填：Y
     * 描述：设备型号
     * 示例：M351
     */
    private String model;

    /**
     * 设备类型
     * 类型：int
     * 必填：Y
     * 描述：设备类型。取值范围：
     * 0(UNKNOWN-未知)、1(TABLET-平板)、2(PHONE-手机)、3(PC-电脑)
     */
    private Integer device_type;

    /**
     * 设备设置语言
     * 类型：string
     * 必填：Y
     * 描述：设备设置语言
     * 示例：zh-Hans-CN
     */
    private String language = "zh-Hans-CN";

    /**
     * 国家
     * 类型：string
     * 必填：N
     * 描述：国家
     * 示例：CN
     */
    private String country = "CN";

    /**
     * 设备屏幕的宽度
     * 类型：int32
     * 必填：Y
     * 描述：设备屏幕的宽度，以像素为单位，与密度无关
     */
    private Integer screen_width;

    /**
     * 设备屏幕的高度
     * 类型：int32
     * 必填：Y
     * 描述：设备屏幕的高度，以像素为单位，与密度无关
     */
    private Integer screen_height;

    /**
     * 屏幕密度
     * 类型：double
     * 必填：Y
     * 描述：屏幕密度(DPI与160的比值)，默认值2
     */
    private Double screen_density;

    /**
     * 屏幕朝向
     * 类型：int
     * 必填：N
     * 描述：屏幕朝向。取值范围：
     * 0(SCREEN_ORIENTATION_UNKNOWN-未知)、1(SCREEN_ORIENTATION_PORTRAIT-竖屏)、2(SCREEN_ORIENTATION_LANDSCAPE-横屏)
     */
    private Integer screen_orientation;

    /**
     * 是否越狱/ROOT
     * 类型：bool
     * 必填：N
     * 描述：当前设备是否越狱(或ROOT)，默认值false
     */
    private Boolean jailbreak = false;

    /**
     * 系统API版本
     * 类型：string
     * 必填：N
     * 描述：系统Api版本，例如：27->安卓10
     */
    private String os_api_level;

    /**
     * 系统所在时区
     * 类型：string
     * 必填：N
     * 描述：系统所在时区
     * 示例：0
     */
    private String ostimezone;

    /**
     * 系统开机时间戳
     * 类型：string
     * 必填：N
     * 描述：系统开机时间戳，单位秒
     */
    private String start_up_time;

    /**
     * 系统编译时间戳
     * 类型：string
     * 必填：N
     * 描述：系统编译时间戳，单位秒
     */
    private String sys_cpm_time;

    /**
     * 系统版本更新时间戳
     * 类型：string
     * 必填：N
     * 描述：系统版本更新时间戳，单位秒
     */
    private String mb_time;

    /**
     * 磁盘总空间
     * 类型：int64
     * 必填：N
     * 描述：磁盘总空间，单位字节
     */
    private Long disk_total;

    /**
     * 内存总空间
     * 类型：int64
     * 必填：N
     * 描述：内存总空间，单位字节
     */
    private Long mem_total;

    /**
     * 系统更新标识
     * 类型：string
     * 必填：N
     * 描述：系统更新标识，原值传输
     */
    private String update_mark;

    /**
     * 系统启动标识
     * 类型：string
     * 必填：N
     * 描述：系统启动标识，原值传输
     */
    private String boot_mark;

    /**
     * WiFi路由MAC地址
     * 类型：string
     * 必填：N
     * 描述：wifi路由mac地址，可能以mac进行上报，暂未分开
     */
    private String wifi_mac;

    /**
     * 广协CAID列表
     * 类型：List of object
     * 必填：N
     * 描述：广协caid列表。若存在多个版本的caid，请全部传送
     * 见Caid对象
     */
    private List<SanliulingCaidReq> caid;

    /**
     * iOS设备名称MD5
     * 类型：string
     * 必填：N
     * 描述：ios设备名称md5，ios上报
     */
    private String device_name_md5;

    /**
     * iOS设备machine
     * 类型：string
     * 必填：N
     * 描述：ios设备machine，ios上报
     */
    private String machine;

    /**
     * Android设备默认应用商店版本号
     * 类型：string
     * 必填：N
     * 描述：android设备默认的应用商店的版本号，andro上报
     */
    private String appstorevc;

    /**
     * 设备首次激活使用的时间
     * 类型：string
     * 必填：N
     * 描述：设备首次激活使用的时间
     */
    private String devinitime;

    /**
     * 制造商
     * 类型：string
     * 必填：Y
     * 描述：制造商
     */
    private String manufacture;
}