package com.adx.admin.domain.dsp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DSP 广告位 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DspSlotDTO {
    private Integer dspSlotId;
    private Integer dspId;
    private Integer slotTypeId;
    private String dspSlotName;
    private String dspSlotCode;
    private String dspSlotExt;
    private Integer billingType;
    private Integer settlementType;
    private Integer cpmPrice;
    private Integer maxQps;
    private Integer isEnable;
    private String appName;
    private String appBundle;
    private String appVer;
    private String budget;
    private Integer evenlyStatus;
    private Integer flowType;
    private Integer flowSize;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

