package com.dezhong.adx.rtb.manager.szyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/1/2 19:14.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SZYDGeoReq {
    /**
     * 纬度，取值范围 -90.0 到 90.0，负值表⽰南⽅
     */
    private Float lat;
    /**
     * 经度，取值范围 -180.0到 180.0，负值表⽰西⽅
     */
    private Float lon;
}
