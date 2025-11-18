package com.dezhong.adx.rtb.manager.yuanjie.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/2 16:09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieLocationReq {
    /**
     * 经度
     */
    private String lng;
    /**
     * 纬度
     */
    private String lat;
    /**
     * 坐标系统
     * 1:GPS， 2:GCJ-02(⾼德使⽤)， 3:BD-09(百度
     * 使⽤)
     */
    private Integer coordinate_type;
    /**
     * 获取定位的时间戳 (秒)
     */
    private Long timestamp;
    /**
     * 定位精准度，IOS操 作系统必传 0: 定位不准确
     * 1: 定位精准，可以获取到⼩数 点4位及以上
     */
    private Integer laccu;
}
