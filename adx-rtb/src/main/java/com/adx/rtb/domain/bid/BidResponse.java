package com.adx.rtb.domain.bid;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;

@Schema(description = "竞价决策返回信息")
public record BidResponse(
    @Schema(description = "请求 ID") String requestId,
    @Schema(description = "是否出价") boolean bidding,
    @Schema(description = "建议 CPM") BigDecimal cpm,
    @Schema(description = "提示") String message,
    @Schema(description = "时间戳") Instant timestamp
) {

    public static BidResponse rejected(String requestId, String message) {
        return new BidResponse(requestId, false, BigDecimal.ZERO, message, Instant.now());
    }

    public static BidResponse accepted(String requestId, BigDecimal cpm, String message) {
        return new BidResponse(requestId, true, cpm, message, Instant.now());
    }
}

