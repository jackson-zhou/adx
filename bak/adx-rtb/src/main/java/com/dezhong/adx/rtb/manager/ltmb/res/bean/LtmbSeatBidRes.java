package com.dezhong.adx.rtb.manager.ltmb.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/4/2 11:34.
 */
@Data
public class LtmbSeatBidRes {
    /**
     * 响应信息
     */
    private List<LtmbBidRes> Bid;
}
