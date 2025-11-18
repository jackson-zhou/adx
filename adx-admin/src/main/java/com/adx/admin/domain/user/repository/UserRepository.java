package com.adx.admin.domain.user.repository;

import com.adx.admin.domain.user.dto.UserListRequest;
import com.adx.admin.domain.auth.model.UserAccount;

import java.util.List;
import java.util.Optional;

/**
 * 用户 Repository
 */
public interface UserRepository {
    List<UserAccount> findAll(UserListRequest request);
    Long count(UserListRequest request);
    Optional<UserAccount> findById(Integer accountId);
    Optional<UserAccount> findByUsername(String username);
    void save(UserAccount account);
    void update(UserAccount account);
}

