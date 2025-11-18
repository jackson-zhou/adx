package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/24 14:59
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaNative_adReq {
    /**
     * 广告位ID，在yoloho平台注册生成的广告位id
     */
    private String spaceid;
    /**
     * 广告位宽度，单位：px
     */
    private Integer w;
    /**
     * 广告位高度，单位：px
     */
    private Integer h;
}
