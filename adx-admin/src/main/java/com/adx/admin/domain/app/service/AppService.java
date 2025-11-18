package com.adx.admin.domain.app.service;

import com.adx.admin.domain.app.dto.AppDTO;
import com.adx.admin.domain.app.dto.AppListRequest;
import com.adx.admin.domain.app.dto.AppListResponse;
import com.adx.admin.domain.app.dto.AppNameResponse;

/**
 * 应用服务接口
 */
public interface AppService {
    AppListResponse list(AppListRequest request);
    AppDTO getById(Integer appId);
    void create(AppDTO app);
    void update(AppDTO app);
    void delete(Integer appId);
    void updateStatus(Integer appId, Integer status, String auditDesc);
    AppNameResponse getAppNames(Integer channelId);
}

