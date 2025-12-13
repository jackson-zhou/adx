package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingNetworkReq {
    /**
     * IP地址
     * 类型：string
     * 描述：用户的ip地址
     * 示例：124.74.26.198
     */
    private String ip;

    /**
     * 网络类型
     * 类型：int
     * 必填：Y
     * 描述：网络类型。取值范围：
     * 0(NET_UNKNOWN-未知)、1(NET_WIFI-WiFi)、2(NET_2G-2G)、3(NET_3G-3G)、4(NET_4G-4G)、5(NET_5G-5G)
     */
    private Integer network_type;

    /**
     * 运营商编码
     * 类型：int
     * 必填：Y
     * 描述：运营商编码。取值范围：
     * 0(UNKNOWN-未知)、70120(CHINA_MOBILE-中国移动)、70121(CHINA_TELECOM-中国电信)、70123(UNICOM-中国联通)
     */
    private Integer carrier_id;

    /**
     * 是否是海外
     * 类型：int
     * 必填：N
     * 描述：是否是海外，默认是0不是，1表示是海外请求
     * 示例：1
     */
    private Integer is_abroad = 0;

    /**
     * 运营商ID
     * 类型：String
     * 必填：N
     * 描述：运营商ID
     * 示例：46000 中国移动(GM)46001 中国联通(GMS)
     */
    private String real_carrier_id;

    /**
     * 基站ID
     * 类型：object
     * 描述：基站ID，用于快速用户定位，对于海外的请求，可以根据国家码来判断是否投放国外广告
     */
    private SanliulingCellularIdReq cellular_id;
}
