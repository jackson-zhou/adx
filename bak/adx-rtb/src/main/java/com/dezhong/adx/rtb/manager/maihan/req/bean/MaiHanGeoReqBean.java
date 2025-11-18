package com.dezhong.adx.rtb.manager.maihan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanGeoReqBean {
    /*	选填	用户原始GPS坐标的纬度*1000000*/
    private Integer lat;
    /*	选填	用户原始GPS坐标的经度*1000000*/
    private Integer lng;
    /*	选填	经纬度精度半径，单位：米*/
    private Float location_accuracy;
    /*	选填	获取经纬度（lat/lng）的时间。其值为从GMT 1970-01-01 00:00:00 至今的毫秒值*/
    private Integer coord_time;
}
