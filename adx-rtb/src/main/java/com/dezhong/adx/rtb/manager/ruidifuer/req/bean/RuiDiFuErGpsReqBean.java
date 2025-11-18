package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErGpsReqBean {
    /*	必填	GPS 坐标经度*/
    private Double longitude;
    /*	必填	GPS 坐标纬度*/
    private Double latitude;
    /*	选填	1：全球卫星定位系统坐标系; 2：国家测绘局坐标系,; 3：百度坐标系;	1*/
    private Integer coordinate_type;
    /*	选填	GPS 时间戳信息，单位：毫秒*/
    private Long timestamp;
    /*	选填	定位精度*/
    private Integer accu;

}
