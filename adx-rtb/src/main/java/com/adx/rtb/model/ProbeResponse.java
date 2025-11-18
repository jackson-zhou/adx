package com.adx.rtb.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "探活/连通性检测结果")
public record ProbeResponse(
    @Schema(description = "是否成功") boolean success,
    @Schema(description = "附加信息") String message,
    @Schema(description = "结果时间戳（UTC）") Instant timestamp
) {

    public static ProbeResponse ok(String message) {
        return new ProbeResponse(true, message, Instant.now());
    }

    public static ProbeResponse failed(String message) {
        return new ProbeResponse(false, message, Instant.now());
    }
}

