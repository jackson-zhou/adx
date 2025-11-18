package com.adx.admin.domain.app.repository;

import com.adx.admin.domain.app.dto.AppListRequest;
import com.adx.admin.domain.app.dto.AppNameResponse;
import com.adx.admin.domain.app.model.App;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 应用仓储 JDBC 实现
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class JdbcAppRepository implements AppRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<App> findAll(AppListRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT app_id, channel_id, app_type, app_url, app_name, app_bundle, ");
        sql.append("app_desc, cat, second_cat, is_enable, app_dau, audit_desc, ");
        sql.append("on_the_order, create_time, update_time ");
        sql.append("FROM web_app_info WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (request.getChannelId() != null) {
            sql.append("AND channel_id = ? ");
            params.add(request.getChannelId());
        }

        if (request.getAppType() != null) {
            sql.append("AND app_type = ? ");
            params.add(request.getAppType());
        }

        if (request.getIsEnable() != null) {
            sql.append("AND is_enable = ? ");
            params.add(request.getIsEnable());
        }

        if (StringUtils.hasText(request.getSearchKey())) {
            sql.append("AND (app_name LIKE ? OR app_bundle LIKE ?) ");
            String searchPattern = "%" + request.getSearchKey() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
        }

        sql.append("ORDER BY app_id DESC ");
        sql.append("LIMIT ? OFFSET ? ");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());

        return jdbcTemplate.query(sql.toString(), params.toArray(), new AppRowMapper());
    }

    @Override
    public Long count(AppListRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(*) FROM web_app_info WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (request.getChannelId() != null) {
            sql.append("AND channel_id = ? ");
            params.add(request.getChannelId());
        }

        if (request.getAppType() != null) {
            sql.append("AND app_type = ? ");
            params.add(request.getAppType());
        }

        if (request.getIsEnable() != null) {
            sql.append("AND is_enable = ? ");
            params.add(request.getIsEnable());
        }

        if (StringUtils.hasText(request.getSearchKey())) {
            sql.append("AND (app_name LIKE ? OR app_bundle LIKE ?) ");
            String searchPattern = "%" + request.getSearchKey() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
        }

        Long result = jdbcTemplate.queryForObject(sql.toString(), params.toArray(), Long.class);
        return result != null ? result : 0L;
    }

    @Override
    public Optional<App> findById(Integer appId) {
        String sql = "SELECT app_id, channel_id, app_type, app_url, app_name, app_bundle, " +
                "app_desc, cat, second_cat, is_enable, app_dau, audit_desc, " +
                "on_the_order, create_time, update_time " +
                "FROM web_app_info WHERE app_id = ?";
        List<App> apps = jdbcTemplate.query(sql, new AppRowMapper(), appId);
        return apps.isEmpty() ? Optional.empty() : Optional.of(apps.get(0));
    }

    @Override
    public void save(App app) {
        String sql = "INSERT INTO web_app_info (channel_id, app_type, app_url, app_name, app_bundle, " +
                "app_desc, cat, second_cat, is_enable, app_dau, audit_desc, on_the_order, create_time, update_time) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), NOW())";
        jdbcTemplate.update(sql,
                app.getChannelId(),
                app.getAppType(),
                app.getAppUrl(),
                app.getAppName(),
                app.getAppBundle(),
                app.getAppDesc(),
                app.getCat(),
                app.getSecondCat(),
                app.getIsEnable() != null ? app.getIsEnable() : 2, // 默认未审核
                app.getAppDau(),
                app.getAuditDesc(),
                app.getOnTheOrder());
    }

    @Override
    public void update(App app) {
        String sql = "UPDATE web_app_info SET channel_id = ?, app_type = ?, app_url = ?, app_name = ?, " +
                "app_bundle = ?, app_desc = ?, cat = ?, second_cat = ?, is_enable = ?, " +
                "app_dau = ?, audit_desc = ?, on_the_order = ?, update_time = NOW() " +
                "WHERE app_id = ?";
        jdbcTemplate.update(sql,
                app.getChannelId(),
                app.getAppType(),
                app.getAppUrl(),
                app.getAppName(),
                app.getAppBundle(),
                app.getAppDesc(),
                app.getCat(),
                app.getSecondCat(),
                app.getIsEnable(),
                app.getAppDau(),
                app.getAuditDesc(),
                app.getOnTheOrder(),
                app.getAppId());
    }

    @Override
    public void delete(Integer appId) {
        String sql = "UPDATE web_app_info SET is_enable = 1 WHERE app_id = ?";
        jdbcTemplate.update(sql, appId);
    }

    @Override
    public List<AppNameResponse.AppNameItem> findAppNames(Integer channelId) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT app_id, app_name FROM web_app_info WHERE is_enable = 0 ");
        List<Object> params = new ArrayList<>();
        
        if (channelId != null) {
            sql.append("AND channel_id = ? ");
            params.add(channelId);
        }
        
        sql.append("ORDER BY app_id DESC");
        
        return jdbcTemplate.query(sql.toString(), params.toArray(), (rs, rowNum) -> 
            AppNameResponse.AppNameItem.builder()
                .appId(rs.getInt("app_id"))
                .appName(rs.getString("app_name"))
                .build()
        );
    }

    private static class AppRowMapper implements RowMapper<App> {
        @Override
        public App mapRow(ResultSet rs, int rowNum) throws SQLException {
            return App.builder()
                    .appId(rs.getInt("app_id"))
                    .channelId(rs.getInt("channel_id"))
                    .appType(rs.getInt("app_type"))
                    .appUrl(rs.getString("app_url"))
                    .appName(rs.getString("app_name"))
                    .appBundle(rs.getString("app_bundle"))
                    .appDesc(rs.getString("app_desc"))
                    .cat(rs.getInt("cat"))
                    .secondCat(rs.getInt("second_cat"))
                    .isEnable(rs.getInt("is_enable"))
                    .appDau(rs.getString("app_dau"))
                    .auditDesc(rs.getString("audit_desc"))
                    .onTheOrder(rs.getBigDecimal("on_the_order") != null ? 
                        BigInteger.valueOf(rs.getBigDecimal("on_the_order").longValue()) : null)
                    .createTime(rs.getTimestamp("create_time") != null ? 
                        new Date(rs.getTimestamp("create_time").getTime()) : null)
                    .updateTime(rs.getTimestamp("update_time") != null ? 
                        new Date(rs.getTimestamp("update_time").getTime()) : null)
                    .build();
        }
    }
}

