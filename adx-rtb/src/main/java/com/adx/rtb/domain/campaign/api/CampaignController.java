package com.adx.rtb.domain.campaign.api;

import com.adx.rtb.domain.campaign.dto.CampaignSummary;
import com.adx.rtb.domain.campaign.service.CampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@Tag(name = "投放计划")
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    @GetMapping("/active")
    @Operation(summary = "列出所有进行中的投放计划")
    public List<CampaignSummary> activeCampaigns() {
        return campaignService.listActive();
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 查询投放计划")
    public CampaignSummary findById(@PathVariable Long id) {
        return campaignService.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Campaign not found: " + id));
    }
}

