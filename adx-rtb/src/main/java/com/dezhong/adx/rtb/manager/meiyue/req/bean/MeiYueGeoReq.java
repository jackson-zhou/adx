package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/24 11:00.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueGeoReq {
    /**
     * Latitude
     */
    private Float lat;
    /**
     * Longitude
     */
    private Float lon;
}
