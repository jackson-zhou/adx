package com.dezhong.adx.rtb.manager.yuesong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongDeviceReqBean {
    /*必填 	Android 设备 imei*/
    private String imei;
    /*必填 	ios 设备必填*/
    private String idfa;
    /*必填 	ios14 及以上设备唯一标识码*/
    private String caid;
    /*必填 	Android id*/
    private String aid;
    /*必填 	Android 系统 10 以上必填*/
    private String oaid;
    /*必填 	移动设备 imsi。如果 imsi 取不到值，中国移动：传 46000 中国联通：传 46001中国电信：传 46003*/
    private String imsi;
    /*必填 	设备 mac 地址*/
    private String mac;
    /*必填 	手机机型*/
    private String model;
    /*必填 	移动设备品牌*/
    private String brand;
    /*必填 	移动设备厂商*/
    private String vendor;
    /*必填 	0:android1:ios*/
    private Integer os;
    /*必填 	移动设备版本*/
    private String osver;
    /*必填 	屏幕宽度*/
    private Integer sw;
    /*必填 	屏幕高度*/
    private Integer sh;
    /*必填 	设备 ua,需与上报的 ua 一致*/
    private String ua;
    /*必填 	Dpi 例如 480*/
    private Integer dpi;
    /*必填 	移动设备屏幕密度 例如 2.0*/
    private String scmd;
    /*必填 	手机所在位置的经度，例如：114.234561*/
    private String lon;
    /*必填 	手机所在位置的纬度, 例如：102.134857*/
    private String lat;
    /*必填 	系统启动标识, 例如： iOS ： 1623816135.670028 ；安卓： ac7d4f41-322b-36ac-7963-544a3a7e1514*/
    private String boot_mark;
    /*必填 	系统更新标识， 例如：iOS： 1581134142.591340562；安卓：1004568.701939444*/
    private String update_mark;
    /*必填 	厂商应用商店版本号（vovi、小米、华为、oppo 等厂商应用商店版本号 versionCode）*/
    private String appstore_ver;
    /*必填 	厂商应用商店版本名（vovi、小米、华为、oppo 等厂商应用商店版本名 versionName）*/
    private String appstore_vername;
    /*必填 	华为 HMS Core 版本号*/
    private String hmscore;

}
