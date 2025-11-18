package com.adx.admin.domain.report.repository;

import com.adx.admin.domain.report.dto.GetChannelReportRequest;
import com.adx.admin.domain.report.dto.GetChannelReportResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 报表数据访问实现（JDBC）
 */
@Slf4j
@Repository
public class JdbcReportMatRepository implements ReportMatRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcReportMatRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<GetChannelReportResponse> getChannelReportList(
        GetChannelReportRequest request,
        Integer accountId,
        String year,
        Integer offset,
        Integer limit
    ) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        
        // 时间字段
        if (request.getIsDay() != null && request.getIsDay() == 1 
            && (request.getIsHour() == null || request.getIsHour() != 1)
            && (request.getIsMonth() == null || request.getIsMonth() != 1)) {
            sql.append("LEFT(wrm.time_hour, 8) AS reportTime, ");
        } else if (request.getIsMonth() != null && request.getIsMonth() == 1
            && (request.getIsHour() == null || request.getIsHour() != 1)) {
            sql.append("LEFT(wrm.time_hour, 6) AS reportTime, ");
        } else if (request.getIsHour() != null && request.getIsHour() == 1) {
            sql.append("wrm.time_hour AS reportTime, ");
        } else {
            sql.append("'' AS reportTime, ");
        }
        
        sql.append(" wrm.channel_id, ");
        sql.append(" wrm.dsp_id, ");
        sql.append(" wrm.slot_id, ");
        sql.append(" wrm.dsp_slot_id, ");
        sql.append(" SUM(wrm.req_smt) AS reqSmt, ");
        sql.append(" SUM(wrm.res_smt) AS resSmt, ");
        sql.append(" SUM(wrm.uni_show_smt) AS uniShowSmt, ");
        sql.append(" SUM(wrm.uni_clk_smt) AS uniClkSmt, ");
        sql.append(" ROUND(SUM(wrm.income) / 10000000, 2) AS income, ");
        sql.append(" ROUND(SUM(wrm.cost) / 10000000, 2) AS cost, ");
        sql.append(" IFNULL(CONCAT(ROUND(SUM(wrm.res_smt) / SUM(wrm.req_smt) * 100, 2), '%'), '0.00%') AS fillRate, ");
        sql.append(" IFNULL(CONCAT(ROUND(SUM(wrm.uni_clk_smt) / SUM(wrm.uni_show_smt) * 100, 2), '%'), '0.00%') AS clickRate, ");
        sql.append(" IFNULL(ROUND(ROUND(SUM(wrm.income) / 10000000, 2) / SUM(wrm.uni_show_smt) * 1000, 2), 0) AS ecpm ");
        sql.append(" FROM web_report_mat");
        sql.append(year != null ? year : "");
        sql.append(" AS wrm WHERE 1=1 ");
        
        // 时间条件
        if (StringUtils.hasText(request.getStartTime()) && StringUtils.hasText(request.getEndTime())) {
            sql.append("AND wrm.time_hour BETWEEN CONCAT(?, '00') AND CONCAT(?, '23') ");
        }
        
        // 其他条件
        List<Object> params = new ArrayList<>();
        if (StringUtils.hasText(request.getStartTime())) {
            params.add(request.getStartTime());
        }
        if (StringUtils.hasText(request.getEndTime())) {
            params.add(request.getEndTime());
        }
        
        if (StringUtils.hasText(request.getChannelId())) {
            sql.append("AND wrm.channel_id = ? ");
            params.add(request.getChannelId());
        }
        
        if (request.getDspId() != null) {
            sql.append("AND wrm.dsp_id = ? ");
            params.add(request.getDspId());
        }
        
        if (StringUtils.hasText(request.getSlotIdList())) {
            sql.append("AND wrm.slot_id IN (").append(request.getSlotIdList()).append(") ");
        }
        
        if (StringUtils.hasText(request.getDspSlotIdList())) {
            sql.append("AND wrm.dsp_slot_id IN (").append(request.getDspSlotIdList()).append(") ");
        }
        
        // 账户过滤
        if (accountId != null) {
            sql.append("AND wrm.channel_id = ? ");
            params.add(accountId);
        }
        
        // GROUP BY
        sql.append("GROUP BY wrm.channel_id");
        if (request.getTag() == null) {
            sql.append(", wrm.dsp_id, wrm.slot_id");
        }
        
        if (request.getIsDay() != null && request.getIsDay() == 1
            && (request.getIsHour() == null || request.getIsHour() != 1)
            && (request.getIsMonth() == null || request.getIsMonth() != 1)) {
            sql.append(", LEFT(wrm.time_hour, 8)");
        } else if (request.getIsMonth() != null && request.getIsMonth() == 1
            && (request.getIsHour() == null || request.getIsHour() != 1)) {
            sql.append(", LEFT(wrm.time_hour, 6)");
        } else if (request.getIsHour() != null && request.getIsHour() == 1) {
            sql.append(", wrm.time_hour");
        }
        
        // 排序
        if (StringUtils.hasText(request.getSortField())) {
            sql.append(" ORDER BY ").append(request.getSortField());
            if ("desc".equalsIgnoreCase(request.getSortOrder())) {
                sql.append(" DESC");
            }
        } else {
            sql.append(" ORDER BY wrm.time_hour DESC");
        }
        
        // 分页
        if (limit != null && limit > 0) {
            sql.append(" LIMIT ? OFFSET ?");
            params.add(limit);
            params.add(offset != null ? offset : 0);
        }
        
        try {
            return jdbcTemplate.query(sql.toString(), params.toArray(), new ChannelReportRowMapper());
        } catch (Exception e) {
            log.error("查询渠道报表失败", e);
            return new ArrayList<>();
        }
    }

    @Override
    public Long getChannelReportCount(GetChannelReportRequest request, Integer accountId, String year) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(DISTINCT CONCAT(wrm.channel_id, '_', wrm.dsp_id, '_', wrm.slot_id)) ");
        sql.append("FROM web_report_mat");
        sql.append(year != null ? year : "");
        sql.append(" AS wrm WHERE 1=1 ");
        
        List<Object> params = new ArrayList<>();
        if (StringUtils.hasText(request.getStartTime()) && StringUtils.hasText(request.getEndTime())) {
            sql.append("AND wrm.time_hour BETWEEN CONCAT(?, '00') AND CONCAT(?, '23') ");
            params.add(request.getStartTime());
            params.add(request.getEndTime());
        }
        
        if (StringUtils.hasText(request.getChannelId())) {
            sql.append("AND wrm.channel_id = ? ");
            params.add(request.getChannelId());
        }
        
        if (request.getDspId() != null) {
            sql.append("AND wrm.dsp_id = ? ");
            params.add(request.getDspId());
        }
        
        if (accountId != null) {
            sql.append("AND wrm.channel_id = ? ");
            params.add(accountId);
        }
        
        try {
            Long count = jdbcTemplate.queryForObject(sql.toString(), params.toArray(), Long.class);
            return count != null ? count : 0L;
        } catch (Exception e) {
            log.error("查询渠道报表总数失败", e);
            return 0L;
        }
    }

    @Override
    public List<GetChannelReportResponse> getChannelDetailReportList(GetChannelReportRequest request, String year) {
        // TODO: 实现明细报表查询
        return new ArrayList<>();
    }

    private static class ChannelReportRowMapper implements RowMapper<GetChannelReportResponse> {
        @Override
        public GetChannelReportResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
            GetChannelReportResponse response = new GetChannelReportResponse();
            response.setReportTime(rs.getString("reportTime"));
            response.setChannelId(rs.getInt("channel_id"));
            response.setDspId(rs.getInt("dsp_id"));
            response.setSlotId(rs.getString("slot_id"));
            response.setDspSlotId(rs.getInt("dsp_slot_id"));
            response.setReqSmt(BigInteger.valueOf(rs.getLong("reqSmt")));
            response.setResSmt(BigInteger.valueOf(rs.getLong("resSmt")));
            response.setUniShowSmt(BigInteger.valueOf(rs.getLong("uniShowSmt")));
            response.setUniClkSmt(BigInteger.valueOf(rs.getLong("uniClkSmt")));
            response.setIncome(rs.getBigDecimal("income"));
            response.setCost(rs.getBigDecimal("cost"));
            response.setFillRate(rs.getString("fillRate"));
            response.setClickRate(rs.getString("clickRate"));
            response.setEcpm(rs.getString("ecpm"));
            return response;
        }
    }
}

