package com.dezhong.adx.rtb.manager.jinyimu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/08/28 12:03
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JinYiMuImpReq {
    /**
     * 媒体方的广告位id,由ssp提供
     */
    private String tagid;
    /**
     *媒体唯一标识，媒体方对接不填充此值。
     */
    private String mediaid;
    /**
     *RTB竞价底价，仅支持cpm底价，单位千次分。
     */
    private Integer bidfloor;
}
