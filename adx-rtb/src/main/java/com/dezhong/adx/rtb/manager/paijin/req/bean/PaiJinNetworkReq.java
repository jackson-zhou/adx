package com.dezhong.adx.rtb.manager.paijin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/13 16:45.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaiJinNetworkReq {
    /**
     * IPv4 地址   必须是外网 IP，不可以是局域网IP，请求 IP 必须是手机的真实 IP， 不可以请求 IP 和广告上报 IP 不一致
     */
    private String ip;
    /**
     * IPv6 地址
     */
    private String ip6;
    /**
     * 连接网路类型
     * 0--CONNECTION_UNKNO W
     *
     * 1--CELL_UNKNOWN
     *
     * 2--CELL_2G
     *
     * 3--CELL_3G
     *
     * 4--CELL_4G
     *
     * 5--CELL_5G
     *
     * 100—WIFI
     *
     * 101—ETHERNET
     *
     * 999--NEW_TYPE
     */
    private Integer connectionType;
    /**
     * 基站 ID
     */
    private String cellular_id;
    /**
     *运营商类型
     * 0--UNKNOWN_OPERATOR
     *
     * 1--CHINA_MOBILE
     *
     * 2--CHINA_TELECOM
     *
     * 3--CHINA_UNICOM
     *
     * 99--OTHER_OPERATOR
     */
    private Integer operatorType;
    /**
     *纬度(无法获取
     * 填 0)
     */
    private Float lat;
    /**
     *经度(无法获取
     * 填 0)
     */
    private Float lon;
    /**
     *移动国家码
     */
    private String mcc;
    /**
     *移动网络码
     * mnc 与 mcc 配合使 用，例如
     * mcc=412， mnc=01
     */
    private String mnc;
}
