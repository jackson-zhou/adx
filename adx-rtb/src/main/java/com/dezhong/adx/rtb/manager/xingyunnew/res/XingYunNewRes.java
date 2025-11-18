package com.dezhong.adx.rtb.manager.xingyunnew.res;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/8/28 11:39.
 */
@Data
public class XingYunNewRes {
    /**
     * 1有⼴告, 0⽆⼴告
     */
    private Integer ret;
    /**
     * ret=1时必传
     */
    private List<XingYunNewBidRes> bids;
}
