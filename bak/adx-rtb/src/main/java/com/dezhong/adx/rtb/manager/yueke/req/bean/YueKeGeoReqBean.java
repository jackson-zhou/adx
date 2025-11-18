package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeGeoReqBean {
    /* Y    纬度，保留小数点后 4 位 建议必填 默认:0*/
    private Float lat;
    /* Y    经度，保留小数点后 4 位建议必填 默认:0*/
    private Float lon;
    /* N    WGS84 = 1 全球卫星定位系统坐标系, GCJ02 = 2 国家测绘局坐标系,  BD09 = 3 百度坐标系*/
    private Integer coordinate;
    /* N    GPS 时间戳*/
    private Long timestamp;
    /* N    定位精度*/
    private Integer accu;
}
