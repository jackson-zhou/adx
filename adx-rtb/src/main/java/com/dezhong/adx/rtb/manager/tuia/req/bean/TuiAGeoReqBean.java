package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiAGeoReqBean {
    /*N		纬度（-90~90）*/
    private Double lat;
    /*N		经度（-180~180）*/
    private Double lon;
}
