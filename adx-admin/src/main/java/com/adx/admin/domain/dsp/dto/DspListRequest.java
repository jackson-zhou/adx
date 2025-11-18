package com.adx.admin.domain.dsp.dto;

import lombok.Data;

/**
 * DSP 列表查询请求
 */
@Data
public class DspListRequest {
    private Integer page = 1;
    private Integer pageSize = 10;
    private String dspName;
    private Integer dspType;
}

