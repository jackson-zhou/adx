package com.adx.admin.domain.auth.repository;

import com.adx.admin.domain.auth.model.UserAccount;

import java.util.Optional;

public interface UserAccountRepository {
    Optional<UserAccount> findByUsername(String username);
    Optional<UserAccount> findById(Integer accountId);
    void save(UserAccount account);
    void update(UserAccount account);
}

