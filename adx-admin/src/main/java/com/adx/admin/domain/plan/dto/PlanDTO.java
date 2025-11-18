package com.adx.admin.domain.plan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 广告计划 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlanDTO {
    private Integer planId;
    private Integer creationTime;
    private Integer tpid;
    private Integer dspId;
    private Integer dspSlotId;
    private String planName;
    private Integer controlWay; // 0-控制展示量 1-控制点击量 2-控制唤醒量
    private Integer dailyWeight; // 日量级
    private String startTime;
    private String endTime;
    private String putTime;
    private Integer isEvenly; // 0-否 1-是
    private String modelIds;
    private Integer putWay; // 0-通透 1-定向投放
    private String testUrl;
    private Integer state; // 0-暂停 1-开启 2-删除
}

