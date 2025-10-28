package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErDeviceReqBean {
    /*	必填	设备类型 1：手机(含iTouch) 2：平板 3：智能电视 4：户外屏幕	1*/
    private Integer device_type;
    /*	必填	操作系统 1：ANDROID 2：IOS	1*/
    private Integer os_type;
    /*	必填	操作系统版本信息*/
    private RuiDiFuErOsVersionReqBean os_version;
    /*	必填	设备厂商名称	HUAWEI*/
    private String vendor;
    /*	必填	设备品牌	honor*/
    private String brand;
    /*	必填 设备型号	iPhone10,3； ALP-AL00*/
    private String model;
    /*	必填	设备屏幕尺寸信息*/
    private RuiDiFuErScreenSizeReqBean screen_size;
    /*	必填	设备浏览器 UA*/
    private String user_agent;
    /*	选填	设备横竖屏，默认为竖屏 1：横屏，2：竖屏	1*/
    private Integer orientation;
    /*	必填	设备唯一标识对象*/
    private RuiDiFuErUdidReqBean udid;
    /*	必填	屏幕像素密度	460*/
    private Integer ppi;
    /*	必填	屏幕分辨率 安卓参考:DisplayMetrics.density	3.0 iOS 参考:UIScreen.scale*/
    private Double density;
    /*	必填	设备ROM 版本，如获取不到可不传*/
    private String rom_version;
    /*	e	必填	系统编译时间(ro.build.date.utc)，精确至毫秒	1611822793000*/
    private Long sys_compiling_tim;
    /*	选填	用户设备 HTTP 请求头中的 referer 字段*/
    private String referer;
    /*	必填	国家编码(ISO-3166-1/alpha-2)	CN*/
    private String country;
    /*	必填	设备语言(ISO-639-1/alpha-2)	zh*/
    private String language;
    /*	必填 系统所在时区	Asia/Shangh ai*/
    private String timezone;
    /*	必填	设备开机时间(秒级时间戳)，小数点后保留 6 位，IOS 系统必填	1595643553.486691*/
    private String startup_time;
    /*	必填	手机名称，IOS 系统必填	张的iphone*/
    private String phone_name;
    /*	必填	手机内存总空间(单位：字节)，IOS 系统必填	3955589120*/
    private Long mem_total;
    /*	必填	手机磁盘总空间(单位：字节)，IOS 系统必填	63900340224*/
    private Long disk_total;
    /*	必填	系统更新时间(秒级时间戳)，小数点后保留 6 位，IOS 系统必填	1595214620.383940*/
    private String mb_time;
    /*	必填	设备 model，IOS 系统必填	D22AP*/
    private String mode_code;
    /*	必填	广告标识授权情况，是否允许获取 IDFA，仅 IOS 系统填写 0：未确定 1：受限制 2：被拒绝 3：授权	3*/
    private Integer auth_status;
    /*	必填	设备CPU 个数，IOS 系统必填	4*/
    private Integer cpu_num;
    /*	必填	电池充电状态，IOS 系统必填 Unkow：未知 Unplugged：不充电 Charging：充电Full：满电	Full*/
    private String battery_status;
    /*	必填	电池电量百分比，IOS 系统必填	60*/
    private Integer battery_power;
    /*	必填	手机CPU 频率，单位：GHz, IOS 系统必填	2.2*/
    private Double cpu_frequency;
    /*	选填 设备硬件版本	iPhone5S 中的 5S*/
    private String hwv;
    /*	选填	安卓 API 等级(iOS 不填)	28*/
    private Integer api_level;
    /*	选填	应用商店版本号*/
    private String storever;
    /*	选填	华为 hms 版本号*/
    private String hmsver;
    /*	必填*/
    private String boot_mark;
    /*	必填*/
    private String update_mark;
}
