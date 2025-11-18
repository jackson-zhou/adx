package com.adx.rtb.domain.campaign.repository;

import com.adx.rtb.domain.campaign.model.Campaign;
import com.adx.rtb.domain.campaign.model.CampaignStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcCampaignRepository implements CampaignRepository {

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Campaign> mapper = new CampaignRowMapper();

    public JdbcCampaignRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Campaign> findByStatus(CampaignStatus status) {
        return jdbcTemplate.query("""
            SELECT id, name, status, daily_budget, spent, start_at, end_at
            FROM ad_campaign
            WHERE status = ?
            ORDER BY updated_at DESC
            LIMIT 200
            """, mapper, status.name());
    }

    @Override
    public Optional<Campaign> findById(Long id) {
        return jdbcTemplate.query("""
            SELECT id, name, status, daily_budget, spent, start_at, end_at
            FROM ad_campaign
            WHERE id = ?
            """, mapper, id).stream().findFirst();
    }

    private static class CampaignRowMapper implements RowMapper<Campaign> {

        @Override
        public Campaign mapRow(ResultSet rs, int rowNum) throws SQLException {
            Long id = rs.getLong("id");
            String name = rs.getString("name");
            CampaignStatus status = CampaignStatus.valueOf(rs.getString("status").toUpperCase());
            BigDecimal dailyBudget = rs.getBigDecimal("daily_budget");
            BigDecimal spent = rs.getBigDecimal("spent");
            Instant startAt = Optional.ofNullable(rs.getTimestamp("start_at"))
                .map(java.sql.Timestamp::toInstant)
                .orElse(null);
            Instant endAt = Optional.ofNullable(rs.getTimestamp("end_at"))
                .map(java.sql.Timestamp::toInstant)
                .orElse(null);
            return new Campaign(id, name, status, dailyBudget, spent, startAt, endAt);
        }
    }
}

