package com.dezhong.adx.rtb.controller.req;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/05/09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForwardBiddingReq {
    private BidRequest request;
    private Slot slot;
}
