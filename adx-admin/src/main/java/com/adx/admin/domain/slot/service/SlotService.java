package com.adx.admin.domain.slot.service;

import com.adx.admin.domain.slot.dto.SlotDTO;
import com.adx.admin.domain.slot.dto.SlotListRequest;
import com.adx.admin.domain.slot.dto.SlotListResponse;

import java.util.List;

/**
 * 广告位管理服务
 */
public interface SlotService {
    /**
     * 获取广告位列表
     */
    SlotListResponse list(SlotListRequest request);
    
    /**
     * 根据 ID 获取广告位
     */
    SlotDTO getById(Integer slotId);
    
    /**
     * 创建广告位
     */
    void create(SlotDTO slot);
    
    /**
     * 更新广告位
     */
    void update(SlotDTO slot);
    
    /**
     * 删除广告位
     */
    void delete(Integer slotId);
    
    /**
     * 获取广告位名称列表（用于下拉选择）
     */
    List<SlotDTO> getSlotNames(Integer channelId);
}

