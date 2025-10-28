package com.dezhong.adx.rtb.manager.puxing.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/27 18:27.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingNetworkReq {
    /**
     * 非必填，详细地址
     */
    private String address;
    /**
     * 必填，无线网 ssid 名称，获取不到填空字符串
     */
    private String bssid;
    /**
     * 非必填，基站ID
     */
    private String cellularId;
    /**
     * 非必填，城市
     */
    private String city;
    /**
     * 必填，客户端IPv4地址，请传客户端真是ip，移动设备网络公网ip
     */
    private String clientIp;
    /**
     * 必填，⽹络类型。1:WI-FI，2:2G，3:3G，4:4G, 5:5G
     */
    private Integer connectionType;
    /**
     * 建议，当前设备的IPv6信息可以获取的时候，推荐同时填充ip和ipv6字段
     */
    private String ipv6;
    /**
     * 必填，纬度，⽆法获取填0
     */
    private Integer lat;
    /**
     * 必填，经度，⽆法获取填0
     */
    private Integer lon;
    /**
     * 必填，运营商类型。1:移动，2:联通，3:电信，0:其他
     */
    private Integer operatorType;
    /**
     * 非必填，省份
     */
    private String province;
    /**
     * 必填，获取坐标信息的时间戳,其值为从GMT 1970-01-01 00:00:00至今的毫秒值
     */
    private Long timestamp;
    /**
     * 必填，坐标系类型必填，坐标类型：1=WSG84 (全球卫星定位系统坐标系)；2=GCJ-02 (国家测绘局坐标系)；3=BD09 (百度坐标系)；4. 高德坐标系；5. 腾讯坐标系；6. 谷歌坐标系；100 其他
     */
    private Integer type;
    /**
     * 必填，wifi 路由的 mac 地址，获取不到填空字符串
     */
    private String wifiMac;
}
