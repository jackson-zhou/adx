package com.dezhong.adx.rtb.manager.fengfei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl Created on 2022/11/21 11:37.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FengFeiDealReq {
    /**
     * 交易类型（目前只支持 RTB）
     * 1.rtb;
     */
    private Integer type;
    /**
     * 每千次曝光底价，单位：人民币分注：RTB 交易必填
     */
    private Integer bidfloor;
}
