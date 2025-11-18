package com.adx.admin.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 用户 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Integer accountId;
    private String username;
    private String password;
    private String nickname;
    private String email;
    private String phone;
    private Integer status; // 0:正常, 1:禁用
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private List<Integer> roleIds; // 角色ID列表
}

