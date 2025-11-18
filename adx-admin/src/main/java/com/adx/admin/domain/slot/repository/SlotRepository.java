package com.adx.admin.domain.slot.repository;

import com.adx.admin.domain.slot.dto.SlotListRequest;
import com.adx.rtb.domain.slot.model.Slot;

import java.util.List;
import java.util.Optional;

/**
 * 广告位 Repository（Admin 模块专用）
 */
public interface SlotRepository {
    List<Slot> findAll(SlotListRequest request);
    Long count(SlotListRequest request);
    Optional<Slot> findById(Integer slotId);
    List<Slot> findByChannelId(Integer channelId);
    void save(Slot slot);
    void update(Slot slot);
    void delete(Integer slotId);
}

