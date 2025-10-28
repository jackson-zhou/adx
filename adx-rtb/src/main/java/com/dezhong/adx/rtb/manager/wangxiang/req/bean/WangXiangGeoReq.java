package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/12/28 11:21.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangGeoReq {
    /**
     * 经度
     */
    private Float lat;
    /**
     * 纬度
     */
    private Float lon;
    /**
     * 0.未知
     * 1.火星坐标系(GCJ-02，高德sdk)
     * 2.地球坐标系(WGS84, ios原生定位)
     * 3.百度坐标系(BD09) 如果使用的是百度sdk可以获得百度坐标BD09或者火星坐标GCJ02,默认是百度坐标BD09
     * 4.IP 根据ip获得地理信息
     */
    private Integer geo_type;
    /**
     * 国家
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
    /**
     * 邮编或邮政编码。
     */
    private String zip;
    /**
     * 广告主要求时必传
     */
    private List<String> Installed_client_app;
    /**
     * 扩展字段
     */
    private Object ext;
}
