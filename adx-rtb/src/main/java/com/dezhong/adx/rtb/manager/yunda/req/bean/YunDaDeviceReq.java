package com.dezhong.adx.rtb.manager.yunda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/5/8 11:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YunDaDeviceReq {
    /**
     * 浏览器UA
     */
    private String ua;
    /**
     * 操作系统 Android/iOS
     */
    private String os;
    /**
     * 操作系统版本号
     */
    private String osv;
    /**
     * 0—手机，1—平板，2—PC，3=tv/户外设备
     */
    private Integer devicetype;
    /**
     * 网 络 类 型 ， 0= 未 知 ， 1=wifi ，
     * 2=2g,3=3g,4=4g,5=5g,10=ethernet,1 1=其他
     */
    private Integer connectiontype;
    /**
     * 运营商,0:未识别；1：中国移动；2：
     * 中国联通：3：中国电信；未识别状态会影响广告填充以及变现
     */
    private Integer carrier;
    /**
     * 屏幕方向，0=未知，1=竖屏,2=横屏
     */
    private Integer orientation;
    /**
     * 屏幕宽度
     */
    private Integer sw;
    /**
     * 屏幕高度
     */
    private Integer sh;
    /**
     * 设备品牌,，iOS 系统设备请统一填写
     * 为 Apple
     */
    private String brand;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 屏幕密度
     */
    private Float density;
    /**
     * 当 os 为Android 时， imei 作为必
     * 选字段，imei 字段传输明⽂文值
     */
    private String imei;
    /**
     * 当 os 为Android 时， oaid作为必选
     * 字段,传输明⽂文值
     */
    private String oaid;
    /**
     * 当 os 为Android 时， androidid作为必选字段，传输明⽂文值
     */
    private String androidid;
    /**
     * 当 os 为 ios 设备时， idfa 字段为必填。 idfa 明文为 16 进制
     * 32 位⻓长度，按 8-4-4-4-12 的⻓长
     * 度分布
     */
    private String idfa;
    /**
     * 当 os 为 ios 设备时， idfv字段为必填。 明文传输
     */
    private String idfv;
    /**
     * 设备 mac 标识，大写明文(保留冒号)。
     */
    private String mac;
    /**
     * 地理位置信息
     */
    private YunDaGeoReq geo;
    /**
     * 请求的设备 ip。设备的公网 IP。校验规则：必须是公网
     * IP，不允许传输类似 10 打头的内网
     * ip 或服务器器 ip
     */
    private String ip;
    /**
     * HMS Core 版本号，实现被推广 应用的静默安装依赖 HMS Core能力。 华为设备必填。 verCodeOfHms >= 50200100 ,
     * 获取方法详见附录4.2
     */
    private String verCodeOfHms;

    /**
     * 应用市场版本号。与下载类广告 的转化路径有关。 华为设备必填。verCodeOfAG >= 110002000
     * 获取方法详见附录4.2
     */
    private String verCodeOfAG;
    /**
     * 系统启动标识，获取方法见附录2.1
     */
    private String boot_mark;
    /**
     * 系统启动标识， 获取方法见附录2.2
     */
    private String update_mark;
    /**
     * 制造厂商
     */
    private String mark;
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
     * 设备machine值,获取方法见附录2.4
     */
    private String hardware_machine;
    /**
     * 设备model值,获取方法见附录2.3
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
     * 硬件型号,获取方法见附录2.3
     */
    private String hwmodel;
    /**
     * 系统型号,获取方法见附录2.4
     */
    private String hwmachine;
    /**
     * 硬件型号版本，例如 iPhone5S 中的5S
     */
    private String hwv;
    /**
     * 表示以像素每英寸表示的屏幕尺寸
     */
    private Integer ppi;
    /**
     * 机器类型，IPad，模拟器
     */
    private String machinetype;
    /**
     * 是否越狱，0:否，1:是
     */
    private String jailbreak;
    /**
     * idfa的md5加密
     */
    private String idfamd5;
    /**
     * oaid的md5加密
     */
    private String oaidmd5;
    /**
     * imei的md5加密
     */
    private String imeimd5;
    /**
     * androidid的md5加密
     */
    private String androididmd5;
    /**
     * mac的md5加密
     */
    private String macmd5;
    /**
     * android接口级别
     */
    private Integer api_level;
    /**
     * 设备初始化时间（影响效果 归因，推荐
     * 填写）
     */
    private String birth_time;
}
