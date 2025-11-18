package com.adx.admin.domain.app.repository;

import com.adx.admin.domain.app.dto.AppListRequest;
import com.adx.admin.domain.app.dto.AppNameResponse;
import com.adx.admin.domain.app.model.App;

import java.util.List;
import java.util.Optional;

/**
 * 应用仓储接口
 */
public interface AppRepository {
    List<App> findAll(AppListRequest request);
    Long count(AppListRequest request);
    Optional<App> findById(Integer appId);
    void save(App app);
    void update(App app);
    void delete(Integer appId);
    List<AppNameResponse.AppNameItem> findAppNames(Integer channelId);
}

