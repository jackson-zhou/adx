package com.adx.rtb.domain.dsp.repository;

import com.adx.rtb.domain.dsp.model.Dsp;
import com.adx.rtb.domain.dsp.model.DspSlot;

import java.util.List;
import java.util.Optional;

public interface DspRepository {
    Optional<Dsp> findById(Integer dspId);
    List<Dsp> findAllActive();
    Optional<DspSlot> findDspSlotById(Integer dspSlotId);
    List<DspSlot> findDspSlotsByDspId(Integer dspId);
}

