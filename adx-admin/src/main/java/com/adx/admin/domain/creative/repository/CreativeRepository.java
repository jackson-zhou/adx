package com.adx.admin.domain.creative.repository;

import com.adx.admin.domain.creative.dto.CreativeListRequest;
import com.adx.rtb.domain.creative.model.Creative;

import java.util.List;
import java.util.Optional;

/**
 * 创意 Repository
 */
public interface CreativeRepository {
    List<Creative> findAll(CreativeListRequest request);
    Long count(CreativeListRequest request);
    Optional<Creative> findById(Integer creativeId);
    void save(Creative creative);
    void update(Creative creative);
    void delete(Integer creativeId);
}

