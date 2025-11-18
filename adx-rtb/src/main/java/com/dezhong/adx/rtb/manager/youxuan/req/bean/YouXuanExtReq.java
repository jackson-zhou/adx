package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanExtReq {
    /**
     * 表示扫描到的WIFI 列表（3 个或者至少 1 个）,以’,’ 逗号分割
     */
    private String wifi;
    /**
     * 无线网SSID名称，如获取不到可传空，例如： wifi ssid MGSSID
     */
    private String ssid;
    /**
     * 表示客户端所在位置的定位半径，单位米
     */
    private Double radius;
}
