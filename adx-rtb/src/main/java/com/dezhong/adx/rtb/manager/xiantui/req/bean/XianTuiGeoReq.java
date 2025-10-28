package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiGeoReq {
    /**
     * 纬度(-90.0 ~90.0)
     */
    private Float lat;
    /**
     * 经度(-180.0 ~180.0)
     */
    private Float lon;
    /**
     * 位置来源
     * 1– GPS 定位
     * 2– IP 地址
     * – 用户提供(例如注册信息)
     */
    private Integer type;
    /**
     * 国家
     */
    private String country;
    /**
     * 省份
     */
    private String prov;
    /**
     * 城市
     */
    private String city;
}
