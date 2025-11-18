package com.adx.admin.domain.user.dto;

import lombok.Data;

/**
 * 用户列表查询请求
 */
@Data
public class UserListRequest {
    private Integer page = 1;
    private Integer pageSize = 10;
    private String username;
    private Integer status;
}

