package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:06
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanDeviceReq {
    /**
     * 操作系统，只支持 android 和 ios，大小写都
     * 可以
     */
    private String os;
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 设备的 IMEI
     */
    private String did;
    /**
     * md5（32 位大写）后的 IMEI
     */
    private String didmd5;
    /**
     * 设备的 OAID，对于 android 的 did、 didmd5、oid 至少有一个必填，可同时存在
     */
    private String oid;
    /**
     * iOS设备的IDFA
     */
    private String ifa;
    /**
     * md5（32 位大写）后的IDFA，对于 ios的 ifa和 ifamd5 至少有一个必填，可同时存在
     */
    private String ifamd5;
    /**
     * android设备的oaid的md5值
     */
    private String oidmd5;
    /**
     * 广告协会生成的CAID,iOS14后选择填入
     */
    private String caid;
    /**
     * ⼴告协会⽣成的CAID版本
     */
    private String caid_version;
    /**
     * 阿里生成的AAID,iOS14后选择填入
     */
    private String aaid;
    /**
     * Android设备的android id
     */
    private String androidid;
    /**
     * Android设备的android id的md5
     */
    private String androididmd5;
    /**
     * iOS 设备唯一标志码，idfa关闭时使用
     */
    private String openudid;
    /**
     * 仅限于iOS设备，iOS idfv
     */
    private String idfv;
    /**
     * 表示设备 mac 地址
     */
    private String mac;
    /**
     * 表示设备 mac 地址，使用 md5 哈希算法加密
     */
    private String macidmd5;
    /**
     * 设备 ip 地址，客户端的公网IP。如媒体是客户
     * 端直接发起请求，可提前告知我方，由我方获 取公网IP。
     */
    private String ip;
    /**
     * user agent。此字段需要客户端生成，切记Android不要生成为“Dalvik/2.1.0 (Linux; U; Android 9; V1938CT Build/PPR1.180610.011)”样式。正确样式为： “Mozilla/5.0 (Linux; Android 9; V1938CT Build/PPR1.180610.011; wv)
     * AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/68.0.3440.91 Mobile Safari/537.36”。可以在客户端打开一个0宽高
     * 的webview来获取。
     */
    private String ua;
    /**
     * 设备连接类型，取值范围：
     * <p>
     * 0:Unknown,	1: Ethernet,	2: WiFi, 3:
     * Cellular Network -Unknown, 4: 2G, 5: 3G, 6: 4G，7:5G
     */
    private Integer connectiontype;
    /**
     * 设备类型，取值范围： 0:Unknown；
     * 1: 移动端；
     * <p>
     * 2: PC
     * <p>
     * 3: 互联网电视
     * <p>
     * 4: Phone 5：Tablet
     * 6：Connected Device
     * <p>
     * 7：Set Top Box
     */
    private Integer devicetype;
    /**
     * 设备制造商，Apple
     */
    private String make;
    /**
     * 设备硬件型号，例如 iPhone
     */
    private String model;
    /**
     * 手机品牌，例如：“MI4”
     */
    private String brand;
    /**
     * 设备硬件版本
     */
    private String hwv;
    /**
     * 运营商名称，取值 mobile:中国移动， unicom:
     * 联通， telecom：电信
     */
    private String carrier;
    /**
     * 浏览器支持的flash版本号
     */
    private String flashver;
    /**
     * 表示浏览器语言，使用 ISO-639-1-alpha-2
     */
    private String language;
    /**
     * 表示屏幕的物理高度，以像素为单位
     */
    private Integer screenheight;
    /**
     * 表示屏幕的物理宽度，以像素为单位
     */
    private Integer screenwidth;
    /**
     * 表示屏幕的横屏竖屏，1横屏 2竖屏
     */
    private Integer orientation;
    /**
     * 表示以像素每英寸表示的屏幕尺寸
     */
    private Integer ppi;
    /**
     * Geo 对象，表示用户或用户设备当前地理位置
     * 信息
     */
    private YouXuanGeoReq geo;
    /**
     * 表示扩展信息
     */
    private YouXuanExtReq ext;
    /**
     * 安卓手机rom版本号，非必填，vivo或oppo预
     * 算时需要
     */
    private String romversion;
    /**
     * 安卓手机rom编译时间，非必填。vivo或oppo
     * 预算时需要
     */
    private String syscompilingtime;
    /**
     * 开机时长，非必填。vivo或oppo预算时需要
     */
    private Long elapsetime;
    /**
     * 华为AG版本号，填写可增加华为预算的填充
     */
    private String ag;
    /**
     * 华为应用时长的版本号，填写可增加华为预算
     * 的填充
     */
    private String hms;
    /**
     * WIFI路由器MAC地址
     */
    private String wifi_mac;
    /**
     * IMSI（SIM卡串号）
     */
    private String imsi;
    /**
     * ⽆线⽹SSID名称
     */
    private String ssid;
    /**
     * 安卓⼿机系统⽣成的设备ID，同步穿⼭甲预算
     */
    private String udid;
    /**
     * 拼多多的PAID，如媒体⽀持可直接传⼊。
     */
    private String paid;
    /**
     * 设备初始化时间（保留9位⼩数，纳秒，不⾜9位可补
     * 0），示例："1595214620.383940897"。
     */
    private String birth_time;
    /**
     * 电商预算新增，增加此参数可获得更高的填充
     * 和单价；获取方法如下
     */
    private String boot_mark;
    /**
     * 电商预算新增，增加此参数可获得更高的填充
     * 和单价；获取方法如下
     */
    private String update_mark;

    /**
     * 设备启动时间，毫秒
     */
    private String start_time_msec;
    /**
     * 系统更新时间，秒（保留9位小数，即纳秒），示例："1595214620.383940897"。同步广点通，穿山甲等预算需要。以下有获取代码
     */
    private String update_time_nsec;
    /**
     * 仅限于iOS设备，设备model值。示例："D22AP"，
     */
    private String hardware_model;
    /**
     * 国家，示例：“CN”
     */
    private String country;
    /**
     * 时区，如"Asia/Shanghai"。
     */
    private String local_tz_time;
    /**
     * 设备名称的MD5值，取小写16进制的结果，长度为32个字节
     */
    private String device_name_md5;
    /**
     * CPU数目
     */
    private Integer cpu_num;
    /**
     * 磁盘总空间，单位：字节，如“250685575168”
     */
    private Long disk_total;
    /**
     * 统总内存空间，物理内存，单
     */
    private Long mem_total;
    /**
     * ⼴告标识授权情况，如“3 ”(代表authorized)
     */
    private Integer auth_status;
    /**
     * 媒体⽀持的skan版本，Ios 14以上必填，同步穿山甲预算
     */
    private List<String> skadnetwork_versions;
    /**
     * miui版本号，miui系统特有，填写可提高小米联盟预算填充
     */
    private String miuiversion;
    /**
     * 设备的安装列表信息，包名
     */
    private List<String> install_apps;

}
