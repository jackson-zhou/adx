package com.adx.rtb.domain.dsp.adapter;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.slot.model.BiddingSlot;

import java.util.List;

/**
 * DSP 请求服务接口
 * 迁移自旧代码的 RequestService
 */
public interface RequestService {
    /**
     * 竞价请求
     */
    List<FullBidResponse> bidding(FullBidRequest bidRequest, BiddingSlot slot);
    
    /**
     * 价格加密
     */
    default String cryptoPrice(FullBidResponse bidResponse, BiddingSlot slot) {
        return null;
    }
    
    /**
     * 失败报告
     */
    default void lossReport(FullBidResponse bidResponse, BiddingSlot slot) {
        // 默认实现为空
    }
}

