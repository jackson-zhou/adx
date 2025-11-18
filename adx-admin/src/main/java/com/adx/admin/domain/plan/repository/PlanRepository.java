package com.adx.admin.domain.plan.repository;

import com.adx.admin.domain.plan.dto.PlanListRequest;
import com.adx.admin.domain.plan.dto.PlanListResponse;
import com.adx.admin.domain.plan.model.Plan;

import java.util.List;
import java.util.Optional;

/**
 * 广告计划仓储接口
 */
public interface PlanRepository {
    List<PlanListResponse.PlanListItem> findAll(PlanListRequest request);
    Long count(PlanListRequest request);
    Optional<Plan> findById(Integer planId);
    void save(Plan plan);
    void update(Plan plan);
    void delete(Integer planId);
}

