package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;

public interface BiddingService {

    BidResponse bidding(BidRequest bidRequest);
}
