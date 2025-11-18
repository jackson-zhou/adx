package com.adx.admin.domain.user.repository;

import com.adx.admin.domain.user.dto.UserListRequest;
import com.adx.admin.domain.auth.model.UserAccount;
import com.adx.admin.domain.auth.repository.JdbcUserAccountRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 用户 Repository 实现
 */
@Repository
public class JdbcUserRepository implements UserRepository {

    private final UserAccountRepository authUserRepository;
    private final JdbcTemplate jdbcTemplate;

    public JdbcUserRepository(UserAccountRepository authUserRepository, JdbcTemplate jdbcTemplate) {
        this.authUserRepository = authUserRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<UserAccount> findAll(UserListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT * FROM web_user_account WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            sql.append(" AND account LIKE ?");
            params.add("%" + request.getUsername() + "%");
        }
        if (request.getStatus() != null) {
            sql.append(" AND status = ?");
            params.add(request.getStatus());
        }
        
        sql.append(" LIMIT ? OFFSET ?");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());
        
        // TODO: 实现完整查询
        return new ArrayList<>();
    }

    @Override
    public Long count(UserListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM web_user_account WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            sql.append(" AND account LIKE ?");
            params.add("%" + request.getUsername() + "%");
        }
        if (request.getStatus() != null) {
            sql.append(" AND status = ?");
            params.add(request.getStatus());
        }
        
        return jdbcTemplate.queryForObject(sql.toString(), Long.class, params.toArray());
    }

    @Override
    public Optional<UserAccount> findById(Integer accountId) {
        return authUserRepository.findById(accountId);
    }

    @Override
    public Optional<UserAccount> findByUsername(String username) {
        return authUserRepository.findByUsername(username);
    }

    @Override
    public void save(UserAccount account) {
        authUserRepository.save(account);
    }

    @Override
    public void update(UserAccount account) {
        authUserRepository.update(account);
    }
}

