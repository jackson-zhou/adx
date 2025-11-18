package com.adx.admin.api;

import com.adx.admin.domain.app.dto.AppDTO;
import com.adx.admin.domain.app.dto.AppListRequest;
import com.adx.admin.domain.app.dto.AppListResponse;
import com.adx.admin.domain.app.dto.AppNameResponse;
import com.adx.admin.domain.app.service.AppService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 应用管理 API
 */
@RestController
@Tag(name = "应用管理")
@RequestMapping("/api/apps")
public class AppController {

    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping
    @Operation(summary = "获取应用列表")
    public ResponseEntity<AppListResponse> list(AppListRequest request) {
        return ResponseEntity.ok(appService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取应用")
    public ResponseEntity<AppDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(appService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建应用")
    public ResponseEntity<Void> create(@RequestBody AppDTO app) {
        appService.create(app);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新应用")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody AppDTO app) {
        app.setAppId(id);
        appService.update(app);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除应用")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        appService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "更新应用状态")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Integer id,
            @RequestParam Integer status,
            @RequestParam(required = false) String auditDesc) {
        appService.updateStatus(id, status, auditDesc);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/names")
    @Operation(summary = "获取应用名称列表")
    public ResponseEntity<AppNameResponse> getAppNames(@RequestParam(required = false) Integer channelId) {
        return ResponseEntity.ok(appService.getAppNames(channelId));
    }
}

