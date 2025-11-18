package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/23 11:39
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouGeoInfoBeanReq {
    /**
     * 设备所处纬度
     */
    private Double latitude;
    /**
     * 设备所处经度
     */
    private Double longitude;
}
