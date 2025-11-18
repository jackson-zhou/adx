package com.adx.rtb.domain.bid;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

@Service
public class BidDecisionService {

    private static final BigDecimal SURGE_RATIO = new BigDecimal("1.05");

    public BidResponse decide(BidRequest request) {
        Objects.requireNonNull(request, "request must not be null");

        if (request.bidderBudget().compareTo(request.floorPrice()) < 0) {
            return BidResponse.rejected(request.requestId(), "预算不足，放弃竞价");
        }

        BigDecimal cpm = request.floorPrice().multiply(SURGE_RATIO);
        if (request.maxBid() != null && cpm.compareTo(request.maxBid()) > 0) {
            cpm = request.maxBid();
        }

        if (cpm.compareTo(request.bidderBudget()) > 0) {
            cpm = request.bidderBudget();
        }

        cpm = cpm.setScale(4, RoundingMode.HALF_UP);
        return BidResponse.accepted(request.requestId(), cpm, "满足出价条件");
    }
}

