package com.adx.admin.domain.dsp.dto;

import lombok.Data;

/**
 * DSP 广告位列表查询请求
 */
@Data
public class DspSlotListRequest {
    private Integer page = 1;
    private Integer pageSize = 10;
    private Integer dspId;
    private Integer dspSlotId;
    private String dspSlotName;
    private Integer isEnable;
}

