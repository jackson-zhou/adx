package com.dezhong.adx.rtb.manager.yunxi.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiReq extends BasicBidRequest {
    /*  API版本 固定值:100*/
    private Integer ver;
    /*  广告位标识，由云袭分配，12位标识符 92eae76f1ad0*/
    private String slotcode;
    /*  请求标识,GUID每次请求都是新的GUID  6bbc596d-dedf-401f-ba94-f002385e0211*/
    private String reqid;
    /*  广告位宽度(像素) 320*/
    private Integer w;
    /*  广告位高度(像素) 50*/
    private Integer h;
    /*  app应用名称*/
    private String app_name;
    /*  包名、bundle id(app 必需) com.kuman.comic*/
    private String bundle;
    /*  user agent，URL编码       Mozilla/5.0(iPhone 84;CPU iPhone OS 10_3_3 like Mac OS X)AppleWebKit/603.3.8 (KHTML, like Gecko)*/
    private String ua;
    /*  app版本 3.5.6*/
    private String app_version;
    /*  设备类型 0:未知 1:平板(TABLET) 2:手机(PHONE) 3:PC 4:TV */
    private Integer device_type;
    /*  设备厂家，URL编码 OPPO*/
    private String make;
    /*  设备型号，URL编码 OPPO+R9s*/
    private String model;
    /*  操作系统名称，URL编码     android*/
    private String os;
    /*  操作系统版本，URL编码     6.0*/
    private String osv;
    /*  屏幕高  153*/
    private Integer sh;
    /*  屏幕宽  74*/
    private Integer sw;
    /*  屏幕密度比       1.5*/
    private Float pxratio;
    /*  屏幕分辨率值 Android平台参考:DisplayMetrics.density iOS平台参考:UIScreen.scale  3.0*/
    private Float density;
    /*  像素密度，表示每英寸的像素数。     401*/
    private Integer ppi;
    /*  屏幕密度指数     120*/
    private Integer dpi;
    /*  语言    zh-CN*/
    private String language;
    /*  运营商标识       1，参考附录4.2*/
    private Integer mnc;
    /*  联网方式         1，参考附录附录4.3*/
    private Integer connectiontype;
    /*  (ios)idfa、idfv二选一必填 CCD6E1CD-8C4B-40CB-8A62-4BBC7AFE07D6*/
    private String idfa;
    /*  (ios)idfa、idfv二选一必填 583D2BB0-B19C-4A9A-A600-2A1EB2FB7E39*/
    private String idfv;
    /*  (安卓)如果可以获取到imei可填写imei或imei_md5 imei、imei_md5、oaid、oaid_md5、anid、anid_md5不能全部为空  351710058880864*/
    private String imei;
    /*  (安卓)如果可以获取到imei可填写imei或imei_md5 351710058880864*/
    private String imei_md5;
    /*  (安卓10以及以上版本)如果可以获取到oaid可填写oaid或oaid_md5    7482905724906934*/
    private String oaid;
    /*  (安卓10以及以上版本)如果可以获取到oaid可填写oaid或oaid_md5    7482905724906934*/
    private String oaid_md5;
    /*  (安卓)如果可以获取到anid可填写anid或anid_md5 82f83b86dd927e3c*/
    private String anid;
    /*  (安卓)如果可以获取到anid可填写anid或anid_md5 82f83b86dd927e3c*/
    private String anid_md5;
    /*  MAC，如果获取不到，可填写00:02:00:00:00:00  44:2A:60:71:CC:82*/
    private String mac;
    /*  纬度    33.58*/
    private String lat;
    /*  经度    117.73*/
    private String lon;
    /*  定位类型 WGS84 = 1; // 全球卫星定位系统坐标系 GCJ02 = 2; // 国家测绘局坐标系 BD09 = 3; // 百度坐标系  117.73*/
    private String geo_type;
    /*  省，URL编码      河北省*/
    private String region;
    /*  市，URL编码      石家庄市*/
    private String city;
    /*  客户端ip （服务端必填）   123.456.78.9*/
    private String cip;
    /*  应用商店版本号（上游广告为 VIVO 时必传且为整数，不能有点，不传没有广告填充）*/
    private String app_store_version;
    /*  系统启动标识，建议获取，影响填充   iOS：1623815045.970028， Android： ec7f4f33-411a-47bc-8067-744a4e7e0723*/
    private String boot_mark;
    /*  系统更新标识，建议获取，影响填充   iOS：1581141691.570419583 Android：1004697.709999999*/
    private String update_mark;
    /*  国际移动用户识别码        460001357924680*/
    private String imsi;
    /*  移动设备品牌     realme*/
    private String brand;
    /*  用户已安装包名列表 多个逗号隔开    com.cb.demo,com.cb2.demo*/
    private String pkgs;
    /*  华为HMS Core版本号        华为HMS Core版本号*/
    private String hmscore;
    /*  屏幕方向         1=竖屏；2=横屏 0=未知*/
    private Integer orientation;
    /*  无线网 ssid 名称*/
    private String ssid;
    /*  WIFI 路由器 MAC 地址*/
    private String wifimac;
    /*  手机 ROM 版本*/
    private String romversion;
    /*  系统编译时间:时间戳（毫秒）*/
    private String syscomplingtime;
    /*  广告底价(单位:分) 1000*/
    private Integer price;
}
