package com.adx.admin.domain.auth.repository;

import com.adx.admin.domain.auth.model.UserAccount;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public class JdbcUserAccountRepository implements UserAccountRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcUserAccountRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<UserAccount> USER_MAPPER = (rs, rowNum) -> {
        UserAccount.UserAccountBuilder builder = UserAccount.builder()
            .accountId(rs.getInt("account_id"))
            .username(rs.getString("username"))
            .password(rs.getString("password"))
            .nickname(rs.getString("nickname"))
            .email(rs.getString("email"))
            .phone(rs.getString("phone"))
            .status(getIntOrNull(rs, "status"));
        
        String createTime = rs.getString("create_time");
        if (createTime != null) {
            builder.createTime(LocalDateTime.parse(createTime.replace(" ", "T")));
        }
        String updateTime = rs.getString("update_time");
        if (updateTime != null) {
            builder.updateTime(LocalDateTime.parse(updateTime.replace(" ", "T")));
        }
        
        return builder.build();
    };

    private static Integer getIntOrNull(ResultSet rs, String column) throws SQLException {
        int value = rs.getInt(column);
        return rs.wasNull() ? null : value;
    }

    @Override
    public Optional<UserAccount> findByUsername(String username) {
        String sql = "SELECT * FROM web_user_account WHERE username = ?";
        return jdbcTemplate.query(sql, USER_MAPPER, username).stream().findFirst();
    }

    @Override
    public Optional<UserAccount> findById(Integer accountId) {
        String sql = "SELECT * FROM web_user_account WHERE account_id = ?";
        return jdbcTemplate.query(sql, USER_MAPPER, accountId).stream().findFirst();
    }

    @Override
    public void save(UserAccount account) {
        String sql = "INSERT INTO web_user_account (username, password, nickname, email, phone, status, create_time) VALUES (?, ?, ?, ?, ?, ?, NOW())";
        jdbcTemplate.update(sql,
            account.getUsername(),
            account.getPassword(),
            account.getNickname(),
            account.getEmail(),
            account.getPhone(),
            account.getStatus()
        );
    }

    @Override
    public void update(UserAccount account) {
        String sql = "UPDATE web_user_account SET nickname = ?, email = ?, phone = ?, status = ?, update_time = NOW() WHERE account_id = ?";
        jdbcTemplate.update(sql,
            account.getNickname(),
            account.getEmail(),
            account.getPhone(),
            account.getStatus(),
            account.getAccountId()
        );
    }
}

