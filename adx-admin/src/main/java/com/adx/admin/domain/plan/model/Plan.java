package com.adx.admin.domain.plan.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 广告计划实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Plan {
    private Integer planId;
    private Integer creationTime;
    private Integer tpid;
    private Integer dspId;
    private Integer dspSlotId;
    private String planName;
    private Integer controlWay;
    private Integer dailyWeight;
    private String startTime;
    private String endTime;
    private String putTime;
    private Integer isEvenly;
    private String modelIds;
    private Integer putWay;
    private String testUrl;
    private Integer state;
}

