package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * GPS Object - 地理位置对象详述
 * ▼ 2.8 GPS Object详述
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingGpsReq {
    /**
     * 坐标类型
     * 类型：int
     * 必填：Y
     * 描述：坐标类型。取值范围：1(WGS84-全球卫星定位系统坐标系)、2(GCJ02-国家测绘局坐标系)、3(BD09-百度坐标系)
     */
    private Integer type = 2;

    /**
     * 地理位置-经度
     * 类型：double
     * 必填：Y
     * 描述：地理位置-经度(小数点格式)
     * 示例：115.234521
     */
    private Double longitude;

    /**
     * 地理位置-纬度
     * 类型：double
     * 必填：Y
     * 描述：地理位置-纬度(小数点格式)
     * 示例：60.323456
     */
    private Double latitude;

    /**
     * 时间戳信息
     * 类型：long
     * 必填：Y
     * 描述：时间戳信息，单位毫秒
     */
    private Long timestamp;
}