package com.adx.admin.api;

import com.adx.admin.domain.log.dto.LogBidReqRequest;
import com.adx.admin.domain.log.dto.LogBidReqResponse;
import com.adx.admin.domain.log.service.LogBidReqService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 请求日志查询 API
 */
@RestController
@Tag(name = "日志查询")
@RequestMapping("/api/logs/bid-req")
public class LogBidReqController {

    private final LogBidReqService logBidReqService;

    public LogBidReqController(LogBidReqService logBidReqService) {
        this.logBidReqService = logBidReqService;
    }

    @GetMapping
    @Operation(summary = "获取请求日志列表", description = "查询缺少参数的请求日志")
    public ResponseEntity<LogBidReqResponse> list(LogBidReqRequest request) {
        return ResponseEntity.ok(logBidReqService.list(request));
    }
}

