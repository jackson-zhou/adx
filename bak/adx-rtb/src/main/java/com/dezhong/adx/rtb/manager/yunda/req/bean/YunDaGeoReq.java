package com.dezhong.adx.rtb.manager.yunda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/5/8 11:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YunDaGeoReq {
    /**
     * 经度，传递该参数可以基于用户位置更加
     * 精准的投放广告
     */
    private Float lon;
    /**
     * 纬度，传递该参数可以基于用户位置更加精准的投放广告
     */
    private Float lat;
}
