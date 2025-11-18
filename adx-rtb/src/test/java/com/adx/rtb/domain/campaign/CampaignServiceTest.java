package com.adx.rtb.domain.campaign;

import com.adx.rtb.domain.campaign.model.Campaign;
import com.adx.rtb.domain.campaign.model.CampaignStatus;
import com.adx.rtb.domain.campaign.repository.CampaignRepository;
import com.adx.rtb.domain.campaign.service.CampaignService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class CampaignServiceTest {

    private CampaignRepository repository;
    private CampaignService campaignService;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(CampaignRepository.class);
        campaignService = new CampaignService(repository);
    }

    @Test
    void shouldListActiveCampaigns() {
        Campaign campaign = new Campaign(1L, "Demo", CampaignStatus.ACTIVE,
            new BigDecimal("100.00"), new BigDecimal("10.00"),
            Instant.parse("2024-01-01T00:00:00Z"), null);
        when(repository.findByStatus(CampaignStatus.ACTIVE)).thenReturn(List.of(campaign));

        var result = campaignService.listActive();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).name()).isEqualTo("Demo");
    }

    @Test
    void shouldFindCampaignById() {
        Campaign campaign = new Campaign(2L, "Test", CampaignStatus.PAUSED,
            new BigDecimal("50.00"), new BigDecimal("5.00"),
            Instant.parse("2024-01-01T00:00:00Z"), null);
        when(repository.findById(2L)).thenReturn(Optional.of(campaign));

        var result = campaignService.findById(2L);

        assertThat(result).isPresent();
        assertThat(result.orElseThrow().status()).isEqualTo(CampaignStatus.PAUSED);
    }
}

