package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/4/2 10:46.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbImpReq {
    /**
     * Imp 对象的唯一标识，开发者自行生成，需保
     * 证其唯—性
     */
    private String id;
    /**
     * 广告位 id
     */
    private String tagid;
    /**
     * 对象信息（单图/三图信息流、插屏、开屏、
     * banner）
     */
    private LtmbNativesReq natives;
    /**
     * video 对象信息（非激励视频、激励视频）
     */
    private LtmbVideoReq video;
    /**
     * 是否支持 deeplink， 0-不支持 1-支持（默认 0）
     */
    private Integer dplink;
}
