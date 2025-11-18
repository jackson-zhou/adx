package com.adx.admin.api;

import com.adx.admin.domain.channel.dto.ChannelDTO;
import com.adx.admin.domain.channel.dto.ChannelListRequest;
import com.adx.admin.domain.channel.dto.ChannelListResponse;
import com.adx.admin.domain.channel.dto.ChannelNameResponse;
import com.adx.admin.domain.channel.service.ChannelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 渠道管理 API
 */
@RestController
@Tag(name = "渠道管理")
@RequestMapping("/api/channels")
public class ChannelController {

    private final ChannelService channelService;

    public ChannelController(ChannelService channelService) {
        this.channelService = channelService;
    }

    @GetMapping
    @Operation(summary = "获取渠道列表")
    public ResponseEntity<ChannelListResponse> list(ChannelListRequest request) {
        return ResponseEntity.ok(channelService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取渠道")
    public ResponseEntity<ChannelDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(channelService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建渠道")
    public ResponseEntity<Void> create(@RequestBody ChannelDTO channel) {
        channelService.create(channel);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新渠道")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody ChannelDTO channel) {
        channel.setChannelId(id);
        channelService.update(channel);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除渠道")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        channelService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/names")
    @Operation(summary = "获取渠道名称列表")
    public ResponseEntity<ChannelNameResponse> getChannelNames(@RequestParam(required = false) Integer channelType) {
        return ResponseEntity.ok(channelService.getChannelNames(channelType));
    }
}

