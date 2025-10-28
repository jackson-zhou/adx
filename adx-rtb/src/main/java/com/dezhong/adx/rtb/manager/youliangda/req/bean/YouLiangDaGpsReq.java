package com.dezhong.adx.rtb.manager.youliangda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaGpsReq {
    /**
     * gps坐标类型： 0：未知；
     */
    private Integer gpsType;
    /**
     * 1=WGS84，GPS全球定位系统坐标系；
     */
    private String longitude;
    /**
     * 2=GCJ02，中国国家测绘局坐标系；
     */
    private String latitude;
}
