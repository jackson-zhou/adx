package com.dezhong.adx.rtb.manager.youdao.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.*;

import java.util.List;

/**
 * @author by cjf on 2021/11/13.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YouDaoReq extends BasicBidRequest {

    // 必填
    /** 移动广告位 ID */
    private String id;
    /** 当前应用的真实版本号，格式如：v1.2.3 或 1.2.3v 或 1.2.3等。需要大于等于在“开发者系统”–“样式信息”–“支持版本”输入框内配置的值，才会有广告返回 */
    private String av;
    /** 网络连接类型，（UNKNOWN, ETHERNET, WIFI, MO- BILE;），值可能为 0,1,2,3，分别以上几种广告连接状态 */
    private Integer ct;
    /** 子网络连接类型。当 ct 字段为 MOBILE，子网络为 2G 时为 11，3G 时值为 12，4G 时为 13，5G 时为 50；其它情况 统一传入 0 */
    private Integer dct;
    /** 设备 ID，如 AndroidID 或 IDFA，要求明文大写 */
    private String udid;
    /** 设备平台 ID(e.g. CAID)，经 MD5 哈希处理 */
    private String idfa_md5;
    /** MD5 后的 AndroidID，MD5 算法可以使用 DigestU-tils.md5Hex，明文大写后 MD5，再大写 */
    private String auidmd5;
    /** IMEI */
    private String imei;
    /** MD5 后的 IMEI，要求明文 MD5 后，再大写 */
    private String imeimd5;
    /** 设备广告 id，AdvertisingID，该参数仅针对海外媒体流量 */
    private String aaid;
    /** 开放匿名 ID */
    private String oaid;
    /** 设备平台 ID(e.g. OAID)，经 MD5 哈希处理。 */
    private String oaid_md5;
    /** 供应商标识符 */
    private String idfv;
    /** 中国广告协会互联网广告标识（CAID) */
    private String caid;
    /** 中国广告协会互联网广告标识，经 MD5 哈希处理，需将
     MD5 值和版本号使用”_” 拼接（若无版本号使用 0，多个
     使用”,” 拼接） */
    private String caid_md5;
    /** 拼多多广告标识，需将版本号和值使用”_” 拼接，示例见下
     面注意事项第四点（多个 paid 使用”,” 拼接） */
    private String paid;
    /** 用户原始 IP 地址，当通过服务器请求广告时，必须传入此参数。客户端请求广告，无需传入此参数 */
    private String rip;
    /** 位置信息，GPS 或者网络位置，经纬度逗号分隔（经度在 前，纬度在后），WGS-84 坐标系 */
    private String ll;
    /** 经纬度精确度，单位：米。若当前获取的 ll（位置信息）为 小数点后 3 位/4 位小数，则填为 100 米/10 米，以此类推 */
    private String lla;
    /** 获取位置信息的时间与发起广告请求的时间差，单位为分钟 */
    private String llt;
    /** 定位所用的 provider，n(network) 为网络定位，g(gps) 为 gps 定位,p(passive) 为其他 app 里面的定位信息，f(fused) 为系统返回的最佳定位 */
    private String llp;
    /** wifi 信息，用户将当前连接或者附近的 wifi 的 ssid 和 mac 传送过来，非当前连接无法获取 mac，格式上，第一个参数为当前 wifi 的 mac，第二个为当前 wifi 的 ssid，第三个以后就是其他网络的 mac 和 ssid，参数以逗号分隔， 如：ac:f7:f3:a4:bc:5a，NetEase，ac:f7:f3:a4:bc:5a，liaofan， */
    private String wifi;
    // 选填
    /** 加密请求时使用此字段，其值为整个加密后的字段，详见下方“广告请求加密”部分 */
    private String s;
    /** 加密请求时使用此字段，表明具体使用的加密方法，详见下 方“广告请求加密”部分 */
    private Integer ydet;
    /** 设备信息，格式为“Build.MANUFACTURER,Build.MODEL,如 samsung,GT-S5830,GT-S5830 */
    private String dn;
    /** 系统 id，例如：C02ML9CFFD5 */
    private String mntid;
    /** 设备名称 md5 值，例如：md5(XXX 的 Iphone) */
    private String dname;
    /** 时区，如：+0800 */
    private String z;
    /** 广告物料是否需要满足 HTTPS URL，如果值为 1，表示需要返回物料 URL 为 HTTPS 协议 (包括图片素材、展示点击 tracker 等 URL)；如果无此参数，表示无 HTTPS 要求，但广告物料 URL 可能为 HTTPS */
    private Integer isSecure;
    /** 操作系统版本信息，如：3.1.2，注意：请填写版本名，而不 是 API 等级 */
    private String osv;
    /** 竖 屏 横 屏,	可 能 值 分 别 为:p,l,s,u;	u:	未 知,p:portrait,l:landscape,s:square */
    private String o;
    /** 国家类型，如中国 460, 参考Mobilecountry code */
    private String mcc;
    /** 运营商，如移动 00 , 联通 01, 参考Mobilecountry code */
    private String mnc;
    /** 国家代号，值如 cn */
    private String iso;
    /** 运营商名，值可能为‘中国联通’ */
    private String cn;
    /** 小区码 */
    private String lac;
    /** 基站码，更加准确定位位置 */
    private String cid;
    /** 一次请求的广告数量，默认值为 1。如果大于 1 为批量广告 请求（请注意广告返回格式），建议一次不要请求太多广告，如果有需求可以分批取 */
    private Integer ran;
    /** 在同一个信息流广告会话中，会将最新加载的广告推广创 意的 ID 都传送给服务端，以便服务端进行广告去重。示例： cids=1,2,3。那么本次请求将不会返回变体 id 为 1, 或者 2或者 3 的广告 */
    private List<String> cids;
    /** 当希望访问 clktracker 后跳转到 clk，即通过点击跟踪链接由有道的服务跳转到落地页时，可以通过 isrd=1 来启用此参数。如果启用此参数，无须通过访问 clk 进入落地页 */
    private Integer isrd;
    /** 设备屏幕物理尺寸高度，单位：像素。 */
    private Integer sc_h;
    /** 设备屏幕物理尺寸宽度，单位：像素。 */
    private Integer sc_w;
    /** 屏 幕 分 辨 率， 值 如：1.0.	Android	平 台 参 考DisplayMetrics.density, iOS 平台参考UIScreen.scale */
    private Double sc_a;
    /** 设备屏幕像素密度。 */
    private Integer sc_ppi;
    /** 为用户在开发者域名下的 cookie ID，如果为 PC 广告位，此字段必填 */
    private String user_id;
    /** 用户的年龄, 填写实际年龄数字 */
    private Integer m_age;
    /** 用户的性别,0: 未知,1: 男,2: 女 */
    private Integer m_gender;
    /** portrait keywords: 用户画像关键词, 多个关键词用, 分割 */
    private String por_words;
    /** 手机用户的名称 */
    private String phone_name;
    /** power on time: 从开机到请求广告的时间, 单位 ms */
    private Long pwot;
    /** SIM 卡串号 */
    private String imsi;
    /** rom version: 手机 ROM 的版本 */
    private String romv;
    /** system compiling timestamp: 系统编译时间,rom 的编译时间 (时间戳), 如:”1596270702.486691”, 整数部分精确到 s,小数部分精确到 ns */
    private String sysct;
    /** device language: 设备语言, 如:zh-CN */
    private String dlg;
    /** device startup   timestamp:   手机开机时间 (时间戳),如:”1596270702.486691”, 整数部分精确到 s, 小数部分精确到 ns */
    private String dst;
    /** device update timestamp: 系统版本更新时间 (时间戳),如:”1596270702.486691”, 整数部分精确到 s, 小数部分精确到 ns */
    private String dut;
    /** device start during time: 设备初始化时间, 如:”0.95873921”, 整数部分精确到 s, 小数部分精确到 ns */
    private String dsdt;
    /** cpu 数目 */
    private Integer cpum;
    /** 磁盘最大存储, 单位 Byte */
    private String rom_t;
    /** 内存最大容量, 单位 Byte */
    private String ram_t;
    /** IOS 广告标识授权情况, 如”3”(代表 authorized) */
    private Integer iosauth;
    /** 苹果设备的硬件代码, 如”D22AP” */
    private String device_type;
    /** 苹果账户 id,  字段含义参考：https://www.theiphonewiki.com/wiki/DSID */
    private String dsid;
    /** 是否请求厂商应用商店下载类广告, 1 表示支持应用商店下载 */
    private String spt_mkt;
    /** 是否支持 ulink：0-不支持；1-支持，不传参默认支持，不支
     持时必须显式传参 isu=0， */
    private String isu;
    /** 广告位样式 ID，携带该字段时，广告物料会按照指定样式
     的尺寸进行响应，一次请求只能携带 1 个样式 ID；如无特
     殊需求，不建议使用单一样式 ID 请求，以免影响流量填充 */
    private Integer rstyleID;
    /** 本次请求的底价（单位：分），需联系有道侧商务开通此广
     告位的动态底价功能后方可生效 */
    private Integer bidFloor;
}































