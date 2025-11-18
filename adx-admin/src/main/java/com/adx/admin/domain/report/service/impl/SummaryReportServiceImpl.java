package com.adx.admin.domain.report.service.impl;

import com.adx.admin.domain.report.dto.SummaryReportRequest;
import com.adx.admin.domain.report.dto.SummaryReportResponse;
import com.adx.admin.domain.report.service.SummaryReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 汇总报表服务实现
 */
@Slf4j
@Service
public class SummaryReportServiceImpl implements SummaryReportService {

    private final JdbcTemplate jdbcTemplate;

    public SummaryReportServiceImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<SummaryReportResponse> getSummaryReportList(SummaryReportRequest request) {
        try {
            String year = extractYear(request.getStartTime());
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT ");
            sql.append(" LEFT(wrm.time_hour, 8) AS reportTime, ");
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
            sql.append(" FROM web_report_nt_mat");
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
            
            sql.append("GROUP BY wrm.channel_id, wrm.dsp_id, wrm.slot_id, LEFT(wrm.time_hour, 8) ");
            sql.append("ORDER BY wrm.time_hour DESC ");
            sql.append("LIMIT ? OFFSET ? ");
            params.add(request.getPageSize());
            params.add((request.getPage() - 1) * request.getPageSize());
            
            return jdbcTemplate.query(sql.toString(), params.toArray(), new SummaryReportRowMapper());
        } catch (Exception e) {
            log.error("获取汇总报表列表失败", e);
            return new ArrayList<>();
        }
    }

    @Override
    public String downloadSummaryReport(SummaryReportRequest request) {
        List<SummaryReportResponse> data = getSummaryReportList(request);
        return convertToCsv(data);
    }

    private String extractYear(String timeStr) {
        if (timeStr != null && timeStr.length() >= 4) {
            return timeStr.substring(0, 4);
        }
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy"));
    }

    private String convertToCsv(List<SummaryReportResponse> data) {
        if (data == null || data.isEmpty()) {
            return "";
        }
        
        StringBuilder csv = new StringBuilder();
        csv.append("报表时间,渠道ID,渠道名称,DSP ID,DSP名称,广告位ID,广告位名称,DSP广告位ID,DSP广告位名称,");
        csv.append("请求数,响应数,展示数,点击数,收入,成本,利润,填充率,点击率,eCPM\n");
        
        for (SummaryReportResponse item : data) {
            csv.append(item.getReportTime() != null ? item.getReportTime() : "").append(",");
            csv.append(item.getChannelId() != null ? item.getChannelId() : "").append(",");
            csv.append(item.getChannelName() != null ? item.getChannelName() : "").append(",");
            csv.append(item.getDspId() != null ? item.getDspId() : "").append(",");
            csv.append(item.getDspName() != null ? item.getDspName() : "").append(",");
            csv.append(item.getSlotId() != null ? item.getSlotId() : "").append(",");
            csv.append(item.getSlotName() != null ? item.getSlotName() : "").append(",");
            csv.append(item.getDspSlotId() != null ? item.getDspSlotId() : "").append(",");
            csv.append(item.getDspSlotName() != null ? item.getDspSlotName() : "").append(",");
            csv.append(item.getReqSmt() != null ? item.getReqSmt() : 0).append(",");
            csv.append(item.getResSmt() != null ? item.getResSmt() : 0).append(",");
            csv.append(item.getUniShowSmt() != null ? item.getUniShowSmt() : 0).append(",");
            csv.append(item.getUniClkSmt() != null ? item.getUniClkSmt() : 0).append(",");
            csv.append(item.getIncome() != null ? item.getIncome() : 0).append(",");
            csv.append(item.getCost() != null ? item.getCost() : 0).append(",");
            csv.append(item.getProfit() != null ? item.getProfit() : 0).append(",");
            csv.append(item.getFillRate() != null ? item.getFillRate() : "0%").append(",");
            csv.append(item.getClickRate() != null ? item.getClickRate() : "0%").append(",");
            csv.append(item.getEcpm() != null ? item.getEcpm() : "0").append("\n");
        }
        
        return csv.toString();
    }

    private static class SummaryReportRowMapper implements RowMapper<SummaryReportResponse> {
        @Override
        public SummaryReportResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
            SummaryReportResponse response = new SummaryReportResponse();
            response.setReportTime(rs.getString("reportTime"));
            response.setChannelId(rs.getInt("channel_id"));
            response.setDspId(rs.getInt("dsp_id"));
            response.setSlotId(rs.getInt("slot_id"));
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

