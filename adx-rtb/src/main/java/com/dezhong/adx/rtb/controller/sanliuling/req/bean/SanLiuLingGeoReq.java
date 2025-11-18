package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/22 20:51
 */
@Data
public class SanLiuLingGeoReq {
    /**
     * 经度，传递该参数可以基于用户位置更加精准的投放广告
     */
    private Double longitude;
    /**
     * 纬度，传递该参数可以基于用户位置更更加精准的投放广告
     */
    private Double latitude;
    /**
     * WGS-84(地球坐标系) GCJ-02(火星坐标系) BD-09(百度坐标系) CGCS2000(国家大地坐标系)
     */
    private String gpstype;
}
