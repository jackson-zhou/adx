package com.adx.rtb.domain.dsp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DSP 信息实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Dsp {
    private Integer dspId;
    private Integer accountId;
    private String dspName;
    private Integer dspType;
    private String bidUrl;
    private String ekey;
    private String priceMacro;
}

