package com.adx.admin.api;

import com.adx.admin.domain.user.dto.UserDTO;
import com.adx.admin.domain.user.dto.UserListRequest;
import com.adx.admin.domain.user.dto.UserListResponse;
import com.adx.admin.domain.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理 API
 */
@RestController
@Tag(name = "用户管理")
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "获取用户列表")
    public ResponseEntity<UserListResponse> list(UserListRequest request) {
        return ResponseEntity.ok(userService.list(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取用户")
    public ResponseEntity<UserDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getById(id));
    }

    @PostMapping
    @Operation(summary = "创建用户")
    public ResponseEntity<Void> create(@RequestBody UserDTO user) {
        userService.create(user);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新用户")
    public ResponseEntity<Void> update(@PathVariable Integer id, @RequestBody UserDTO user) {
        user.setAccountId(id);
        userService.update(user);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "更新用户状态")
    public ResponseEntity<Void> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        userService.updateStatus(id, status);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/password")
    @Operation(summary = "更新用户密码")
    public ResponseEntity<Void> updatePassword(@PathVariable Integer id, @RequestParam String password) {
        userService.updatePassword(id, password);
        return ResponseEntity.ok().build();
    }
}

