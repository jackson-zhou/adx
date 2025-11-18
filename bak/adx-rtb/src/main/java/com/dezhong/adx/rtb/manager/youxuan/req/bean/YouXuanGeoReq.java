package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanGeoReq {
    /**
     * 表示纬度信息， 取值范围-90.0 到 90.0，负值表示南方
     */
    private Double lat;
    /**
     * 表示经度信息，取值范围-180.0 到180.0,负
     * 值表示西方
     */
    private Double lon;
    /**
     * WGS84 = 1 全球卫星定位系统坐标系, GCJ02 = 2 国家测绘局坐标系,
     * BD09 = 3 百度坐标系
     */
    private Integer coordinate;
    /**
     * GPS时间戳
     */
    private Long timestamp;
    /**
     * 定位精度
     */
    private Double accu;
    /**
     * 城市，需要回传地域编码
     */
    private String city;
    /**
     * 省份，需要回传地域编码
     */
    private String province;
    /**
     * 区县，需要回传地域编码
     */
    private String district;
}
