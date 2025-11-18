package com.dezhong.adx.rtb.manager.yixin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/20 18:21
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YiXinAdRequestDeviceReq {
    /**
     * 设备类型 0未知 1PC 2Phone 3Pad
     */
    private String type;
    /**
     * User Agent
     */
    private String ua;
    /**
     * ip
     */
    private String ip;
    /**
     * 品牌名称
     */
    private String brand;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 终端操作系统 0未知 1IOS 2Android 3MAC 4Windows
     */
    private String os;
    /**
     * 系统版本
     */
    private String os_version;
    /**
     * ⽹络类型 0-未知 1-wifi 2-2G 3-3G 4-4G 5-5G
     */
    private Integer network;
    /**
     * 屏幕宽度
     */
    private Integer sw;
    /**
     * 屏幕⾼度
     */
    private Integer sh;
    /**
     * 屏幕分辨率
     */
    private Double sa;
    /**
     * 设备屏幕密度
     */
    private Integer sppi;
    /**
     * 屏幕⽅向 0未知 1竖屏 2横屏 3⽅屏
     */
    private Integer ori;
    /**
     * 运营商 0未知 1中国移动 2中国电信 3中国联通
     */
    private Integer operator;
    /**
     * 移动⽹号 中国移动 00,02,07,20 中国联通 01,06 中国电信
     * 03,05,13,14
     */
    private String mnc;
    /**
     * 国家类型 中国460
     */
    private String mcc;
    /**
     * 国家代号 如cn
     */
    private String iso;
    /**
     * 制造商名称
     */
    private String maker;
    /**
     * 是否⽀持js 0不⽀持 1⽀持
     */
    private Integer js;
    /**
     * 设备IMSI
     */
    private String imsi;
    /**
     * 安卓系统启动标识
     */
    private String boot_mark;
    /**
     * 安卓系统更新标识
     */
    private String update_mark;
    /**
     * 纬度
     */
    private String lat;
    /**
     * 精度
     */
    private String lon;
    /**
     * 设备⼴告 id，AdvertisingID，该参数仅针对海外媒体流量
     */
    private String aaid;
    /**
     * 中国⼴告协会互联⽹⼴告标识（CAID)
     */
    private String caid;
    /**
     * 位置信息，GPS 或者⽹络位置，经纬度逗号分隔（经度在 * 前， 纬度在后），WGS-84 坐标系
     */
    private String ll;
    /**
     * 经纬度精确度，单位：⽶。若当前获取的 ll（位置信息）为  * ⼩数点后 3 位/4 位⼩数，则填为 100 ⽶/10 ⽶，以此类推
     */
    private String lla;
    /**
     * 获取位置信息的时间与发起⼴告请求的时间差，单位为分钟
     */
    private String llt;
    /**
     * 定位所⽤的 provider，n(network) 为⽹络定位，g(gps) 为 * gps 定位,p(passive) 为其他 app ⾥⾯的定位信息，f(fused) * 为系统返回的最佳定位
     */
    private String llp;
    /**
     * wifi 信息，⽤户将当前连接或者附近的 wifi 的 ssid 和 mac * 传送过来，⾮当前连接⽆法获取 mac，格式上，第⼀个参 * 数为当前 wifi 的 mac，第⼆个为当前 wifi 的 ssid，第 * 三个以后就是其他⽹络的 mac 和 ssid，参数以逗号分隔， * 如： ac:f7:f3:a4:bc:5a，NetEase，ac:f7:f3:a4:bc:5a，liaofan， * ac:f7:f3:a4:bc:5a
     */
    private String wifi;
    /**
     * 已安装APP包名
     */
    private List<String> app_package_name;
    /**
     * 安卓设备 imei 、imei_md5、oaid ⾄少填⼀个
     */
    private String imei;
    /**
     * imei md5
     */
    private String imei_md5;
    /**
     * OS设备 idfa、idfa_md5 ⾄少填⼀个
     */
    private String idfa;
    /**
     * idfa md5
     */
    private String idfa_md5;
    /**
     * IOS设备idfv
     */
    private String idfv;
    /**
     * 安卓OAID
     */
    private String oaid;
    /**
     * oaid md5
     */
    private String oaid_md5;
    /**
     * PC端SN
     */
    private String sn;
    /**
     * Android ID
     */
    private String anid;
    /**
     * anid md5
     */
    private String anid_md5;
    /**
     * 设备mac地址
     */
    private String mac;
    /**
     * mac md5
     */
    private String mac_md5;


    /** 安卓系统版本号，安卓API等级。示例：23。av>= 29 时，视为安卓系统为AndroidQ及以上 */
    private Integer android_version;
    /** vivo系统ROM版本号，⽆法获取可填写unknow */
    private String sys_version;
    /** 开机时⻓ */
    private Long elapse_time;
    /** 设备启动时间，单位：秒，示例："1600607106"（⼴点通/穿⼭甲预算必传） */
    private String device_start_sec;
    /** 设备名称的MD5值，取⼩写16进制的结果，⻓度为32个字节,示例："e910dddb2748c36b47fcde5dd720eec1"（⼴点通预算必传） */
    private String device_name_md5;
    /** 设备machine值，取值对⻬device对象的model字段,示例："iPhone10,3"（⼴点通预算必传） */
    private String device_machine;
    /** 物理内存，单位：字节,示例："4047224832"（⼴点通/穿⼭甲预算必传） */
    private String physical_memory;
    /** 硬盘⼤⼩，单位：字节,示例："127938088960"（⼴点通/穿⼭甲预算必传） */
    private String harddisk_size;
    /** 系统更新时间，单位：秒（保留6位⼩数),示例："1595214620.383940"（⼴点通/穿⼭甲预算必传） */
    private String system_update;
    /** 设备model值,示例："D22AP"（⼴点通预算必传） */
    private String hardware_model;
    /** 设备的语⾔设置,示例:"zh"（⼴点通预算必传） */
    private String language;
    /** 时区,示例："28800",28800代表相对于GMT/UTC时间偏移的秒数（⼴点通预算必传） */
    private String time_zone;
    /** ⼿机ROM的版本，如获取不到可传空（穿⼭甲预算必传） */
    private String rom_version;
    /** 系统编译时间，⼿机ROM的编译时间，如获取不到可传空（穿⼭甲预算必传） */
    private String sys_compiling_time;
    /** CPU数⽬，如“4”（穿⼭甲预算必传） */
    private Integer cpu_num;



}














