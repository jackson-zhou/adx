package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/4/2 10:51.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbGeoReq {
    /**
     * 纬度
     */
    private Float lat;
    /**
     * 经度
     */
    private Float lon;
    /**
     * 坐标类型： 1-GPS/定位服务， 2-IP 地址
     */
    private Integer type;
    /**
     * 国家，默认中国
     */
    private String country;
    /**
     * 地区
     */
    private String region;
    /**
     * 城市
     */
    private String city;
}
