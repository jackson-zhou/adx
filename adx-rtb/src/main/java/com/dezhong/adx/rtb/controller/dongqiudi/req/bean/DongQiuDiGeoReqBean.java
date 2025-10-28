package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiGeoReqBean {
    /** 纬度 强烈建议媒体侧尽量获取地址位置信息，以免影响填充，默认值：0 */
    private Double lat;
    /** 经度	强烈建议媒体侧尽量获取地址位置信息，以免影响填充，默认值：0 */
    private Double lon;
    /** 坐标系	WGS84 = 1 全球卫星定位系统坐标系, GCJ02 = 2 国家测绘局坐标系, */
    private Integer coordinate;
    /** BD09 = 3 百度坐标系 */
    private Long timestamp;
    /** GPS 时间戳	 */
    private Float acct;
    /** 定位精度值	 */
    private Integer accu;
    /** 定位精准度	该字段，IOS 为必传项，0:定位精准, 1:定位不精准 */
    private String country;
    /** 国家信息	eg: 中国 */
    private String province;
    /** 省份名称	eg: 北京 */
    private String city;
}
