package com.adx.rtb.domain.dsp.adapter;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.slot.model.BiddingSlot;

/**
 * 参数适配器接口
 * 用于将标准 BidRequest 转换为 DSP 特定格式，以及将 DSP 响应转换为标准 BidResponse
 */
public interface ParamAdapter<Q, S> {
    /**
     * 将标准 BidRequest 转换为 DSP 请求格式
     */
    Q convertRequest(FullBidRequest bidRequest, BiddingSlot slot);
    
    /**
     * 将 DSP 响应转换为标准 BidResponse
     */
    FullBidResponse convertResponse(Q request, S response, FullBidRequest bidRequest, BiddingSlot slot);
}

