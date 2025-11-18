package com.adx.admin.api;

import com.adx.admin.domain.auth.dto.RouterResponse;
import com.adx.admin.domain.auth.dto.UpdatePasswordRequest;
import com.adx.admin.domain.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@Tag(name = "认证管理")
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        String token = authService.login(request.username(), request.password());
        return ResponseEntity.ok(Map.of("token", token, "username", request.username()));
    }

    @PostMapping("/logout")
    @Operation(summary = "用户登出")
    public ResponseEntity<Map<String, String>> logout(@RequestHeader("Authorization") String token) {
        authService.logout(token.replace("Bearer ", ""));
        return ResponseEntity.ok(Map.of("message", "登出成功"));
    }

    @GetMapping("/getRouters")
    @Operation(summary = "获取路由信息")
    public ResponseEntity<List<RouterResponse>> getRouters(@RequestHeader("Authorization") String token) {
        String tokenValue = token.replace("Bearer ", "");
        List<RouterResponse> routers = authService.getRouters(tokenValue);
        return ResponseEntity.ok(routers);
    }

    @PutMapping("/update/password")
    @Operation(summary = "修改密码")
    public ResponseEntity<Map<String, String>> updatePassword(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody UpdatePasswordRequest request) {
        String tokenValue = token.replace("Bearer ", "");
        authService.updatePassword(tokenValue, request);
        return ResponseEntity.ok(Map.of("message", "密码修改成功"));
    }

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}
}

