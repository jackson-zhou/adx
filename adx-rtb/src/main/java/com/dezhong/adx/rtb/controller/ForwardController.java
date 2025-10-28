package com.dezhong.adx.rtb.controller;

import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.controller.req.ForwardBiddingReq;
import com.dezhong.adx.rtb.manager.RequestServiceManager;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @author by cjf on 2022/05/09.
 */
@Slf4j
@RestController
@RequestMapping("forward")
public class ForwardController {


    @PostMapping("bidding")
    public List<BidResponse> handleBidRequest(@RequestBody ForwardBiddingReq req) {
        Map<String, String> context = MDC.getCopyOfContextMap();
        return RequestServiceManager.normalBidding(context, req.getRequest(), req.getSlot());
    }
}
