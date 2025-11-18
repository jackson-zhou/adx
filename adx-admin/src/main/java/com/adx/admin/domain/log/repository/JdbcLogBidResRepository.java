package com.adx.admin.domain.log.repository;

import com.adx.admin.domain.log.dto.LogBidResRequest;
import com.adx.admin.domain.log.dto.LogBidResResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 响应日志仓储 JDBC 实现
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class JdbcLogBidResRepository implements LogBidResRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<LogBidResResponse.LogBidResItem> findAll(LogBidResRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT wuc.channel_name AS channelName, ");
        sql.append("       wud.dsp_name AS dspName, ");
        sql.append("       wsi.slot_name AS slotName, ");
        sql.append("       wsd.dsp_slot_name AS dspSlotName, ");
        sql.append("       temp.time_hour AS timeHour, ");
        sql.append("       temp.channel_id AS channelId, ");
        sql.append("       temp.dsp_id AS dspId, ");
        sql.append("       temp.slot_id AS slotId, ");
        sql.append("       temp.dsp_slot_id AS dspSlotId, ");
        sql.append("       temp.reason AS reason, ");
        sql.append("       temp.res_body AS resBody, ");
        sql.append("       temp.dsp_res_body AS dspResBody ");
        sql.append("FROM ( ");
        sql.append("    SELECT time_hour, channel_id, dsp_id, slot_id, dsp_slot_id, ");
        sql.append("           reason, res_body, dsp_res_body ");
        sql.append("    FROM log_bid_res_info ");
        sql.append("    WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (request.getChannelId() != null) {
            sql.append("    AND channel_id = ? ");
            params.add(request.getChannelId());
        }

        if (request.getSlotId() != null) {
            sql.append("    AND slot_id = ? ");
            params.add(request.getSlotId());
        }

        if (request.getDspId() != null) {
            sql.append("    AND dsp_id = ? ");
            params.add(request.getDspId());
        }

        if (request.getDspSlotId() != null) {
            sql.append("    AND dsp_slot_id = ? ");
            params.add(request.getDspSlotId());
        }

        if (request.getHoursOrDays() != null && request.getStartTime() != null && request.getEndTime() != null) {
            if (request.getHoursOrDays() == 2) {
                sql.append("    AND time_hour BETWEEN ? AND ? ");
                params.add(request.getStartTime());
                params.add(request.getEndTime());
            } else if (request.getHoursOrDays() == 1) {
                sql.append("    AND time_hour BETWEEN ? AND ? ");
                params.add(request.getStartTime() * 100);
                params.add(request.getEndTime() * 100 + 23);
            }
        }

        sql.append(") temp ");
        sql.append("INNER JOIN web_user_channel AS wuc ON (temp.channel_id = wuc.channel_id) ");
        sql.append("INNER JOIN web_user_dsp AS wud ON (temp.dsp_id = wud.dsp_id) ");
        sql.append("INNER JOIN web_slot_info AS wsi ON (temp.slot_id = wsi.slot_id) ");
        sql.append("INNER JOIN web_slot_dsp AS wsd ON (temp.dsp_slot_id = wsd.dsp_slot_id) ");
        sql.append("ORDER BY temp.time_hour DESC ");
        sql.append("LIMIT ? OFFSET ? ");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());

        return jdbcTemplate.query(sql.toString(), params.toArray(), new LogBidResItemRowMapper());
    }

    @Override
    public Long count(LogBidResRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(*) FROM log_bid_res_info WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (request.getChannelId() != null) {
            sql.append("AND channel_id = ? ");
            params.add(request.getChannelId());
        }

        if (request.getSlotId() != null) {
            sql.append("AND slot_id = ? ");
            params.add(request.getSlotId());
        }

        if (request.getDspId() != null) {
            sql.append("AND dsp_id = ? ");
            params.add(request.getDspId());
        }

        if (request.getDspSlotId() != null) {
            sql.append("AND dsp_slot_id = ? ");
            params.add(request.getDspSlotId());
        }

        if (request.getHoursOrDays() != null && request.getStartTime() != null && request.getEndTime() != null) {
            if (request.getHoursOrDays() == 2) {
                sql.append("AND time_hour BETWEEN ? AND ? ");
                params.add(request.getStartTime());
                params.add(request.getEndTime());
            } else if (request.getHoursOrDays() == 1) {
                sql.append("AND time_hour BETWEEN ? AND ? ");
                params.add(request.getStartTime() * 100);
                params.add(request.getEndTime() * 100 + 23);
            }
        }

        Long result = jdbcTemplate.queryForObject(sql.toString(), params.toArray(), Long.class);
        return result != null ? result : 0L;
    }

    private static class LogBidResItemRowMapper implements RowMapper<LogBidResResponse.LogBidResItem> {
        @Override
        public LogBidResResponse.LogBidResItem mapRow(ResultSet rs, int rowNum) throws SQLException {
            return LogBidResResponse.LogBidResItem.builder()
                    .timeHour(rs.getInt("timeHour"))
                    .channelId(rs.getInt("channelId"))
                    .channelName(rs.getString("channelName"))
                    .dspId(rs.getInt("dspId"))
                    .dspName(rs.getString("dspName"))
                    .slotId(rs.getInt("slotId"))
                    .slotName(rs.getString("slotName"))
                    .dspSlotId(rs.getInt("dspSlotId"))
                    .dspSlotName(rs.getString("dspSlotName"))
                    .reason(rs.getString("reason"))
                    .resBody(rs.getString("resBody"))
                    .dspResBody(rs.getString("dspResBody"))
                    .build();
        }
    }
}

