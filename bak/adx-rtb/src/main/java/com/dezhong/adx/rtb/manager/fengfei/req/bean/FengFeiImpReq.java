package com.dezhong.adx.rtb.manager.fengfei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl Created on 2022/11/21 11:39.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FengFeiImpReq {
    /**
     * 广告位 ID，创建广告位时获得的 ID
     */
    private String adid;
    /**
     * 交易对象
     */
    private FengFeiDealReq deal;
}
