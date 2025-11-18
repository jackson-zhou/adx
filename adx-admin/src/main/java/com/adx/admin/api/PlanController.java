package com.adx.admin.api;

import com.adx.admin.domain.plan.dto.PlanDTO;
import com.adx.admin.domain.plan.dto.PlanListRequest;
import com.adx.admin.domain.plan.dto.PlanListResponse;
import com.adx.admin.domain.plan.service.PlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 广告计划管理 API
 */
@RestController
@Tag(name = "广告计划管理")
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    @Operation(summary = "获取广告计划列表")
    public ResponseEntity<PlanListResponse> list(PlanListRequest request) {
        return ResponseEntity.ok(planService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取广告计划")
    public ResponseEntity<PlanDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(planService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建广告计划")
    public ResponseEntity<Void> create(@RequestBody PlanDTO plan) {
        planService.create(plan);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新广告计划")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody PlanDTO plan) {
        plan.setPlanId(id);
        planService.update(plan);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除广告计划")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        planService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/state")
    @Operation(summary = "更新广告计划状态")
    public ResponseEntity<Void> updateState(@PathVariable Integer id, @RequestParam Integer state) {
        planService.updateState(id, state);
        return ResponseEntity.ok().build();
    }
}

