package com.adx.rtb.domain.bid;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class BidDecisionServiceTest {

    private final BidDecisionService service = new BidDecisionService();

    @Test
    void shouldRejectWhenBudgetTooLow() {
        BidRequest request = new BidRequest("req-1", "slot-1",
            new BigDecimal("1.0000"), new BigDecimal("0.5000"), null);

        BidResponse response = service.decide(request);

        assertThat(response.bidding()).isFalse();
        assertThat(response.message()).contains("预算不足");
    }

    @Test
    void shouldRespectMaxBid() {
        BidRequest request = new BidRequest("req-2", "slot-1",
            new BigDecimal("1.0000"), new BigDecimal("5.0000"), new BigDecimal("1.0500"));

        BidResponse response = service.decide(request);

        assertThat(response.bidding()).isTrue();
        assertThat(response.cpm()).isEqualByComparingTo("1.0500");
    }

    @Test
    void shouldNotExceedBudget() {
        BidRequest request = new BidRequest("req-3", "slot-1",
            new BigDecimal("10.0000"), new BigDecimal("10.1000"), null);

        BidResponse response = service.decide(request);

        assertThat(response.cpm()).isEqualByComparingTo("10.1000");
    }
}

