package com.adx.rtb.domain.campaign.dto;

import com.adx.rtb.domain.campaign.model.CampaignStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record CampaignSummary(
    Long id,
    String name,
    CampaignStatus status,
    BigDecimal dailyBudget,
    BigDecimal spent,
    Instant startAt,
    Instant endAt
) {
}

