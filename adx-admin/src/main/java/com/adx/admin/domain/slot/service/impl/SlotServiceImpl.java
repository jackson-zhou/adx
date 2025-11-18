package com.adx.admin.domain.slot.service.impl;

import com.adx.admin.domain.slot.dto.SlotDTO;
import com.adx.admin.domain.slot.dto.SlotListRequest;
import com.adx.admin.domain.slot.dto.SlotListResponse;
import com.adx.admin.domain.slot.repository.SlotRepository;
import com.adx.admin.domain.slot.service.SlotService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 广告位管理服务实现
 */
@Service
public class SlotServiceImpl implements SlotService {

    private final SlotRepository slotRepository;

    public SlotServiceImpl(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    @Override
    public SlotListResponse list(SlotListRequest request) {
        // TODO: 实现分页查询逻辑
        List<SlotDTO> items = slotRepository.findAll(request)
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        
        Long total = slotRepository.count(request);
        
        return SlotListResponse.builder()
            .items(items)
            .total(total)
            .page(request.getPage())
            .pageSize(request.getPageSize())
            .build();
    }

    @Override
    public SlotDTO getById(Integer slotId) {
        return slotRepository.findById(slotId)
            .map(this::toDTO)
            .orElseThrow(() -> new RuntimeException("广告位不存在: " + slotId));
    }

    @Override
    @Transactional
    public void create(SlotDTO slot) {
        // TODO: 实现创建逻辑
        slotRepository.save(toEntity(slot));
    }

    @Override
    @Transactional
    public void update(SlotDTO slot) {
        // TODO: 实现更新逻辑
        slotRepository.update(toEntity(slot));
    }

    @Override
    @Transactional
    public void delete(Integer slotId) {
        // TODO: 实现删除逻辑（软删除）
        slotRepository.delete(slotId);
    }

    @Override
    public List<SlotDTO> getSlotNames(Integer channelId) {
        return slotRepository.findByChannelId(channelId)
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    private SlotDTO toDTO(com.adx.rtb.domain.slot.model.Slot slot) {
        return SlotDTO.builder()
            .slotId(slot.getSlotId())
            .appId(slot.getAppId())
            .channelId(slot.getChannelId())
            .slotTypeId(slot.getSlotTypeId())
            .slotName(slot.getSlotName())
            .slotDesc(slot.getSlotDesc())
            .isEnable(slot.getIsEnable())
            .isTest(slot.getIsTest())
            .slotType(slot.getSlotType())
            .sizeId(slot.getSizeId())
            .customizeSize(slot.getCustomizeSize())
            .billingType(slot.getBillingType())
            .settlementType(slot.getSettlementType())
            .lowPrice(slot.getLowPrice())
            .isDp(slot.getIsDp())
            .isDownload(slot.getIsDownload())
            .budget(slot.getBudget())
            .imageUrl(slot.getImageUrl())
            .reason(slot.getReason())
            .onTheOrder(slot.getOnTheOrder())
            .mapSlotId(slot.getMapSlotId())
            .slotExt(slot.getSlotExt())
            .build();
    }

    private com.adx.rtb.domain.slot.model.Slot toEntity(SlotDTO dto) {
        return com.adx.rtb.domain.slot.model.Slot.builder()
            .slotId(dto.getSlotId())
            .appId(dto.getAppId())
            .channelId(dto.getChannelId())
            .slotTypeId(dto.getSlotTypeId())
            .slotName(dto.getSlotName())
            .slotDesc(dto.getSlotDesc())
            .isEnable(dto.getIsEnable())
            .isTest(dto.getIsTest())
            .slotType(dto.getSlotType())
            .sizeId(dto.getSizeId())
            .customizeSize(dto.getCustomizeSize())
            .billingType(dto.getBillingType())
            .settlementType(dto.getSettlementType())
            .lowPrice(dto.getLowPrice())
            .isDp(dto.getIsDp())
            .isDownload(dto.getIsDownload())
            .budget(dto.getBudget())
            .imageUrl(dto.getImageUrl())
            .reason(dto.getReason())
            .onTheOrder(dto.getOnTheOrder())
            .mapSlotId(dto.getMapSlotId())
            .slotExt(dto.getSlotExt())
            .build();
    }
}

