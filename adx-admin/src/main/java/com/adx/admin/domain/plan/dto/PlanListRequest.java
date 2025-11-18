package com.adx.admin.domain.plan.dto;

import lombok.Data;

/**
 * 广告计划列表请求
 */
@Data
public class PlanListRequest {
    private Integer page = 1;
    private Integer pageSize = 20;
    private String searchKey;
    private Integer state;
    private Integer startTime;
    private Integer endTime;
}

