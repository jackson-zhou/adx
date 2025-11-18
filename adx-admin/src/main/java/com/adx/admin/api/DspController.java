package com.adx.admin.api;

import com.adx.admin.domain.dsp.dto.DspDTO;
import com.adx.admin.domain.dsp.dto.DspListRequest;
import com.adx.admin.domain.dsp.dto.DspListResponse;
import com.adx.admin.domain.dsp.dto.DspSlotDTO;
import com.adx.admin.domain.dsp.dto.DspSlotListRequest;
import com.adx.admin.domain.dsp.dto.DspSlotListResponse;
import com.adx.admin.domain.dsp.service.DspService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * DSP 管理 API
 */
@RestController
@Tag(name = "DSP 管理")
@RequestMapping("/api/dsps")
public class DspController {

    private final DspService dspService;

    public DspController(DspService dspService) {
        this.dspService = dspService;
    }

    @GetMapping
    @Operation(summary = "获取 DSP 列表")
    public ResponseEntity<DspListResponse> list(DspListRequest request) {
        return ResponseEntity.ok(dspService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取 DSP")
    public ResponseEntity<DspDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(dspService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建 DSP")
    public ResponseEntity<Void> create(@RequestBody DspDTO dsp) {
        dspService.create(dsp);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新 DSP")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody DspDTO dsp) {
        dsp.setDspId(id);
        dspService.update(dsp);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/slots")
    @Operation(summary = "获取 DSP 广告位列表")
    public ResponseEntity<DspSlotListResponse> listSlots(
        @PathVariable Integer id,
        DspSlotListRequest request
    ) {
        request.setDspId(id);
        return ResponseEntity.ok(dspService.listSlots(request));
    }

    @GetMapping("/slots/{slotId}")
    @Operation(summary = "根据 ID 获取 DSP 广告位")
    public ResponseEntity<DspSlotDTO> getSlotById(@PathVariable Integer slotId) {
        return ResponseEntity.ok(dspService.getSlotById(slotId));
    }

    @PostMapping("/slots")
    @Operation(summary = "创建 DSP 广告位")
    public ResponseEntity<Void> createSlot(@RequestBody DspSlotDTO slot) {
        dspService.createSlot(slot);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/slots/{slotId}")
    @Operation(summary = "更新 DSP 广告位")
    public ResponseEntity<Void> updateSlot(@PathVariable Integer slotId, @RequestBody DspSlotDTO slot) {
        slot.setDspSlotId(slotId);
        dspService.updateSlot(slot);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/slots/{slotId}")
    @Operation(summary = "删除 DSP 广告位")
    public ResponseEntity<Void> deleteSlot(@PathVariable Integer slotId) {
        dspService.deleteSlot(slotId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "更新 DSP 状态")
    public ResponseEntity<Void> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        dspService.updateStatus(id, status);
        return ResponseEntity.ok().build();
    }
}

