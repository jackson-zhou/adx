package com.adx.admin.domain.creative.service.impl;

import com.adx.admin.domain.creative.dto.CreativeDTO;
import com.adx.admin.domain.creative.dto.CreativeListRequest;
import com.adx.admin.domain.creative.dto.CreativeListResponse;
import com.adx.admin.domain.creative.repository.CreativeRepository;
import com.adx.admin.domain.creative.service.CreativeService;
import com.adx.rtb.domain.creative.model.Creative;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 创意管理服务实现
 */
@Service
public class CreativeServiceImpl implements CreativeService {

    private final CreativeRepository creativeRepository;

    public CreativeServiceImpl(CreativeRepository creativeRepository) {
        this.creativeRepository = creativeRepository;
    }

    @Override
    public CreativeListResponse list(CreativeListRequest request) {
        List<CreativeDTO> items = creativeRepository.findAll(request)
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        
        Long total = creativeRepository.count(request);
        
        return CreativeListResponse.builder()
            .items(items)
            .total(total)
            .page(request.getPage())
            .pageSize(request.getPageSize())
            .build();
    }

    @Override
    public CreativeDTO getById(Integer creativeId) {
        return creativeRepository.findById(creativeId)
            .map(this::toDTO)
            .orElseThrow(() -> new RuntimeException("创意不存在: " + creativeId));
    }

    @Override
    @Transactional
    public void create(CreativeDTO creative) {
        creativeRepository.save(toEntity(creative));
    }

    @Override
    @Transactional
    public void update(CreativeDTO creative) {
        creativeRepository.update(toEntity(creative));
    }

    @Override
    @Transactional
    public void delete(Integer creativeId) {
        creativeRepository.delete(creativeId);
    }

    @Override
    @Transactional
    public void audit(Integer creativeId, Integer status, String reason) {
        Creative creative = creativeRepository.findById(creativeId)
            .orElseThrow(() -> new RuntimeException("创意不存在: " + creativeId));
        creative.setCreativeStatus(status);
        creative.setRefuseReason(reason);
        creativeRepository.update(creative);
    }

    private CreativeDTO toDTO(Creative creative) {
        return CreativeDTO.builder()
            .creativeId(creative.getCreativeId())
            .crid(creative.getCrid())
            .slotId(creative.getSlotId())
            .dspId(creative.getDspId())
            .dspSlotId(creative.getDspSlotId())
            .contentType(creative.getContentType())
            .creativeStatus(creative.getCreativeStatus())
            .cert(creative.getCert())
            .refuseReason(creative.getRefuseReason())
            .deeplink(creative.getDeeplink())
            .landingPage(creative.getLandingPage())
            .appPkg(creative.getAppPkg())
            .imgUrl(creative.getImgUrl())
            .videoUrl(creative.getVideoUrl())
            .videoSize(creative.getVideoSize())
            .duration(creative.getDuration())
            .width(creative.getWidth())
            .height(creative.getHeight())
            .imgSize(creative.getImgSize())
            .title(creative.getTitle())
            .textDesc(creative.getTextDesc())
            .brand(creative.getBrand())
            .videoWidth(creative.getVideoWidth())
            .videoHeight(creative.getVideoHeight())
            .videoType(creative.getVideoType())
            .startTime(creative.getStartTime())
            .endTime(creative.getEndTime())
            .createTime(creative.getCreateTime())
            .lastUpdateTime(creative.getLastUpdateTime())
            .crmd5(creative.getCrmd5())
            .planId(creative.getPlanId())
            .creativeType(creative.getCreativeType())
            .tpid(creative.getTpid())
            .dpAddress(creative.getDpAddress())
            .creativeSet(creative.getCreativeSet())
            .creativeDescribe(creative.getCreativeDescribe())
            .build();
    }

    private Creative toEntity(CreativeDTO dto) {
        return Creative.builder()
            .creativeId(dto.getCreativeId())
            .crid(dto.getCrid())
            .slotId(dto.getSlotId())
            .dspId(dto.getDspId())
            .dspSlotId(dto.getDspSlotId())
            .contentType(dto.getContentType())
            .creativeStatus(dto.getCreativeStatus())
            .cert(dto.getCert())
            .refuseReason(dto.getRefuseReason())
            .deeplink(dto.getDeeplink())
            .landingPage(dto.getLandingPage())
            .appPkg(dto.getAppPkg())
            .imgUrl(dto.getImgUrl())
            .videoUrl(dto.getVideoUrl())
            .videoSize(dto.getVideoSize())
            .duration(dto.getDuration())
            .width(dto.getWidth())
            .height(dto.getHeight())
            .imgSize(dto.getImgSize())
            .title(dto.getTitle())
            .textDesc(dto.getTextDesc())
            .brand(dto.getBrand())
            .videoWidth(dto.getVideoWidth())
            .videoHeight(dto.getVideoHeight())
            .videoType(dto.getVideoType())
            .startTime(dto.getStartTime())
            .endTime(dto.getEndTime())
            .createTime(dto.getCreateTime())
            .lastUpdateTime(dto.getLastUpdateTime())
            .crmd5(dto.getCrmd5())
            .planId(dto.getPlanId())
            .creativeType(dto.getCreativeType())
            .tpid(dto.getTpid())
            .dpAddress(dto.getDpAddress())
            .creativeSet(dto.getCreativeSet())
            .creativeDescribe(dto.getCreativeDescribe())
            .build();
    }
}

