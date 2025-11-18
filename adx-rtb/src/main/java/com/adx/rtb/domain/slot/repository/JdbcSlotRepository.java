package com.adx.rtb.domain.slot.repository;

import com.adx.rtb.domain.slot.model.Slot;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcSlotRepository implements SlotRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcSlotRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Slot> SLOT_MAPPER = (rs, rowNum) -> {
        Slot.SlotBuilder builder = Slot.builder()
            .slotId(rs.getInt("slot_id"))
            .appId(getIntOrNull(rs, "app_id"))
            .channelId(getIntOrNull(rs, "channel_id"))
            .slotTypeId(getIntOrNull(rs, "slot_type_id"))
            .slotName(rs.getString("slot_name"))
            .slotDesc(rs.getString("slot_desc"))
            .isEnable(getIntOrNull(rs, "is_enable"))
            .isTest(getIntOrNull(rs, "is_test"))
            .slotType(getIntOrNull(rs, "slot_type"))
            .sizeId(getIntOrNull(rs, "size_id"))
            .customizeSize(rs.getString("customize_size"))
            .slotPv(rs.getString("slot_pv"))
            .billingType(getIntOrNull(rs, "billing_type"))
            .settlementType(getIntOrNull(rs, "settlement_type"))
            .lowPrice(getIntOrNull(rs, "low_price"))
            .isDp(getIntOrNull(rs, "is_dp"))
            .isDownload(getIntOrNull(rs, "is_download"))
            .budget(rs.getString("budget"))
            .imageUrl(rs.getString("image_url"))
            .reason(rs.getString("reason"))
            .onTheOrder(getLongOrNull(rs, "on_the_order"))
            .mapSlotId(rs.getString("map_slot_id"))
            .slotExt(rs.getString("slot_ext"));
        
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

    private static Long getLongOrNull(ResultSet rs, String column) throws SQLException {
        long value = rs.getLong(column);
        return rs.wasNull() ? null : value;
    }

    @Override
    public Optional<Slot> findById(Integer slotId) {
        String sql = "SELECT * FROM web_slot_info WHERE slot_id = ?";
        List<Slot> results = jdbcTemplate.query(sql, SLOT_MAPPER, slotId);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public List<Slot> findByAppId(Integer appId) {
        String sql = "SELECT * FROM web_slot_info WHERE app_id = ? AND is_enable = 0";
        return jdbcTemplate.query(sql, SLOT_MAPPER, appId);
    }

    @Override
    public List<Slot> findActiveSlots() {
        String sql = "SELECT * FROM web_slot_info WHERE is_enable = 0";
        return jdbcTemplate.query(sql, SLOT_MAPPER);
    }
}

