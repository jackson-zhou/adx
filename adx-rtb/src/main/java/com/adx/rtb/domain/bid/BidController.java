package com.adx.rtb.domain.bid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "竞价决策")
@RequestMapping("/api/bid")
public class BidController {

    private final BidDecisionService bidDecisionService;

    public BidController(BidDecisionService bidDecisionService) {
        this.bidDecisionService = bidDecisionService;
    }

    @PostMapping("/decide")
    @Operation(summary = "根据请求计算出价结果")
    public BidResponse decide(@Valid @RequestBody BidRequest request) {
        return bidDecisionService.decide(request);
    }
}

