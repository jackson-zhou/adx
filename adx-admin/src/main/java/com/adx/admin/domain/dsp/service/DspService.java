package com.adx.admin.domain.dsp.service;

import com.adx.admin.domain.dsp.dto.DspDTO;
import com.adx.admin.domain.dsp.dto.DspListRequest;
import com.adx.admin.domain.dsp.dto.DspListResponse;
import com.adx.admin.domain.dsp.dto.DspSlotDTO;
import com.adx.admin.domain.dsp.dto.DspSlotListRequest;
import com.adx.admin.domain.dsp.dto.DspSlotListResponse;

import java.util.List;

/**
 * DSP 管理服务
 */
public interface DspService {
    /**
     * 获取 DSP 列表
     */
    DspListResponse list(DspListRequest request);
    
    /**
     * 根据 ID 获取 DSP
     */
    DspDTO getById(Integer dspId);
    
    /**
     * 创建 DSP
     */
    void create(DspDTO dsp);
    
    /**
     * 更新 DSP
     */
    void update(DspDTO dsp);
    
    /**
     * 获取 DSP 广告位列表
     */
    DspSlotListResponse listSlots(DspSlotListRequest request);
    
    /**
     * 根据 ID 获取 DSP 广告位
     */
    DspSlotDTO getSlotById(Integer dspSlotId);
    
    /**
     * 创建 DSP 广告位
     */
    void createSlot(DspSlotDTO slot);
    
    /**
     * 更新 DSP 广告位
     */
    void updateSlot(DspSlotDTO slot);
    
    /**
     * 删除 DSP 广告位
     */
    void deleteSlot(Integer dspSlotId);
    
    /**
     * 更新 DSP 状态
     */
    void updateStatus(Integer dspId, Integer status);
}

