package com.adx.admin.domain.plan.service.impl;

import com.adx.admin.domain.plan.dto.PlanDTO;
import com.adx.admin.domain.plan.dto.PlanListRequest;
import com.adx.admin.domain.plan.dto.PlanListResponse;
import com.adx.admin.domain.plan.model.Plan;
import com.adx.admin.domain.plan.repository.PlanRepository;
import com.adx.admin.domain.plan.service.PlanService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 广告计划服务实现
 */
@Service
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    public PlanServiceImpl(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    @Override
    public PlanListResponse list(PlanListRequest request) {
        List<PlanListResponse.PlanListItem> items = planRepository.findAll(request);
        Long total = planRepository.count(request);

        return PlanListResponse.builder()
                .items(items)
                .total(total)
                .page(request.getPage())
                .pageSize(request.getPageSize())
                .build();
    }

    @Override
    public PlanDTO getById(Integer planId) {
        return planRepository.findById(planId)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("广告计划不存在: " + planId));
    }

    @Override
    @Transactional
    public void create(PlanDTO planDTO) {
        Plan plan = toEntity(planDTO);
        if (plan.getCreationTime() == null) {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
            plan.setCreationTime(Integer.parseInt(formatter.format(new Date())));
        }
        if (plan.getState() == null) {
            plan.setState(1); // 默认开启
        }
        planRepository.save(plan);
    }

    @Override
    @Transactional
    public void update(PlanDTO planDTO) {
        Plan existingPlan = planRepository.findById(planDTO.getPlanId())
                .orElseThrow(() -> new RuntimeException("广告计划不存在: " + planDTO.getPlanId()));

        Plan plan = toEntity(planDTO);
        plan.setCreationTime(existingPlan.getCreationTime()); // 保持创建时间不变
        planRepository.update(plan);
    }

    @Override
    @Transactional
    public void delete(Integer planId) {
        planRepository.delete(planId);
    }

    @Override
    @Transactional
    public void updateState(Integer planId, Integer state) {
        Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("广告计划不存在: " + planId));
        plan.setState(state);
        planRepository.update(plan);
    }

    private PlanDTO toDTO(Plan plan) {
        return PlanDTO.builder()
                .planId(plan.getPlanId())
                .creationTime(plan.getCreationTime())
                .tpid(plan.getTpid())
                .dspId(plan.getDspId())
                .dspSlotId(plan.getDspSlotId())
                .planName(plan.getPlanName())
                .controlWay(plan.getControlWay())
                .dailyWeight(plan.getDailyWeight())
                .startTime(plan.getStartTime())
                .endTime(plan.getEndTime())
                .putTime(plan.getPutTime())
                .isEvenly(plan.getIsEvenly())
                .modelIds(plan.getModelIds())
                .putWay(plan.getPutWay())
                .testUrl(plan.getTestUrl())
                .state(plan.getState())
                .build();
    }

    private Plan toEntity(PlanDTO dto) {
        return Plan.builder()
                .planId(dto.getPlanId())
                .creationTime(dto.getCreationTime())
                .tpid(dto.getTpid())
                .dspId(dto.getDspId())
                .dspSlotId(dto.getDspSlotId())
                .planName(dto.getPlanName())
                .controlWay(dto.getControlWay())
                .dailyWeight(dto.getDailyWeight())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .putTime(dto.getPutTime())
                .isEvenly(dto.getIsEvenly())
                .modelIds(dto.getModelIds())
                .putWay(dto.getPutWay())
                .testUrl(dto.getTestUrl())
                .state(dto.getState())
                .build();
    }
}

