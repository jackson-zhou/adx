package com.adx.admin.domain.dsp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DSP DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DspDTO {
    private Integer dspId;
    private Integer accountId;
    private String dspName;
    private Integer dspType;
    private String bidUrl;
    private String ekey;
    private String priceMacro;
}

