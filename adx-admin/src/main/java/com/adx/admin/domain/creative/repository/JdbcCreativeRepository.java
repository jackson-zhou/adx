package com.adx.admin.domain.creative.repository;

import com.adx.admin.domain.creative.dto.CreativeListRequest;
import com.adx.rtb.domain.creative.model.Creative;
import com.adx.rtb.domain.creative.repository.JdbcCreativeRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 创意 Repository 实现
 */
@Repository
public class JdbcCreativeRepository implements CreativeRepository {

    private final com.adx.rtb.domain.creative.repository.JdbcCreativeRepository rtbCreativeRepository;
    private final JdbcTemplate jdbcTemplate;

    public JdbcCreativeRepository(
        com.adx.rtb.domain.creative.repository.JdbcCreativeRepository rtbCreativeRepository,
        JdbcTemplate jdbcTemplate
    ) {
        this.rtbCreativeRepository = rtbCreativeRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Creative> findAll(CreativeListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT * FROM web_creative WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getSlotId() != null) {
            sql.append(" AND slot_id = ?");
            params.add(request.getSlotId());
        }
        if (request.getDspId() != null) {
            sql.append(" AND dsp_id = ?");
            params.add(request.getDspId());
        }
        if (request.getCreativeStatus() != null) {
            sql.append(" AND creative_status = ?");
            params.add(request.getCreativeStatus());
        }
        if (request.getCrid() != null && !request.getCrid().isEmpty()) {
            sql.append(" AND crid LIKE ?");
            params.add("%" + request.getCrid() + "%");
        }
        
        sql.append(" LIMIT ? OFFSET ?");
        params.add(request.getPageSize());
        params.add((request.getPage() - 1) * request.getPageSize());
        
        // TODO: 实现完整查询
        return new ArrayList<>();
    }

    @Override
    public Long count(CreativeListRequest request) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM web_creative WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (request.getSlotId() != null) {
            sql.append(" AND slot_id = ?");
            params.add(request.getSlotId());
        }
        if (request.getDspId() != null) {
            sql.append(" AND dsp_id = ?");
            params.add(request.getDspId());
        }
        if (request.getCreativeStatus() != null) {
            sql.append(" AND creative_status = ?");
            params.add(request.getCreativeStatus());
        }
        if (request.getCrid() != null && !request.getCrid().isEmpty()) {
            sql.append(" AND crid LIKE ?");
            params.add("%" + request.getCrid() + "%");
        }
        
        return jdbcTemplate.queryForObject(sql.toString(), Long.class, params.toArray());
    }

    @Override
    public Optional<Creative> findById(Integer creativeId) {
        return rtbCreativeRepository.findById(creativeId);
    }

    @Override
    public void save(Creative creative) {
        // TODO: 实现保存逻辑
    }

    @Override
    public void update(Creative creative) {
        // TODO: 实现更新逻辑
    }

    @Override
    public void delete(Integer creativeId) {
        // TODO: 实现软删除
        String sql = "UPDATE web_creative SET creative_status = 3 WHERE creative_id = ?";
        jdbcTemplate.update(sql, creativeId);
    }
}

