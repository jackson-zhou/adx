package com.dezhong.adx.rtb.manager.zyyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZyydGpsReq {
    /** 纬度 */
    private Double lat;
    /** 经度 */
    private Double lng;
    /** 获取经纬度的时间。其值为从GMT 1970-01-01 00:00:00至今的秒值 */
    private Float timestamp;
}
