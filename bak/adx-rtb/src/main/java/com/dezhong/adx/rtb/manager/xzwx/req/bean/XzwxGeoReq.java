package com.dezhong.adx.rtb.manager.xzwx.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/16 12:23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxGeoReq {
    /**
     * 经度
     */
    private String lon;
    /**
     * 维度
     */
    private String lat;
}
