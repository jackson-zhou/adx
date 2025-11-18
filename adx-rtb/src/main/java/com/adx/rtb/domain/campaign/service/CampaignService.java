package com.adx.rtb.domain.campaign.service;

import com.adx.rtb.domain.campaign.dto.CampaignSummary;
import com.adx.rtb.domain.campaign.model.Campaign;
import com.adx.rtb.domain.campaign.model.CampaignStatus;
import com.adx.rtb.domain.campaign.repository.CampaignRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    public List<CampaignSummary> listActive() {
        return campaignRepository.findByStatus(CampaignStatus.ACTIVE)
            .stream()
            .map(this::toSummary)
            .toList();
    }

    public Optional<CampaignSummary> findById(Long id) {
        return campaignRepository.findById(id).map(this::toSummary);
    }

    private CampaignSummary toSummary(Campaign campaign) {
        return new CampaignSummary(
            campaign.id(),
            campaign.name(),
            campaign.status(),
            campaign.dailyBudget(),
            campaign.spent(),
            campaign.startAt(),
            campaign.endAt()
        );
    }
}

