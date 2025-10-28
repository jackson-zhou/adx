package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/24 14:49
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaGeoReq {
    /**
     * 维度信息
     */
    private Double lat;
    /**
     * 经度信息
     */
    private Double lon;
}
