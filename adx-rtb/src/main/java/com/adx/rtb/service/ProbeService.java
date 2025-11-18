package com.adx.rtb.service;

import com.adx.rtb.model.ProbeResponse;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProbeService {

    private final JdbcTemplate jdbcTemplate;
    private final RedisConnectionFactory redisConnectionFactory;

    public ProbeService(JdbcTemplate jdbcTemplate, RedisConnectionFactory redisConnectionFactory) {
        this.jdbcTemplate = jdbcTemplate;
        this.redisConnectionFactory = redisConnectionFactory;
    }

    public ProbeResponse checkDatabase() {
        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            return ProbeResponse.ok("数据库连接正常 (SELECT 1 -> " + result + ")");
        } catch (DataAccessException ex) {
            return ProbeResponse.failed("数据库连接失败: " + rootMessage(ex));
        }
    }

    public ProbeResponse checkRedis() {
        try {
            String pong = redisConnectionFactory.getConnection().ping();
            return ProbeResponse.ok("Redis 连接正常 (PING -> " + pong + ")");
        } catch (Exception ex) {
            return ProbeResponse.failed("Redis 连接失败: " + rootMessage(ex));
        }
    }

    private String rootMessage(Throwable throwable) {
        Throwable cursor = throwable;
        while (cursor.getCause() != null) {
            cursor = cursor.getCause();
        }
        return StringUtils.hasText(cursor.getMessage()) ? cursor.getMessage() : cursor.toString();
    }
}

