package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddGeoReq {
    /**
     * 纬度，取值从-90 到 90，南为负值
     */
    private Float latitude;
    /**
     * 经度，取值从-180 到 180，西为负值
     */
    private Float longitude;
}
