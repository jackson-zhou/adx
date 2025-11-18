package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2022/11/22 16:38.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiExtReq {
    /**
     * 表示扫描到的WIFI 列表（3 个或者至少 1 个）, 以’,’ 逗号分割
     */
    private String wifi;
    /**
     * ⽆线网SSID名称，如获取不到可传空，例如： wifi ssid MGSSID
     */
    private String ssid;
    /**
     * 表示客户端所在位置的定位半径，单位米
     */
    private Double radius;
}
