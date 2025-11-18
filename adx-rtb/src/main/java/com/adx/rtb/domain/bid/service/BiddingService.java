package com.adx.rtb.domain.bid.service;

import com.adx.rtb.domain.bid.BidRequest;
import com.adx.rtb.domain.bid.BidResponse;

/**
 * 竞价服务接口
 */
public interface BiddingService {
    /**
     * 执行竞价
     * @param request 竞价请求
     * @return 竞价响应，如果没有匹配则返回 null
     */
    BidResponse bidding(BidRequest request);
}

