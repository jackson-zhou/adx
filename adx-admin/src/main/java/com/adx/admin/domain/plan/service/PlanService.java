package com.adx.admin.domain.plan.service;

import com.adx.admin.domain.plan.dto.PlanDTO;
import com.adx.admin.domain.plan.dto.PlanListRequest;
import com.adx.admin.domain.plan.dto.PlanListResponse;

/**
 * 广告计划服务接口
 */
public interface PlanService {
    PlanListResponse list(PlanListRequest request);
    PlanDTO getById(Integer planId);
    void create(PlanDTO plan);
    void update(PlanDTO plan);
    void delete(Integer planId);
    void updateState(Integer planId, Integer state);
}

