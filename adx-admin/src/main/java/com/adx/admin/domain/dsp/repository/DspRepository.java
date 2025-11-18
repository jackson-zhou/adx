package com.adx.admin.domain.dsp.repository;

import com.adx.admin.domain.dsp.dto.DspListRequest;
import com.adx.admin.domain.dsp.dto.DspSlotListRequest;
import com.adx.rtb.domain.dsp.model.Dsp;
import com.adx.rtb.domain.dsp.model.DspSlot;

import java.util.List;
import java.util.Optional;

/**
 * DSP Repository
 */
public interface DspRepository {
    List<Dsp> findAll(DspListRequest request);
    Long count(DspListRequest request);
    Optional<Dsp> findById(Integer dspId);
    void save(Dsp dsp);
    void update(Dsp dsp);
    
    List<DspSlot> findAllSlots(DspSlotListRequest request);
    Long countSlots(DspSlotListRequest request);
    Optional<DspSlot> findSlotById(Integer dspSlotId);
    void saveSlot(DspSlot slot);
    void updateSlot(DspSlot slot);
    void deleteSlot(Integer dspSlotId);
}

