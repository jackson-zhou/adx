package com.adx.rtb.domain.bid;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record BidRequest(
    @NotBlank String requestId,
    @NotBlank String slotId,
    @NotNull @DecimalMin("0.01") BigDecimal floorPrice,
    @NotNull @DecimalMin("0.00") BigDecimal bidderBudget,
    @DecimalMin("0.00") BigDecimal maxBid
) {

    public BidRequest {
        Objects.requireNonNull(requestId, "requestId must not be null");
        Objects.requireNonNull(slotId, "slotId must not be null");
        Objects.requireNonNull(floorPrice, "floorPrice must not be null");
        Objects.requireNonNull(bidderBudget, "bidderBudget must not be null");

        floorPrice = floorPrice.setScale(4, RoundingMode.HALF_UP);
        bidderBudget = bidderBudget.setScale(4, RoundingMode.HALF_UP);
        if (maxBid != null) {
            maxBid = maxBid.setScale(4, RoundingMode.HALF_UP);
        }
    }
}

