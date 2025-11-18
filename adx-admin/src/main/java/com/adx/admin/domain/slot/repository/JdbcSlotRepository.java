package com.adx.admin.domain.slot.repository;

import com.adx.admin.domain.slot.dto.SlotListRequest;
import com.adx.rtb.domain.slot.model.Slot;
import com.adx.rtb.domain.slot.repository.JdbcSlotRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 广告位 Repository 实现（Admin 模块）
 */
@Repository
public class JdbcSlotRepository implements SlotRepository {

    private final com.adx.rtb.domain.slot.repository.JdbcSlotRepository rtbSlotRepository;
    private final JdbcTemplate jdbcTemplate;

    public JdbcSlotRepository(com.adx.rtb.domain.slot.repository.JdbcSlotRepository rtbSlotRepository, JdbcTemplate jdbcTemplate) {
        this.rtbSlotRepository = rtbSlotRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Slot> findAll(SlotListRequest request) {
        // TODO: 实现分页查询
        StringBuilder sql = new StringBuilder("SELECT * FROM web_slot_info WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getChannelId() != null) {
            sql.append(" AND channel_id = ?");
            params.add(request.getChannelId());
        }
        if (request.getSlotId() != null) {
            sql.append(" AND slot_id = ?");
            params.add(request.getSlotId());
        }
        if (request.getSlotName() != null && !request.getSlotName().isEmpty()) {
            sql.append(" AND slot_name LIKE ?");
            params.add("%" + request.getSlotName() + "%");
        }
        if (request.getIsEnable() != null) {
            sql.append(" AND is_enable = ?");
            params.add(request.getIsEnable());
        }
        
        sql.append(" LIMIT ? OFFSET ?");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());
        
        // 使用 RTB 模块的 Repository 来查询
        return rtbSlotRepository.findActiveSlots(); // 简化实现
    }

    @Override
    public Long count(SlotListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM web_slot_info WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getChannelId() != null) {
            sql.append(" AND channel_id = ?");
            params.add(request.getChannelId());
        }
        if (request.getSlotId() != null) {
            sql.append(" AND slot_id = ?");
            params.add(request.getSlotId());
        }
        if (request.getSlotName() != null && !request.getSlotName().isEmpty()) {
            sql.append(" AND slot_name LIKE ?");
            params.add("%" + request.getSlotName() + "%");
        }
        if (request.getIsEnable() != null) {
            sql.append(" AND is_enable = ?");
            params.add(request.getIsEnable());
        }
        
        return jdbcTemplate.queryForObject(sql.toString(), Long.class, params.toArray());
    }

    @Override
    public Optional<Slot> findById(Integer slotId) {
        return rtbSlotRepository.findById(slotId);
    }

    @Override
    public List<Slot> findByChannelId(Integer channelId) {
        return rtbSlotRepository.findByAppId(channelId); // 简化实现
    }

    @Override
    public void save(Slot slot) {
        // TODO: 实现保存逻辑
        String sql = "INSERT INTO web_slot_info (...) VALUES (...)";
        // jdbcTemplate.update(sql, ...);
    }

    @Override
    public void update(Slot slot) {
        // TODO: 实现更新逻辑
        String sql = "UPDATE web_slot_info SET ... WHERE slot_id = ?";
        // jdbcTemplate.update(sql, ...);
    }

    @Override
    public void delete(Integer slotId) {
        // TODO: 实现软删除
        String sql = "UPDATE web_slot_info SET is_enable = 2 WHERE slot_id = ?";
        jdbcTemplate.update(sql, slotId);
    }
}

