package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunGeoReq {
    /**
     * 纬度
     */
    private Float lat;
    /**
     * 经度
     */
    private Float lon;
    /**
     * GPS坐标系类型
     * WGS-84(地球坐标系)
     * GCJ-02(火星坐标系)
     * BD-09(百度坐标系)
     * CGCS2000(国家大地坐标系)
     */
    private String gpstype;
}
