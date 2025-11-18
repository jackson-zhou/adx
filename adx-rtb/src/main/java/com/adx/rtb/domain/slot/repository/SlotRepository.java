package com.adx.rtb.domain.slot.repository;

import com.adx.rtb.domain.slot.model.Slot;

import java.util.List;
import java.util.Optional;

public interface SlotRepository {
    Optional<Slot> findById(Integer slotId);
    List<Slot> findByAppId(Integer appId);
    List<Slot> findActiveSlots();
}

