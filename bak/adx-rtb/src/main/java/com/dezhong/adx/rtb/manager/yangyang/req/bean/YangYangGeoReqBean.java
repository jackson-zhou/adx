package com.dezhong.adx.rtb.manager.yangyang.req.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@Builder
public class YangYangGeoReqBean {
    /*	否	纬度，默认值0*/
    private Float lat;
    /*	否	经度，默认值0*/
    @JsonProperty("long")
    private Float lng;
    /*	否	坐标系；0：未知；1：WGS84全球卫星定位系统坐标系；2：GCJ02国家测绘局坐标系；3：BD09百度坐标系*/
    private Integer coordinate;
}
