package com.dezhong.adx.rtb.manager.yangyang.req.bean;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@Builder
public class YangYangDeviceReqBean {
    /*	是	移动端访问时的User-Agent信息，务必是合理有效的浏览器代理信息*/
    private String ua;
    /*	是	定位信息，目前仅支持中国大陆的地区，海外地区暂不支持*/
    private YangYangGeoReqBean geo;
    /*	是	pv4地址，公网IP地址，一定不能是内网IP，且该地址务必一定是移动客户端的网络地址，与ipv6不可同时为空*/
    private String ipv4;
    /*	否	ipv6地址，公网IP地址，一定不能是内网IP，且该地址务必一定是移动客户端的网络地址，与ipv4不可同时为空*/
    private String ipv6;
    /*	是	设备类型；0：未知；1：PC；2：苹果手机APP；3：苹果平板APP；4：苹果手机H5；5：苹果平板H5；6：安卓手机APP；7：安卓平板APP；8：安卓手机H5；9：安卓平板H5*/
    private Integer device_type;
    /*	否	referer信息，当device_type = 1/4/5/8/9 时有值*/
    private String refer;
    /*	否	cookie信息，当device_type = 1/4/5/8/9 时有值*/
    private String cookie;
    /*	否，建议有	设备生产商，一个媒体一个设备不应该存在采集信息不一致问题，包括：大小写；如：Apple、Xiaomi、Samsung*/
    private String made_in;
    /*	否，建议有	设备品牌*/
    private String brand;
    /*	否，建议有	设备型号，一个媒体一个设备不应该存在采集信息不一致问题，包括：大小写；如：iPhone*/
    private String model;
    /*	否，建议有	设备硬件型号版本；如：iPhone 5S 中的5S*/
    private String hww;
    /*	否，建议有	设备型号；如：iPhone7*/
    private String hw_machine;
    /*	是	操作系统；1：IOS；2：Android；3：Windows Phone；4：PC；5：其他*/
    private Integer os;
    /*	否，建议有	设备型号代码，IOS操作系统必传，；如：D22AP*/
    private String model_code;
    /*	否，建议有	操作系统版本名称，如：1.0.1/1.0.1等，格式务必合理有效*/
    private String os_version;
    /*	否，建议有	操作系统版本号，例如：25*/
    private Integer os_version_code;
    /*	否，建议有	手机ROM版本*/
    private String rom_version;
    /*	否，建议有	手机系统的编译时间（时间戳）*/
    private String os_com_time;
    /*	否，建议有	手机系统的更新时间（时间戳）*/
    private String os_update_time;
    /*	否，建议有	安卓Api-level，Android API Level（苹果流量可空）*/
    private String api_level;
    /*	是	屏幕分辨率高度；例如：1080*/
    private Integer rh;
    /*	是	屏幕分辨率宽度；例如：1920*/
    private Integer rw;
    /*	否，建议有	屏幕物理高度；例如：480*/
    private Integer sh;
    /*	否，建议有	屏幕物理宽度；例如：320*/
    private Integer sw;
    /*	否，建议有	分辨率值；例如：3.0；安卓参考：DisplayMetrics.density；苹果参考：UIScreen.scale；*/
    private Float density;
    /*	否，建议有	移动设备像素密度；例如：406*/
    private Integer ppi;
    /*	否，建议有	屏幕尺寸 例:4.7 , 5.5 单位:英寸*/
    private String screen_size;
    /*	否，建议有	苹果idfa，针对苹果设备时，该字段为必填项，idfa、caid不能同时为空*/
    private String idfa;
    /*	否，建议有	苹果idfa的md5值，针对苹果设备时，该字段为必填项*/
    private String idfa_md5;
    /*	否，建议有	苹果idfv，针对苹果设备时，该字段为必填项*/
    private String idfv;
    /*	否，建议有	苹果idfv的md5值，针对苹果设备时，该字段为必填项*/
    private String idfv_md5;
    /*	否，建议有	苹果caid，IOS14以上无法获取idfa则获取caid，针对苹果设备时，idfa、caid不能同时为空*/
    private String caid;
    /*	否，建议有	苹果caid的md5值，针对苹果设备时，该字段为必填项*/
    private String caid_md5;
    /*	否，建议有	安卓设备的IMEI信息，针对安卓设备时，该字段为必填项，安卓设备 imei、oaid不能同时为空*/
    private String imei;
    /*	否，建议有	安卓设备的IMEI的md5，针对安卓设备时，该字段为必填项*/
    private String imei_md5;
    /*	否，建议有	安卓设备的oaid信息，针对安卓设备时，该字段为必填项，安卓设备 imei、oaid不能同时为空*/
    private String oaid;
    /*	否，建议有	安卓设备的oaid的md5，针对安卓设备时，该字段为必填项*/
    private String oaid_md5;
    /*	否，建议有	android，针对安卓设备时，该字段为必填项*/
    private String android;
    /*	否，建议有	android的md5，针对安卓设备时，该字段为必填项*/
    private String android_md5;
    /*	否，建议有	MAC地址，安卓务必要获取到，不然不建议发请求；例如：02:00:00:00:00:00*/
    private String mac;
    /*	否，建议有	MAC地址的md5*/
    private String mac_md5;
    /*	是	运营商；移动：46000/46002/46007；联通：46001/46006；电信：46003/46005；铁通：46020*/
    private String operator;
    /*	是	网络类型；0：未知；1：wifi；2：2G；3：3G；4：4G；5：5G*/
    private Integer network;
    /*	否	OPENUDID，苹果设备为必填项*/
    private String open_udid;
    /*	否	设备序列号，Build.SERIAL*/
    private String serial_num;
    /*	否	标准的IMSI卡串信息，必须为460开头的，总长度不超过15位*/
    private String imsi;
    /*	否	屏幕方向；1：竖；2：横*/
    private Integer source_direction;
    /*	否	应用商店带点版本号名称；(vovi、小米、华为、oppo 等必传)；例如：8.2.9*/
    private String app_store_ver;
    /*	否	应用商店不带点版本号；(vovi、小米、华为、oppo 等必传)；例如：8*/
    private String app_store_ver_code;
    /*	否	wifi的SSID名称，获取不到可传空*/
    private String ssid;
    /*	否	WIFI的MAC地址，获取不到可传空*/
    private String wifi_mac;
    /*	否	是否越狱ROOT；0：否；1：是*/
    private Integer root;
    /*	否	CPU 数目，如“4” ，ios 尽可能回传，安卓可不填写 该字段*/
    private Integer cpu_num;
    /*	否	系统内存容量，单位 byte*/
    private String memory;
    /*	否	系统硬盘容量，单位 byte*/
    private String disk;
    /*	否	设备最近一次开机时间，IOS必传，秒级时间戳，小数点后保留6位，如：1595234650.347268*/
    private String boot_time;
    /*	否	手机名，如：XXX的iPhone*/
    private String phone_name;
    /*	否	当前设备时区，如：28800，iOS必传*/
    private String time_zone;
    /*	否	当前设备是否允许获取idfa；0：未确定，开发者尚未发起授权请求；1：受限制；2：被拒绝；3：已授权；iOS必传*/
    private String lmt;
    /*	否	设备国家代码，使用 ISO-3166-1-alpha-2 标准*/
    private String country_code;
    /*	否	设备语言代码，使用 ISO-639-1-alpha-2 标准*/
    private String language;
    /*	否	(填写获取更多预算)安卓系统启动标识*/
    private String boot_mark;
    /*	否	(填写获取更多预算)安卓系统更新标识*/
    private String update_mark;
    /*	否	miui版本（小米设备必须）*/
    private String miui_version;
    /*	否	鸿蒙内核版本（华为设备必须）*/
    private String hms;
    /*	否	华为安卓设备的 AG（应用市场）的版本号，保留原始值（华为设备必须）*/
    private String hag;
    /*	否	已安装 app 列表，详细字段参见app_package_list*/
    private List<YangYangAppPackageReqBean> app_package_list;
}
