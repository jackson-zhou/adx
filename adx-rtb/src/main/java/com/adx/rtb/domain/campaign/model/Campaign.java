package com.adx.rtb.domain.campaign.model;

import java.math.BigDecimal;
import java.time.Instant;

public record Campaign(
    Long id,
    String name,
    CampaignStatus status,
    BigDecimal dailyBudget,
    BigDecimal spent,
    Instant startAt,
    Instant endAt
) {
}

