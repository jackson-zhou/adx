package com.adx.rtb.api;

import com.adx.rtb.api.forward.dto.ForwardBiddingRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.manager.RequestServiceManager;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 转发竞价接口
 * 用于内部调试和测试
 * 迁移自旧代码的 ForwardController
 */
@Slf4j
@RestController
@Tag(name = "转发竞价")
@RequestMapping("/forward")
public class ForwardController {

    private final RequestServiceManager requestServiceManager;

    public ForwardController(RequestServiceManager requestServiceManager) {
        this.requestServiceManager = requestServiceManager;
    }

    @PostMapping("/bidding")
    @Operation(summary = "转发竞价请求", description = "内部调试用的转发竞价接口")
    public ResponseEntity<List<FullBidResponse>> handleBidRequest(@RequestBody ForwardBiddingRequest req) {
        Map<String, String> context = MDC.getCopyOfContextMap();
        try {
            List<FullBidResponse> responses = requestServiceManager.normalBidding(
                    context, req.getRequest(), req.getSlot());
            log.info("forward bidding slotId:{}, dspId:{}, result size:{}",
                    req.getSlot() != null ? req.getSlot().getSlotId() : null,
                    req.getSlot() != null ? req.getSlot().getDspId() : null,
                    responses != null ? responses.size() : 0);
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            log.error("forward bidding error", e);
            throw new RuntimeException("转发竞价失败", e);
        }
    }
}

