package com.adx.admin.domain.dsp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DSP 广告位列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DspSlotListResponse {
    private List<DspSlotDTO> items;
    private Long total;
    private Integer page;
    private Integer pageSize;
}

