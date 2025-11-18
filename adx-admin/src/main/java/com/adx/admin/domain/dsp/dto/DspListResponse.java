package com.adx.admin.domain.dsp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DSP 列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DspListResponse {
    private List<DspDTO> items;
    private Long total;
    private Integer page;
    private Integer pageSize;
}

