package com.adx.rtb.domain.creative.repository;

import com.adx.rtb.domain.creative.model.Creative;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcCreativeRepository implements CreativeRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcCreativeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Creative> CREATIVE_MAPPER = (rs, rowNum) -> {
        Creative.CreativeBuilder builder = Creative.builder()
            .creativeId(getIntOrNull(rs, "creative_id"))
            .crid(rs.getString("crid"))
            .slotId(getIntOrNull(rs, "slot_id"))
            .dspId(getIntOrNull(rs, "dsp_id"))
            .dspSlotId(getIntOrNull(rs, "dsp_slot_id"))
            .contentType(getIntOrNull(rs, "content_type"))
            .creativeStatus(getIntOrNull(rs, "creative_status"))
            .cert(getIntOrNull(rs, "cert"))
            .refuseReason(rs.getString("refuse_reason"))
            .deeplink(rs.getString("deeplink"))
            .landingPage(rs.getString("landing_page"))
            .appPkg(rs.getString("app_pkg"))
            .imgUrl(rs.getString("img_url"))
            .videoUrl(rs.getString("video_url"))
            .videoSize(getIntOrNull(rs, "video_size"))
            .duration(getIntOrNull(rs, "duration"))
            .width(rs.getString("width"))
            .height(rs.getString("height"))
            .imgSize(rs.getString("img_size"))
            .title(rs.getString("title"))
            .textDesc(rs.getString("text_desc"))
            .brand(rs.getString("brand"))
            .videoWidth(getIntOrNull(rs, "video_width"))
            .videoHeight(getIntOrNull(rs, "video_height"))
            .videoType(rs.getString("video_type"))
            .crmd5(rs.getString("crmd5"))
            .planId(getIntOrNull(rs, "plan_id"))
            .creativeType(getIntOrNull(rs, "creative_type"))
            .tpid(getIntOrNull(rs, "tpid"))
            .dpAddress(rs.getString("dp_address"))
            .creativeSet(getIntOrNull(rs, "creative_set"))
            .creativeDescribe(rs.getString("creative_describe"));
        
        String startTime = rs.getString("start_time");
        if (startTime != null) {
            builder.startTime(LocalDateTime.parse(startTime.replace(" ", "T")));
        }
        String endTime = rs.getString("end_time");
        if (endTime != null) {
            builder.endTime(LocalDateTime.parse(endTime.replace(" ", "T")));
        }
        String createTime = rs.getString("create_time");
        if (createTime != null) {
            builder.createTime(LocalDateTime.parse(createTime.replace(" ", "T")));
        }
        String lastUpdateTime = rs.getString("last_update_time");
        if (lastUpdateTime != null) {
            builder.lastUpdateTime(LocalDateTime.parse(lastUpdateTime.replace(" ", "T")));
        }
        
        return builder.build();
    };

    private static Integer getIntOrNull(ResultSet rs, String column) throws SQLException {
        int value = rs.getInt(column);
        return rs.wasNull() ? null : value;
    }

    @Override
    public Optional<Creative> findById(Integer creativeId) {
        String sql = "SELECT * FROM web_creative WHERE creative_id = ?";
        List<Creative> results = jdbcTemplate.query(sql, CREATIVE_MAPPER, creativeId);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    @Override
    public List<Creative> findBySlotIdAndDspId(Integer slotId, Integer dspId) {
        String sql = "SELECT * FROM web_creative WHERE slot_id = ? AND dsp_id = ? AND cert = 1 AND creative_set = 1";
        return jdbcTemplate.query(sql, CREATIVE_MAPPER, slotId, dspId);
    }

    @Override
    public List<Creative> findActiveCreativesBySlot(Integer slotId) {
        String sql = "SELECT * FROM web_creative WHERE slot_id = ? AND cert = 1 AND creative_set = 1";
        return jdbcTemplate.query(sql, CREATIVE_MAPPER, slotId);
    }
}

