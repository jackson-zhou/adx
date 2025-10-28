package com.dezhong.adx.rtb.manager.xingyunnew.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2023/8/28 11:38.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XingYunNewReq extends BasicBidRequest {
    /**
     * 请求id，最⼤32位字符串
     * 调⽤⽅⾃⾏⽣成，需全局唯⼀
     */
    private String req_id;
    /**
     * 接⼝版本，当前是
     * 1.3.7
     */
    private String version;
    /**
     * 拼多多设备指纹
     */
    private String paid;
    /**
     *设备的imei(安卓需要)
     */
    private String imei;
    /**
     *设备的oaid(安卓需要)
     */
    private String oaid;
    /**
     *设备的imei md5值(安卓需要)
     */
    private String imei_md5;
    /**
     *设备的oaid md5值(安卓需要)
     */
    private String oaid_md5;
    /**
     *设备的android_id(安卓需要)
     */
    private String android_id;
    /**
     *设备的android_id md5(安卓需要)
     */
    private String android_id_md5;
    /**
     *设备的idfa    (ios需要)， 对于ios的imei、imei_md5、caid、idfv⾄少有⼀个必填， 可同时存在，优先级
     * ：imei>caid>idfv； 安卓和ios只需传⼀个
     * imei
     */
//    private String idfa;
    /**
     * 设备的caid(ios需要)
     */
    private String caid;
    /**
     *设备的idfv(ios需要)
     */
    private String idfv;
    /**
     *设备的idfa md5值(ios
     * 需要)
     */
//    private String idfa_md5;
    /**
     *设备的idfv md5(ios需要)
     */
    private String idfv_md5;
    /**
     *open_udid(ios需要)
     */
    private String openudid;
    /**
     *open_udid md5值
     * (ios需要)
     */
    private String openudid_md5;
    /**
     *应⽤名称
     */
    private String app_name;
    /**
     *应⽤包名
     */
    private String app_package;
    /**
     *应⽤版本号
     */
    private String app_version;
    /**
     * 设备外⽹的ip地址
     */
    private String ip;
    /**
     * 设备实际User-Agent 值，WebviewUA
     */
    private String user_agent;
    /**
     * 设备mac地址(取不到传'02:00:00:00:00:00')
     */
    private String mac;
    /**
     * 设备型号名称
     */
    private String model;
    /**
     * 设备品牌名称
     */
    private String brand;
    /**
     * 设备操作系统类型
     */
    private String os_type;
    /**
     * 设备操作系统版本
     */
    private String os_version;
    /**
     * 设备宽度
     */
    private Integer device_width;
    /**
     * 设备⾼度
     */
    private Integer device_height;
    /**
     * 素材宽度（视频、图
     * ⽚），不传则按⼴告位宽度
     */
    private Integer width;
    /**
     * 素材⾼度（视频、图
     * ⽚），不传则按⼴告位⾼度
     */
    private Integer height;
    /**
     *视频类型，不传则不限制
     */
    private List<String> video_type;
    /**
     *视频最⼩⻓度，不传则不限制
     */
    private Integer min_duration;
    /**
     *视频最⼤⻓度，不传则不限制
     */
    private Integer max_duration;
    /**
     *视频⽀持的最⼤体积
     * （KB）
     */
    private Integer max_length;
    /**
     *设备屏幕图像密度， 参考
     */
    private Integer dpi;
    /**
     *设备屏幕物理像素密度，参考
     */
    private Float density;
    /**
     *国际移动⽤户识别码，储存在SIM中
     */
    private String imsi;
    /**
     * ⼿机运营商代号
     * 46000、46002、46007(移动)；
     * 46001、46006(联通)；46003、
     * 46005(电信)；未知传空字符串
     */
    private String network;
    /**
     * 设备联⽹类型
     */
    private String connection_type;
    /**
     * 地理位置经度
     */
    private Float longitude;
    /**
     * 地理位置纬度
     */
    private Float latitude;
    /**
     * 所处城市编码
     */
    private String city;
    /**
     * 区县编码
     */
    private String region;
    /**
     * ⽤户性别
     */
    private Integer user_gender;
    /**
     * ⽤户年龄
     */
    private Integer user_age;
    /**
     * 设备的名称(*的
     * iPhone)；(ios必填)
     */
    private String sys_name;
    /**
     *设备操作系统时区；
     * (ios必填)
     */
    private String sys_time_zone;
    /**
     * 国家
     */
    private String sys_country;
    /**
     * 语⾔
     */
    private String sys_language;
    /**
     * 设备型号
     */
    private String sys_hardware_version;
    /**
     * iOS设备内部代号
     */
    private String sys_hardware_model;
    /**
     *设备开机时间(秒)；
     * (ios必填)
     */
    private String sys_boot_time;
    /**
     *设备距离上次更新时间(秒)；(ios必填)
     */
    private String sys_update_time;
    /**
     *设备运⾏内存，单位：GB；(ios必填)
     */
    private Integer sys_memory_size;
    /**
     *设备存储空间，单位：GB；(ios必填)
     */
    private Integer sys_disk_size;
    /**
     *设备cpu核数；(ios必填)
     */
    private Integer sys_cpu_num;
    /**
     *设备cpu频率，单位：
     * GHz；(ios必填)
     */
    private Float sys_cpu_freq;
    /**
     *设备idfa授权策略状态；(ios必填)
     */
    private Integer sys_idfa_policy;
    /**
     *设备当前充电状态；
     * (ios必填)
     */
    private Integer sys_battery_status;
    /**
     *设备当前充电状态；
     * (ios必填)
     */
    private Integer sys_battery_power;
    /**
     *设备鸿蒙系统内核版本(华为必填)
     */
    private String hw_hms;
    /**
     * 应⽤商店版本号(vivo/
     * 华为机型必传)
     */
    private String appstore_version;
    /**
     * 系统启动标识，原值传输，取值参⻅附录
     */
    private String boot_mark;
    /**
     * 系统更新标识，原值传输，取值参⻅附录
     */
    private String update_mark;
    /**
     * 客户端已安装应⽤包名列表
     */
    private List<String> app_list;
    /**
     * 底价明⽂，单位为分 (竞价模式必填)；判断是否为竞价模式，请联系商务
     */
    private Integer bid_floor;
}
