package com.adx.rtb.domain.bid.service;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.slot.model.BiddingSlot;

/**
 * Slot 匹配服务
 * 迁移自旧代码的 SlotMatch
 */
public interface SlotMatchService {
    /**
     * 基础 Slot 匹配
     * @param slot 广告位信息
     * @param request 竞价请求
     * @return true 表示通过匹配
     */
    boolean baseSlotMatching(BiddingSlot slot, FullBidRequest request);
}

