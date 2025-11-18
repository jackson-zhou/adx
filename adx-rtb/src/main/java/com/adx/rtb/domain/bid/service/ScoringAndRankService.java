package com.adx.rtb.domain.bid.service;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.slot.model.BiddingSlot;

import java.util.List;

/**
 * 评分排序服务
 * 迁移自旧代码的 ScoringAndRank
 */
public interface ScoringAndRankService {
    /**
     * 计算利润
     * @param request 竞价请求
     * @param slot 广告位
     * @return 修改后的请求
     */
    FullBidRequest profitCalculation(FullBidRequest request, BiddingSlot slot);

    /**
     * 竞价规则入口
     * @param responses 候选响应列表
     * @return 获胜者
     */
    FullBidResponse biddingRules(List<FullBidResponse> responses);
}

