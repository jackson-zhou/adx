package com.adx.rtb.domain.track.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 追踪Token负载
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrackingTokenPayload {
    private String requestId;
    private String impId;
    private String bidId;
    private String event;
    private Integer seq;
    private String dspUrl;
    private Long timestamp;
}

