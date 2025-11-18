package com.adx.rtb.domain.campaign.repository;

import com.adx.rtb.domain.campaign.model.Campaign;
import com.adx.rtb.domain.campaign.model.CampaignStatus;

import java.util.List;
import java.util.Optional;

public interface CampaignRepository {

    List<Campaign> findByStatus(CampaignStatus status);

    Optional<Campaign> findById(Long id);
}

