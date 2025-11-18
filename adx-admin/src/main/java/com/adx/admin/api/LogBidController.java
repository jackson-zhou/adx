package com.adx.admin.api;

import com.adx.admin.domain.log.dto.LogBidRequest;
import com.adx.admin.domain.log.dto.LogBidResponse;
import com.adx.admin.domain.log.service.LogBidService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 竞价日志查询 API
 */
@RestController
@Tag(name = "日志查询")
@RequestMapping("/api/logs/bid")
public class LogBidController {

    private final LogBidService logBidService;

    public LogBidController(LogBidService logBidService) {
        this.logBidService = logBidService;
    }

    @GetMapping
    @Operation(summary = "获取竞价日志列表", description = "查询RTB竞价数据宽表")
    public ResponseEntity<LogBidResponse> list(LogBidRequest request) {
        return ResponseEntity.ok(logBidService.list(request));
    }
}

