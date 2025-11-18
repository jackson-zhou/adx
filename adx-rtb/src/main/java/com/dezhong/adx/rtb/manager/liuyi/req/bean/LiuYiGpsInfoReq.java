package com.dezhong.adx.rtb.manager.liuyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/29 15:53.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiGpsInfoReq {
    /**
     * 坐标类型 1：全球卫星定位系统坐标系，2：国家测绘局坐标系，3：百度坐标系，4：其他坐标系
     */
    private Integer coordinateType;
    /**
     * 经度
     */
    private Double lon;
    /**
     * 纬度
     */
    private Double lat;
    /**
     * 时间戳，获取经纬度(lat/lng)的时间。其值为从 GMT 1970-01-01 00:00:00 至今的毫秒值。
     */
    private Long timestamp;
}
