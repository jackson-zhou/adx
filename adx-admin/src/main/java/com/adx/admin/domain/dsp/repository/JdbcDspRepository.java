package com.adx.admin.domain.dsp.repository;

import com.adx.admin.domain.dsp.dto.DspListRequest;
import com.adx.admin.domain.dsp.dto.DspSlotListRequest;
import com.adx.rtb.domain.dsp.model.Dsp;
import com.adx.rtb.domain.dsp.model.DspSlot;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DSP Repository 实现
 */
@Repository
public class JdbcDspRepository implements DspRepository {

    private final com.adx.rtb.domain.dsp.repository.JdbcDspRepository rtbDspRepository;
    private final JdbcTemplate jdbcTemplate;

    public JdbcDspRepository(
        com.adx.rtb.domain.dsp.repository.JdbcDspRepository rtbDspRepository,
        JdbcTemplate jdbcTemplate
    ) {
        this.rtbDspRepository = rtbDspRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Dsp> findAll(DspListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT * FROM user_dsp WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getDspName() != null && !request.getDspName().isEmpty()) {
            sql.append(" AND dsp_name LIKE ?");
            params.add("%" + request.getDspName() + "%");
        }
        if (request.getDspType() != null) {
            sql.append(" AND dsp_type = ?");
            params.add(request.getDspType());
        }
        
        sql.append(" LIMIT ? OFFSET ?");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());
        
        // TODO: 实现完整查询
        return new ArrayList<>();
    }

    @Override
    public Long count(DspListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM user_dsp WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getDspName() != null && !request.getDspName().isEmpty()) {
            sql.append(" AND dsp_name LIKE ?");
            params.add("%" + request.getDspName() + "%");
        }
        if (request.getDspType() != null) {
            sql.append(" AND dsp_type = ?");
            params.add(request.getDspType());
        }
        
        return jdbcTemplate.queryForObject(sql.toString(), Long.class, params.toArray());
    }

    @Override
    public Optional<Dsp> findById(Integer dspId) {
        return rtbDspRepository.findById(dspId);
    }

    @Override
    public void save(Dsp dsp) {
        // TODO: 实现保存逻辑
    }

    @Override
    public void update(Dsp dsp) {
        // TODO: 实现更新逻辑
    }

    @Override
    public List<DspSlot> findAllSlots(DspSlotListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT * FROM slot_dsp WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getDspId() != null) {
            sql.append(" AND dsp_id = ?");
            params.add(request.getDspId());
        }
        if (request.getDspSlotId() != null) {
            sql.append(" AND dsp_slot_id = ?");
            params.add(request.getDspSlotId());
        }
        if (request.getDspSlotName() != null && !request.getDspSlotName().isEmpty()) {
            sql.append(" AND dsp_slot_name LIKE ?");
            params.add("%" + request.getDspSlotName() + "%");
        }
        if (request.getIsEnable() != null) {
            sql.append(" AND is_enable = ?");
            params.add(request.getIsEnable());
        }
        
        sql.append(" LIMIT ? OFFSET ?");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());
        
        // TODO: 实现完整查询
        return new ArrayList<>();
    }

    @Override
    public Long countSlots(DspSlotListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM slot_dsp WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getDspId() != null) {
            sql.append(" AND dsp_id = ?");
            params.add(request.getDspId());
        }
        if (request.getDspSlotId() != null) {
            sql.append(" AND dsp_slot_id = ?");
            params.add(request.getDspSlotId());
        }
        if (request.getDspSlotName() != null && !request.getDspSlotName().isEmpty()) {
            sql.append(" AND dsp_slot_name LIKE ?");
            params.add("%" + request.getDspSlotName() + "%");
        }
        if (request.getIsEnable() != null) {
            sql.append(" AND is_enable = ?");
            params.add(request.getIsEnable());
        }
        
        return jdbcTemplate.queryForObject(sql.toString(), Long.class, params.toArray());
    }

    @Override
    public Optional<DspSlot> findSlotById(Integer dspSlotId) {
        return rtbDspRepository.findDspSlotById(dspSlotId);
    }

    @Override
    public void saveSlot(DspSlot slot) {
        // TODO: 实现保存逻辑
    }

    @Override
    public void updateSlot(DspSlot slot) {
        // TODO: 实现更新逻辑
    }

    @Override
    public void deleteSlot(Integer dspSlotId) {
        // TODO: 实现软删除
        String sql = "UPDATE slot_dsp SET is_enable = 0 WHERE dsp_slot_id = ?";
        jdbcTemplate.update(sql, dspSlotId);
    }
}

