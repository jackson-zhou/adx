package com.dezhong.adx.rtb.manager.guangdiantong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/30 12:30
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GuangDianTongGeoBeanReq {
    /**
     * 用户原始GPS坐标的纬度*1,000,000。该参数会用于基于地理位置的广告的定向，正确填写有助于提高流量变现效果。
     */
    private Integer lat;
    /**
     * 用户原始GPS坐标的经度*1,000,000。该参数会用于基于地理位置的广告的定向，正确填写有助于提高流量变现效果。
     */
    private Integer lng;
    /**
     * 经纬度精度半径，单位为米。该参数会用于基于地理位置的广告的定向，正确填写有助于提高流量变现效果。
     */
    private Double location_accuracy;
}
