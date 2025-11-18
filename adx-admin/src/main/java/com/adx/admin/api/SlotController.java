package com.adx.admin.api;

import com.adx.admin.domain.slot.dto.SlotDTO;
import com.adx.admin.domain.slot.dto.SlotListRequest;
import com.adx.admin.domain.slot.dto.SlotListResponse;
import com.adx.admin.domain.slot.service.SlotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 广告位管理 API
 */
@RestController
@Tag(name = "广告位管理")
@RequestMapping("/api/slots")
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @GetMapping
    @Operation(summary = "获取广告位列表")
    public ResponseEntity<SlotListResponse> list(SlotListRequest request) {
        return ResponseEntity.ok(slotService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取广告位")
    public ResponseEntity<SlotDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(slotService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建广告位")
    public ResponseEntity<Void> create(@RequestBody SlotDTO slot) {
        slotService.create(slot);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新广告位")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody SlotDTO slot) {
        slot.setSlotId(id);
        slotService.update(slot);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除广告位")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        slotService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/names")
    @Operation(summary = "获取广告位名称列表")
    public ResponseEntity<List<SlotDTO>> getSlotNames(@RequestParam(required = false) Integer channelId) {
        return ResponseEntity.ok(slotService.getSlotNames(channelId));
    }
}

