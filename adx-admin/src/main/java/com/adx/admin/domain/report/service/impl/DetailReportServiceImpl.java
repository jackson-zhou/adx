package com.adx.admin.domain.report.service.impl;

import com.adx.admin.domain.report.dto.DetailReportRequest;
import com.adx.admin.domain.report.dto.DetailReportResponse;
import com.adx.admin.domain.report.service.DetailReportService;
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
 * 明细报表服务实现
 */
@Slf4j
@Service
public class DetailReportServiceImpl implements DetailReportService {

    private final JdbcTemplate jdbcTemplate;

    public DetailReportServiceImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<DetailReportResponse> getDetailReportList(DetailReportRequest request) {
        try {
            String year = extractYear(request.getStartTime());
            StringBuilder sql = new StringBuilder();
            sql.append("SELECT ");
            sql.append(" LEFT(wrd.time_hour, 8) AS reportDate, ");
            sql.append(" wrd.channel_id, ");
            sql.append(" wrd.dsp_id, ");
            sql.append(" wrd.slot_id, ");
            sql.append(" wrd.dsp_slot_id, ");
            sql.append(" SUM(wrd.req_smt) AS reqSmt, ");
            sql.append(" SUM(wrd.res_smt) AS resSmt, ");
            sql.append(" SUM(wrd.uni_show_smt) AS uniShowSmt, ");
            sql.append(" SUM(wrd.uni_clk_smt) AS uniClkSmt, ");
            sql.append(" ROUND(SUM(wrd.income) / 10000000, 2) AS income, ");
            sql.append(" ROUND(SUM(wrd.cost) / 10000000, 2) AS cost, ");
            sql.append(" IFNULL(CONCAT(ROUND(SUM(wrd.res_smt) / SUM(wrd.req_smt) * 100, 2), '%'), '0.00%') AS fillRate, ");
            sql.append(" IFNULL(CONCAT(ROUND(SUM(wrd.uni_clk_smt) / SUM(wrd.uni_show_smt) * 100, 2), '%'), '0.00%') AS clickRate, ");
            sql.append(" IFNULL(ROUND(ROUND(SUM(wrd.income) / 10000000, 2) / SUM(wrd.uni_show_smt) * 1000, 2), 0) AS ecpm, ");
            sql.append(" MAX(wrd.is_right) AS isRight ");
            sql.append(" FROM web_report_detail");
            sql.append(year != null ? year : "");
            sql.append(" AS wrd WHERE 1=1 ");
            
            List<Object> params = new ArrayList<>();
            if (StringUtils.hasText(request.getStartTime()) && StringUtils.hasText(request.getEndTime())) {
                sql.append("AND wrd.time_hour BETWEEN CONCAT(?, '00') AND CONCAT(?, '23') ");
                params.add(request.getStartTime());
                params.add(request.getEndTime());
            }
            
            if (StringUtils.hasText(request.getChannelId())) {
                sql.append("AND wrd.channel_id = ? ");
                params.add(request.getChannelId());
            }
            
            if (request.getDspId() != null) {
                sql.append("AND wrd.dsp_id = ? ");
                params.add(request.getDspId());
            }
            
            if (StringUtils.hasText(request.getSlotIdList())) {
                sql.append("AND wrd.slot_id IN (").append(request.getSlotIdList()).append(") ");
            }
            
            if (StringUtils.hasText(request.getDspSlotIdList())) {
                sql.append("AND wrd.dsp_slot_id IN (").append(request.getDspSlotIdList()).append(") ");
            }
            
            if (request.getIsRight() != null) {
                sql.append("AND wrd.is_right = ? ");
                params.add(request.getIsRight());
            }
            
            sql.append("GROUP BY wrd.channel_id, wrd.dsp_id, wrd.slot_id, wrd.dsp_slot_id, LEFT(wrd.time_hour, 8) ");
            
            // 排序
            if (StringUtils.hasText(request.getSortField())) {
                sql.append(" ORDER BY ").append(request.getSortField());
                if ("desc".equalsIgnoreCase(request.getSortOrder())) {
                    sql.append(" DESC");
                }
            } else {
                sql.append(" ORDER BY wrd.time_hour DESC");
            }
            
            // 分页
            sql.append(" LIMIT ? OFFSET ? ");
            params.add(request.getPageSize());
            params.add((request.getPage() - 1) * request.getPageSize());
            
            return jdbcTemplate.query(sql.toString(), params.toArray(), new DetailReportRowMapper());
        } catch (Exception e) {
            log.error("获取明细报表列表失败", e);
            return new ArrayList<>();
        }
    }

    @Override
    public String downloadDetailReport(DetailReportRequest request) {
        List<DetailReportResponse> data = getDetailReportList(request);
        return convertToCsv(data);
    }

    @Override
    public void markAsReconciled(List<Integer> detailIds) {
        if (detailIds == null || detailIds.isEmpty()) {
            return;
        }
        String sql = "UPDATE web_report_detail SET is_right = 1 WHERE detail_id IN (" +
            String.join(",", detailIds.stream().map(String::valueOf).toList()) + ")";
        jdbcTemplate.update(sql);
    }

    @Override
    public void addRemark(Integer detailId, String remark) {
        String sql = "UPDATE web_report_detail SET remark = ? WHERE detail_id = ?";
        jdbcTemplate.update(sql, remark, detailId);
    }

    private String extractYear(String timeStr) {
        if (timeStr != null && timeStr.length() >= 4) {
            return timeStr.substring(0, 4);
        }
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy"));
    }

    private String convertToCsv(List<DetailReportResponse> data) {
        if (data == null || data.isEmpty()) {
            return "";
        }
        
        StringBuilder csv = new StringBuilder();
        csv.append("报表日期,渠道ID,渠道名称,DSP ID,DSP名称,广告位ID,广告位名称,DSP广告位ID,DSP广告位名称,");
        csv.append("请求数,响应数,展示数,点击数,收入,成本,利润,填充率,点击率,eCPM,是否对账,备注\n");
        
        for (DetailReportResponse item : data) {
            csv.append(item.getReportDate() != null ? item.getReportDate() : "").append(",");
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
            csv.append(item.getEcpm() != null ? item.getEcpm() : "0").append(",");
            csv.append(item.getIsRight() != null && item.getIsRight() == 1 ? "已对账" : "未对账").append(",");
            csv.append(item.getRemark() != null ? item.getRemark() : "").append("\n");
        }
        
        return csv.toString();
    }

    private static class DetailReportRowMapper implements RowMapper<DetailReportResponse> {
        @Override
        public DetailReportResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
            DetailReportResponse response = new DetailReportResponse();
            response.setReportDate(rs.getString("reportDate"));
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
            response.setIsRight(rs.getInt("isRight"));
            return response;
        }
    }
}

