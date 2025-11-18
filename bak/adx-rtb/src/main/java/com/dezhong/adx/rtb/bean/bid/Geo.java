package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Geo {

    /** 纬度 */
    private Double lat;
    /** 经度 */
    private Double lon;
    /** 坐标类型：1-GPS/定位服务，2-IP地址 */
    private Integer type;
    /** 国家，默认中国 */
    private String country;
    /** 地区 */
    private String region;
    /** 城市 */
    private String city;
    /** 获取位置信息的时间与发起广告请求的时间差，单位为分钟 */
    private String llt;

}
