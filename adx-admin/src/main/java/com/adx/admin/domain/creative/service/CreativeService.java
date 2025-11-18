package com.adx.admin.domain.creative.service;

import com.adx.admin.domain.creative.dto.CreativeDTO;
import com.adx.admin.domain.creative.dto.CreativeListRequest;
import com.adx.admin.domain.creative.dto.CreativeListResponse;

import java.util.List;

/**
 * 创意管理服务
 */
public interface CreativeService {
    /**
     * 获取创意列表
     */
    CreativeListResponse list(CreativeListRequest request);
    
    /**
     * 根据 ID 获取创意
     */
    CreativeDTO getById(Integer creativeId);
    
    /**
     * 创建创意
     */
    void create(CreativeDTO creative);
    
    /**
     * 更新创意
     */
    void update(CreativeDTO creative);
    
    /**
     * 删除创意
     */
    void delete(Integer creativeId);
    
    /**
     * 审核创意
     */
    void audit(Integer creativeId, Integer status, String reason);
}

