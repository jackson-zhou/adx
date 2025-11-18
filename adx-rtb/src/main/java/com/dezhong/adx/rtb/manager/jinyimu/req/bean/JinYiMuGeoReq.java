package com.dezhong.adx.rtb.manager.jinyimu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/08/28 11:36
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JinYiMuGeoReq {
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
     * <p>
     * 1 – GPS定位
     * <p>
     * 2 – IP地址
     * <p>
     * 3 – 用户提供(例如注册信息)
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
