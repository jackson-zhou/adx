package com.adx.admin.api;

import com.adx.admin.domain.log.dto.LogBidResRequest;
import com.adx.admin.domain.log.dto.LogBidResResponse;
import com.adx.admin.domain.log.service.LogBidResService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 响应日志查询 API
 */
@RestController
@Tag(name = "日志查询")
@RequestMapping("/api/logs/bid-res")
public class LogBidResController {

    private final LogBidResService logBidResService;

    public LogBidResController(LogBidResService logBidResService) {
        this.logBidResService = logBidResService;
    }

    @GetMapping
    @Operation(summary = "获取响应日志列表", description = "查询缺少参数的响应日志")
    public ResponseEntity<LogBidResResponse> list(LogBidResRequest request) {
        return ResponseEntity.ok(logBidResService.list(request));
    }
}

