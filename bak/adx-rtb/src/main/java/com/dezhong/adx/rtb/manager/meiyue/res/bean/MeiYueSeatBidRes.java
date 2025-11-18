package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/24 12:16.
 */
@Data
public class MeiYueSeatBidRes {
    /**
     * bid 信息
     */
    private List<MeiYueBidRes> bid;
}
