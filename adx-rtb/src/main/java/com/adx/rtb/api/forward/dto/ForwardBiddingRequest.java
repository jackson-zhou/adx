package com.adx.rtb.api.forward.dto;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.Data;

/**
 * 转发竞价请求
 */
@Data
public class ForwardBiddingRequest {
    private FullBidRequest request;
    private BiddingSlot slot;
}

