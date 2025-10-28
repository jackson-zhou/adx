package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 15:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengCoordinateInfoReq {
    /**
     * 坐标类型：
     * 0:全球卫星定位系统坐标
     * 1:国家测绘局坐标系
     * 2:百度坐标系
     * 3.高德坐标系
     * 4.腾讯坐标系
     * 5.谷歌坐标系
     * 100.其他
     */
    private Integer coordinateType;
    /**
     * 经度
     */
    private Double lng;
    /**
     * 纬度
     */
    private Double lat;
    /**
     * 获取坐标信息的时间戳,其值为从GMT1970-01-01 00:00:00至今的毫秒值
     */
    private Long timestamp;
}
