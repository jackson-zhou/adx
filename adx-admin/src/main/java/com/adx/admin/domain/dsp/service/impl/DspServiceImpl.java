package com.adx.admin.domain.dsp.service.impl;

import com.adx.admin.domain.dsp.dto.*;
import com.adx.admin.domain.dsp.repository.DspRepository;
import com.adx.admin.domain.dsp.service.DspService;
import com.adx.rtb.domain.dsp.model.Dsp;
import com.adx.rtb.domain.dsp.model.DspSlot;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * DSP 管理服务实现
 */
@Service
public class DspServiceImpl implements DspService {

    private final DspRepository dspRepository;

    public DspServiceImpl(DspRepository dspRepository) {
        this.dspRepository = dspRepository;
    }

    @Override
    public DspListResponse list(DspListRequest request) {
        List<DspDTO> items = dspRepository.findAll(request)
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        
        Long total = dspRepository.count(request);
        
        return DspListResponse.builder()
            .items(items)
            .total(total)
            .page(request.getPage())
            .pageSize(request.getPageSize())
            .build();
    }

    @Override
    public DspDTO getById(Integer dspId) {
        return dspRepository.findById(dspId)
            .map(this::toDTO)
            .orElseThrow(() -> new RuntimeException("DSP 不存在: " + dspId));
    }

    @Override
    @Transactional
    public void create(DspDTO dsp) {
        dspRepository.save(toEntity(dsp));
    }

    @Override
    @Transactional
    public void update(DspDTO dsp) {
        dspRepository.update(toEntity(dsp));
    }

    @Override
    public DspSlotListResponse listSlots(DspSlotListRequest request) {
        List<DspSlotDTO> items = dspRepository.findAllSlots(request)
            .stream()
            .map(this::slotToDTO)
            .collect(Collectors.toList());
        
        Long total = dspRepository.countSlots(request);
        
        return DspSlotListResponse.builder()
            .items(items)
            .total(total)
            .page(request.getPage())
            .pageSize(request.getPageSize())
            .build();
    }

    @Override
    public DspSlotDTO getSlotById(Integer dspSlotId) {
        return dspRepository.findSlotById(dspSlotId)
            .map(this::slotToDTO)
            .orElseThrow(() -> new RuntimeException("DSP 广告位不存在: " + dspSlotId));
    }

    @Override
    @Transactional
    public void createSlot(DspSlotDTO slot) {
        dspRepository.saveSlot(slotToEntity(slot));
    }

    @Override
    @Transactional
    public void updateSlot(DspSlotDTO slot) {
        dspRepository.updateSlot(slotToEntity(slot));
    }

    @Override
    @Transactional
    public void deleteSlot(Integer dspSlotId) {
        dspRepository.deleteSlot(dspSlotId);
    }

    @Override
    @Transactional
    public void updateStatus(Integer dspId, Integer status) {
        Dsp dsp = dspRepository.findById(dspId)
            .orElseThrow(() -> new RuntimeException("DSP 不存在: " + dspId));
        // TODO: 更新状态字段（如果 Dsp 模型有状态字段）
        dspRepository.update(dsp);
    }

    private DspDTO toDTO(Dsp dsp) {
        return DspDTO.builder()
            .dspId(dsp.getDspId())
            .accountId(dsp.getAccountId())
            .dspName(dsp.getDspName())
            .dspType(dsp.getDspType())
            .bidUrl(dsp.getBidUrl())
            .ekey(dsp.getEkey())
            .priceMacro(dsp.getPriceMacro())
            .build();
    }

    private Dsp toEntity(DspDTO dto) {
        return Dsp.builder()
            .dspId(dto.getDspId())
            .accountId(dto.getAccountId())
            .dspName(dto.getDspName())
            .dspType(dto.getDspType())
            .bidUrl(dto.getBidUrl())
            .ekey(dto.getEkey())
            .priceMacro(dto.getPriceMacro())
            .build();
    }

    private DspSlotDTO slotToDTO(DspSlot slot) {
        return DspSlotDTO.builder()
            .dspSlotId(slot.getDspSlotId())
            .dspId(slot.getDspId())
            .slotTypeId(slot.getSlotTypeId())
            .dspSlotName(slot.getDspSlotName())
            .dspSlotCode(slot.getDspSlotCode())
            .dspSlotExt(slot.getDspSlotExt())
            .billingType(slot.getBillingType())
            .settlementType(slot.getSettlementType())
            .cpmPrice(slot.getCpmPrice())
            .maxQps(slot.getMaxQps())
            .isEnable(slot.getIsEnable())
            .appName(slot.getAppName())
            .appBundle(slot.getAppBundle())
            .appVer(slot.getAppVer())
            .budget(slot.getBudget())
            .evenlyStatus(slot.getEvenlyStatus())
            .flowType(slot.getFlowType())
            .flowSize(slot.getFlowSize())
            .createTime(slot.getCreateTime())
            .updateTime(slot.getUpdateTime())
            .build();
    }

    private DspSlot slotToEntity(DspSlotDTO dto) {
        return DspSlot.builder()
            .dspSlotId(dto.getDspSlotId())
            .dspId(dto.getDspId())
            .slotTypeId(dto.getSlotTypeId())
            .dspSlotName(dto.getDspSlotName())
            .dspSlotCode(dto.getDspSlotCode())
            .dspSlotExt(dto.getDspSlotExt())
            .billingType(dto.getBillingType())
            .settlementType(dto.getSettlementType())
            .cpmPrice(dto.getCpmPrice())
            .maxQps(dto.getMaxQps())
            .isEnable(dto.getIsEnable())
            .appName(dto.getAppName())
            .appBundle(dto.getAppBundle())
            .appVer(dto.getAppVer())
            .budget(dto.getBudget())
            .evenlyStatus(dto.getEvenlyStatus())
            .flowType(dto.getFlowType())
            .flowSize(dto.getFlowSize())
            .createTime(dto.getCreateTime())
            .updateTime(dto.getUpdateTime())
            .build();
    }
}

