package com.adx.rtb.domain.dsp.repository;

import com.adx.rtb.domain.dsp.model.Dsp;
import com.adx.rtb.domain.dsp.model.DspSlot;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcDspRepository implements DspRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcDspRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Dsp> DSP_MAPPER = (rs, rowNum) -> Dsp.builder()
        .dspId(rs.getInt("dsp_id"))
        .accountId(getIntOrNull(rs, "account_id"))
        .dspName(rs.getString("dsp_name"))
        .dspType(getIntOrNull(rs, "dsp_type"))
        .bidUrl(rs.getString("bid_url"))
        .ekey(rs.getString("ekey"))
        .priceMacro(rs.getString("price_macro"))
        .build();

    private static final RowMapper<DspSlot> DSP_SLOT_MAPPER = (rs, rowNum) -> {
        DspSlot.DspSlotBuilder builder = DspSlot.builder()
            .dspSlotId(rs.getInt("dsp_slot_id"))
            .dspId(getIntOrNull(rs, "dsp_id"))
            .slotTypeId(getIntOrNull(rs, "slot_type_id"))
            .dspSlotName(rs.getString("dsp_slot_name"))
            .dspSlotCode(rs.getString("dsp_slot_code"))
            .dspSlotExt(rs.getString("dsp_slot_ext"))
            .billingType(getIntOrNull(rs, "billing_type"))
            .settlementType(getIntOrNull(rs, "settlement_type"))
            .cpmPrice(getIntOrNull(rs, "cpm_price"))
            .maxQps(getIntOrNull(rs, "max_qps"))
            .isEnable(getIntOrNull(rs, "is_enable"))
            .appName(rs.getString("app_name"))
            .appBundle(rs.getString("app_bundle"))
            .appVer(rs.getString("app_ver"))
            .budget(rs.getString("budget"))
            .evenlyStatus(getIntOrNull(rs, "evenly_status"))
            .flowType(getIntOrNull(rs, "flow_type"))
            .flowSize(getIntOrNull(rs, "flow_size"));
        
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
    public Optional<Dsp> findById(Integer dspId) {
        String sql = "SELECT * FROM web_user_dsp WHERE dsp_id = ?";
        List<Dsp> results = jdbcTemplate.query(sql, DSP_MAPPER, dspId);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public List<Dsp> findAllActive() {
        String sql = "SELECT * FROM web_user_dsp";
        return jdbcTemplate.query(sql, DSP_MAPPER);
    }

    @Override
    public Optional<DspSlot> findDspSlotById(Integer dspSlotId) {
        String sql = "SELECT * FROM web_slot_dsp WHERE dsp_slot_id = ? AND is_enable = 0";
        List<DspSlot> results = jdbcTemplate.query(sql, DSP_SLOT_MAPPER, dspSlotId);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public List<DspSlot> findDspSlotsByDspId(Integer dspId) {
        String sql = "SELECT * FROM web_slot_dsp WHERE dsp_id = ? AND is_enable = 0";
        return jdbcTemplate.query(sql, DSP_SLOT_MAPPER, dspId);
    }
}

