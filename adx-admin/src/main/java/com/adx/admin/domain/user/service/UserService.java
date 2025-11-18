package com.adx.admin.domain.user.service;

import com.adx.admin.domain.user.dto.UserDTO;
import com.adx.admin.domain.user.dto.UserListRequest;
import com.adx.admin.domain.user.dto.UserListResponse;

/**
 * 用户管理服务
 */
public interface UserService {
    /**
     * 获取用户列表
     */
    UserListResponse list(UserListRequest request);
    
    /**
     * 根据 ID 获取用户
     */
    UserDTO getById(Integer accountId);
    
    /**
     * 创建用户
     */
    void create(UserDTO user);
    
    /**
     * 更新用户
     */
    void update(UserDTO user);
    
    /**
     * 更新用户状态
     */
    void updateStatus(Integer accountId, Integer status);
    
    /**
     * 更新用户密码
     */
    void updatePassword(Integer accountId, String password);
}

