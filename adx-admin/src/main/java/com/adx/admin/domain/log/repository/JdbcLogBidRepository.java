package com.adx.admin.domain.log.repository;

import com.adx.admin.domain.log.dto.LogBidRequest;
import com.adx.admin.domain.log.dto.LogBidResponse;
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
 * 竞价日志仓储 JDBC 实现
 */
@Slf4j
@Repository
@RequiredArgsConstructor
public class JdbcLogBidRepository implements LogBidRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<LogBidResponse.LogBidItem> findAll(LogBidRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT MAX(wuc.channel_name) AS channelName, ");
        sql.append("       MAX(wud.dsp_name) AS dspName, ");
        sql.append("       MAX(wsi.slot_name) AS slotName, ");
        sql.append("       MAX(wsd.dsp_slot_name) AS dspSlotName, ");
        sql.append("       MAX(wai.app_name) AS appName, ");
        sql.append("       temp.time_hour_res AS timeHourRes, ");
        sql.append("       temp.date_res AS dateRes, ");
        sql.append("       temp.channel_id AS channelId, ");
        sql.append("       temp.dsp_id AS dspId, ");
        sql.append("       temp.slot_id AS slotId, ");
        sql.append("       temp.dsp_slot_id AS dspSlotId, ");
        sql.append("       temp.app_id AS appId, ");
        sql.append("       MAX(temp.app_bundle) AS appBundle, ");
        sql.append("       MAX(temp.app_ver) AS appVer, ");
        sql.append("       IFNULL(SUM(temp.req_smt), 0) AS reqSmt, ");
        sql.append("       IFNULL(SUM(temp.res_smt), 0) AS resSmt, ");
        sql.append("       IFNULL(SUM(temp.win_smt), 0) AS winSmt, ");
        sql.append("       IFNULL(SUM(temp.show_smt), 0) AS showSmt, ");
        sql.append("       IFNULL(SUM(temp.clk_smt), 0) AS clkSmt, ");
        sql.append("       IFNULL(SUM(temp.dpst_smt), 0) AS dpstSmt, ");
        sql.append("       IFNULL(SUM(temp.dpsu_smt), 0) AS dpsuSmt, ");
        sql.append("       IFNULL(SUM(temp.dpfa_smt), 0) AS dpfaSmt, ");
        sql.append("       IFNULL(SUM(temp.bid_price), 0) AS bidPrice, ");
        sql.append("       IFNULL(SUM(temp.bid_dsp_price), 0) AS bidDspPrice, ");
        sql.append("       IFNULL(SUM(temp.base_price), 0) AS basePrice, ");
        sql.append("       IFNULL(SUM(temp.win_price), 0) AS winPrice, ");
        sql.append("       IFNULL(SUM(temp.auction_price), 0) AS auctionPrice ");
        sql.append("FROM ( ");
        sql.append("    SELECT time_hour_res, date_res, channel_id, dsp_id, slot_id, ");
        sql.append("           dsp_slot_id, app_id, app_bundle, app_ver, ");
        sql.append("           req_smt, res_smt, win_smt, show_smt, clk_smt, ");
        sql.append("           dpst_smt, dpsu_smt, dpfa_smt, ");
        sql.append("           bid_price, bid_dsp_price, base_price, win_price, auction_price ");
        sql.append("    FROM log_bid ");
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

        if (request.getAppId() != null) {
            sql.append("    AND app_id = ? ");
            params.add(request.getAppId());
        }

        if (request.getHoursOrDays() != null && request.getStartTime() != null && request.getEndTime() != null) {
            if (request.getHoursOrDays() == 2) {
                // 按小时
                sql.append("    AND time_hour_res BETWEEN ? AND ? ");
                params.add(request.getStartTime());
                params.add(request.getEndTime());
            } else if (request.getHoursOrDays() == 1) {
                // 按天
                sql.append("    AND date_res BETWEEN ? AND ? ");
                params.add(String.valueOf(request.getStartTime()));
                params.add(String.valueOf(request.getEndTime()));
            }
        }

        sql.append(") temp ");
        sql.append("LEFT JOIN web_user_channel AS wuc ON (temp.channel_id = wuc.channel_id) ");
        sql.append("LEFT JOIN web_user_dsp AS wud ON (temp.dsp_id = wud.dsp_id) ");
        sql.append("LEFT JOIN web_slot_info AS wsi ON (temp.slot_id = wsi.slot_id) ");
        sql.append("LEFT JOIN web_slot_dsp AS wsd ON (temp.dsp_slot_id = wsd.dsp_slot_id) ");
        sql.append("LEFT JOIN web_app_info AS wai ON (temp.app_id = wai.app_id) ");
        sql.append("GROUP BY temp.time_hour_res, temp.date_res, temp.channel_id, temp.dsp_id, ");
        sql.append("         temp.slot_id, temp.dsp_slot_id, temp.app_id ");
        sql.append("ORDER BY temp.time_hour_res DESC ");
        sql.append("LIMIT ? OFFSET ? ");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());

        return jdbcTemplate.query(sql.toString(), params.toArray(), new LogBidItemRowMapper());
    }

    @Override
    public Long count(LogBidRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT COUNT(DISTINCT CONCAT(time_hour_res, '_', channel_id, '_', dsp_id, '_', slot_id, '_', dsp_slot_id, '_', IFNULL(app_id, 0))) ");
        sql.append("FROM log_bid WHERE 1=1 ");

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

        if (request.getAppId() != null) {
            sql.append("AND app_id = ? ");
            params.add(request.getAppId());
        }

        if (request.getHoursOrDays() != null && request.getStartTime() != null && request.getEndTime() != null) {
            if (request.getHoursOrDays() == 2) {
                sql.append("AND time_hour_res BETWEEN ? AND ? ");
                params.add(request.getStartTime());
                params.add(request.getEndTime());
            } else if (request.getHoursOrDays() == 1) {
                sql.append("AND date_res BETWEEN ? AND ? ");
                params.add(String.valueOf(request.getStartTime()));
                params.add(String.valueOf(request.getEndTime()));
            }
        }

        Long result = jdbcTemplate.queryForObject(sql.toString(), params.toArray(), Long.class);
        return result != null ? result : 0L;
    }

    private static class LogBidItemRowMapper implements RowMapper<LogBidResponse.LogBidItem> {
        @Override
        public LogBidResponse.LogBidItem mapRow(ResultSet rs, int rowNum) throws SQLException {
            return LogBidResponse.LogBidItem.builder()
                    .timeHourRes(rs.getInt("timeHourRes"))
                    .dateRes(rs.getString("dateRes"))
                    .channelId(rs.getInt("channelId"))
                    .channelName(rs.getString("channelName"))
                    .dspId(rs.getInt("dspId"))
                    .dspName(rs.getString("dspName"))
                    .slotId(rs.getInt("slotId"))
                    .slotName(rs.getString("slotName"))
                    .dspSlotId(rs.getInt("dspSlotId"))
                    .dspSlotName(rs.getString("dspSlotName"))
                    .appId(rs.getInt("appId"))
                    .appName(rs.getString("appName"))
                    .appBundle(rs.getString("appBundle"))
                    .appVer(rs.getString("appVer"))
                    .reqSmt(rs.getInt("reqSmt"))
                    .resSmt(rs.getInt("resSmt"))
                    .winSmt(rs.getInt("winSmt"))
                    .showSmt(rs.getInt("showSmt"))
                    .clkSmt(rs.getInt("clkSmt"))
                    .dpstSmt(rs.getInt("dpstSmt"))
                    .dpsuSmt(rs.getInt("dpsuSmt"))
                    .dpfaSmt(rs.getInt("dpfaSmt"))
                    .bidPrice(rs.getInt("bidPrice"))
                    .bidDspPrice(rs.getInt("bidDspPrice"))
                    .basePrice(rs.getInt("basePrice"))
                    .winPrice(rs.getInt("winPrice"))
                    .auctionPrice(rs.getInt("auctionPrice"))
                    .build();
        }
    }
}

