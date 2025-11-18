package com.adx.rtb.api;

import com.adx.rtb.model.ProbeResponse;
import com.adx.rtb.service.ProbeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "连通性探针")
@RequestMapping("/api/probe")
public class ProbeController {

    private final ProbeService probeService;

    public ProbeController(ProbeService probeService) {
        this.probeService = probeService;
    }

    @GetMapping("/db")
    @Operation(summary = "检测数据库连接")
    public ProbeResponse database() {
        return probeService.checkDatabase();
    }

    @GetMapping("/redis")
    @Operation(summary = "检测 Redis 连接")
    public ProbeResponse redis() {
        return probeService.checkRedis();
    }
}

