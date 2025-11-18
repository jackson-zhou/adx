package com.adx.admin.domain.plan.repository;

import com.adx.admin.domain.plan.dto.PlanListRequest;
import com.adx.admin.domain.plan.dto.PlanListResponse;
import com.adx.admin.domain.plan.model.Plan;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 广告计划仓储 JDBC 实现
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class JdbcPlanRepository implements PlanRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<PlanListResponse.PlanListItem> findAll(PlanListRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT wsp.plan_id AS planId, ");
        sql.append("       wsp.plan_name AS planName, ");
        sql.append("       wsp.daily_weight AS dailyWeight, ");
        sql.append("       wsp.start_time AS startTime, ");
        sql.append("       wsp.end_time AS endTime, ");
        sql.append("       wsp.put_time AS putTime, ");
        sql.append("       wsp.creation_time AS createTime, ");
        sql.append("       wsp.state AS state, ");
        sql.append("       IFNULL(temp.reqSmt, 0) AS reqSmt, ");
        sql.append("       IFNULL(temp.resSmt, 0) AS resSmt, ");
        sql.append("       IFNULL(temp.showSmt, 0) AS showSmt, ");
        sql.append("       IFNULL(temp.clkSmt, 0) AS clkSmt, ");
        sql.append("       IFNULL(temp.clkSmtRate, 0) AS clkSmtRate, ");
        sql.append("       IFNULL(temp.dpSmt, 0) AS dpSmt, ");
        sql.append("       IFNULL(temp.dpSmtRate, 0) AS dpSmtRate ");
        sql.append("FROM ( ");
        sql.append("    SELECT wrm.plan_id AS planIdWrm, ");
        sql.append("           IFNULL(SUM(wrm.req_smt), 0) AS reqSmt, ");
        sql.append("           IFNULL(SUM(wrm.res_smt), 0) AS resSmt, ");
        sql.append("           IFNULL(SUM(wrm.show_smt), 0) AS showSmt, ");
        sql.append("           IFNULL(SUM(wrm.clk_smt), 0) AS clkSmt, ");
        sql.append("           IFNULL(ROUND(SUM(wrm.clk_smt) / NULLIF(SUM(wrm.show_smt), 0), 2), 0) AS clkSmtRate, ");
        sql.append("           IFNULL(SUM(wrm.dp_smt), 0) AS dpSmt, ");
        sql.append("           IFNULL(ROUND(SUM(wrm.dp_smt) / NULLIF(SUM(wrm.clk_smt), 0), 2), 0) AS dpSmtRate ");
        sql.append("    FROM web_report_mat AS wrm ");
        sql.append("    WHERE wrm.plan_id IS NOT NULL ");
        sql.append("    GROUP BY wrm.plan_id ");
        sql.append(") temp ");
        sql.append("RIGHT JOIN web_slot_plan AS wsp ON (temp.planIdWrm = wsp.plan_id) ");
        sql.append("WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (StringUtils.hasText(request.getSearchKey())) {
            sql.append("AND CONCAT(wsp.plan_id, wsp.plan_name) LIKE ? ");
            params.add("%" + request.getSearchKey() + "%");
        }

        if (request.getState() != null) {
            if (request.getState() == 3) {
                sql.append("AND wsp.state != ? ");
            } else {
                sql.append("AND wsp.state = ? ");
            }
            params.add(request.getState());
        }

        if (request.getStartTime() != null && request.getEndTime() != null) {
            sql.append("AND wsp.creation_time BETWEEN ? AND ? ");
            params.add(request.getStartTime());
            params.add(request.getEndTime());
        }

        sql.append("ORDER BY wsp.plan_id DESC ");
        sql.append("LIMIT ? OFFSET ? ");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());

        return jdbcTemplate.query(sql.toString(), params.toArray().toArray(new Object[0]), new PlanListItemRowMapper());
    }

    @Override
    public Long count(PlanListRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(*) ");
        sql.append("FROM web_slot_plan AS wsp ");
        sql.append("WHERE 1=1 ");

        List<Object> params = new ArrayList<>();

        if (StringUtils.hasText(request.getSearchKey())) {
            sql.append("AND CONCAT(wsp.plan_id, wsp.plan_name) LIKE ? ");
            params.add("%" + request.getSearchKey() + "%");
        }

        if (request.getState() != null) {
            if (request.getState() == 3) {
                sql.append("AND wsp.state != ? ");
            } else {
                sql.append("AND wsp.state = ? ");
            }
            params.add(request.getState());
        }

        if (request.getStartTime() != null && request.getEndTime() != null) {
            sql.append("AND wsp.creation_time BETWEEN ? AND ? ");
            params.add(request.getStartTime());
            params.add(request.getEndTime());
        }

        Long result = jdbcTemplate.queryForObject(sql.toString(), params.toArray().toArray(new Object[0]), Long.class);
        return result != null ? result : 0L;
    }

    @Override
    public Optional<Plan> findById(Integer planId) {
        String sql = "SELECT plan_id, creation_time, tpid, dsp_id, dsp_slot_id, plan_name, " +
                "control_way, daily_weight, start_time, end_time, put_time, is_evenly, " +
                "model_ids, put_way, test_url, state " +
                "FROM web_slot_plan WHERE plan_id = ?";
        List<Plan> plans = jdbcTemplate.query(sql, new PlanRowMapper(), planId);
        return plans.isEmpty() ? Optional.empty() : Optional.of(plans.get(0));
    }

    @Override
    public void save(Plan plan) {
        String sql = "INSERT INTO web_slot_plan (creation_time, tpid, dsp_id, dsp_slot_id, plan_name, " +
                "control_way, daily_weight, start_time, end_time, put_time, is_evenly, " +
                "model_ids, put_way, test_url, state) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                plan.getCreationTime(),
                plan.getTpid(),
                plan.getDspId(),
                plan.getDspSlotId(),
                plan.getPlanName(),
                plan.getControlWay(),
                plan.getDailyWeight(),
                plan.getStartTime(),
                plan.getEndTime(),
                plan.getPutTime(),
                plan.getIsEvenly(),
                plan.getModelIds(),
                plan.getPutWay(),
                plan.getTestUrl(),
                plan.getState());
    }

    @Override
    public void update(Plan plan) {
        String sql = "UPDATE web_slot_plan SET dsp_id = ?, dsp_slot_id = ?, plan_name = ?, " +
                "control_way = ?, daily_weight = ?, start_time = ?, end_time = ?, put_time = ?, " +
                "is_evenly = ?, model_ids = ?, put_way = ?, test_url = ?, state = ? " +
                "WHERE plan_id = ?";
        jdbcTemplate.update(sql,
                plan.getDspId(),
                plan.getDspSlotId(),
                plan.getPlanName(),
                plan.getControlWay(),
                plan.getDailyWeight(),
                plan.getStartTime(),
                plan.getEndTime(),
                plan.getPutTime(),
                plan.getIsEvenly(),
                plan.getModelIds(),
                plan.getPutWay(),
                plan.getTestUrl(),
                plan.getState(),
                plan.getPlanId());
    }

    @Override
    public void delete(Integer planId) {
        String sql = "UPDATE web_slot_plan SET state = 2 WHERE plan_id = ?";
        jdbcTemplate.update(sql, planId);
    }

    private static class PlanRowMapper implements RowMapper<Plan> {
        @Override
        public Plan mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Plan.builder()
                    .planId(rs.getInt("plan_id"))
                    .creationTime(rs.getInt("creation_time"))
                    .tpid(rs.getInt("tpid"))
                    .dspId(rs.getInt("dsp_id"))
                    .dspSlotId(rs.getInt("dsp_slot_id"))
                    .planName(rs.getString("plan_name"))
                    .controlWay(rs.getInt("control_way"))
                    .dailyWeight(rs.getInt("daily_weight"))
                    .startTime(rs.getString("start_time"))
                    .endTime(rs.getString("end_time"))
                    .putTime(rs.getString("put_time"))
                    .isEvenly(rs.getInt("is_evenly"))
                    .modelIds(rs.getString("model_ids"))
                    .putWay(rs.getInt("put_way"))
                    .testUrl(rs.getString("test_url"))
                    .state(rs.getInt("state"))
                    .build();
        }
    }

    private static class PlanListItemRowMapper implements RowMapper<PlanListResponse.PlanListItem> {
        @Override
        public PlanListResponse.PlanListItem mapRow(ResultSet rs, int rowNum) throws SQLException {
            return PlanListResponse.PlanListItem.builder()
                    .planId(rs.getInt("planId"))
                    .planName(rs.getString("planName"))
                    .dailyWeight(rs.getInt("dailyWeight"))
                    .startTime(rs.getString("startTime"))
                    .endTime(rs.getString("endTime"))
                    .putTime(rs.getString("putTime"))
                    .createTime(rs.getString("createTime"))
                    .reqSmt(rs.getInt("reqSmt"))
                    .resSmt(rs.getInt("resSmt"))
                    .showSmt(rs.getInt("showSmt"))
                    .clkSmt(rs.getInt("clkSmt"))
                    .clkSmtRate(rs.getDouble("clkSmtRate"))
                    .dpSmt(rs.getInt("dpSmt"))
                    .dpSmtRate(rs.getDouble("dpSmtRate"))
                    .state(rs.getInt("state"))
                    .build();
        }
    }
}

