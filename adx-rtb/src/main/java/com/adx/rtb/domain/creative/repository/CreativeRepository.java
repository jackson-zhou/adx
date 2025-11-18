package com.adx.rtb.domain.creative.repository;

import com.adx.rtb.domain.creative.model.Creative;

import java.util.List;
import java.util.Optional;

public interface CreativeRepository {
    Optional<Creative> findById(Integer creativeId);
    List<Creative> findBySlotIdAndDspId(Integer slotId, Integer dspId);
    List<Creative> findActiveCreativesBySlot(Integer slotId);
}

