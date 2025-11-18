package com.adx.admin.api;

import com.adx.admin.domain.creative.dto.CreativeDTO;
import com.adx.admin.domain.creative.dto.CreativeListRequest;
import com.adx.admin.domain.creative.dto.CreativeListResponse;
import com.adx.admin.domain.creative.service.CreativeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 创意管理 API
 */
@RestController
@Tag(name = "创意管理")
@RequestMapping("/api/creatives")
public class CreativeController {

    private final CreativeService creativeService;

    public CreativeController(CreativeService creativeService) {
        this.creativeService = creativeService;
    }

    @GetMapping
    @Operation(summary = "获取创意列表")
    public ResponseEntity<CreativeListResponse> list(CreativeListRequest request) {
        return ResponseEntity.ok(creativeService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取创意")
    public ResponseEntity<CreativeDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(creativeService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建创意")
    public ResponseEntity<Void> create(@RequestBody CreativeDTO creative) {
        creativeService.create(creative);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新创意")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody CreativeDTO creative) {
        creative.setCreativeId(id);
        creativeService.update(creative);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除创意")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        creativeService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/audit")
    @Operation(summary = "审核创意")
    public ResponseEntity<Void> audit(
        @PathVariable Integer id,
        @RequestParam Integer status,
        @RequestParam(required = false) String reason
    ) {
        creativeService.audit(id, status, reason);
        return ResponseEntity.ok().build();
    }
}

