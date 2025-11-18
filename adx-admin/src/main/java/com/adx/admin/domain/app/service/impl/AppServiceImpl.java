package com.adx.admin.domain.app.service.impl;

import com.adx.admin.domain.app.dto.AppDTO;
import com.adx.admin.domain.app.dto.AppListRequest;
import com.adx.admin.domain.app.dto.AppListResponse;
import com.adx.admin.domain.app.dto.AppNameResponse;
import com.adx.admin.domain.app.model.App;
import com.adx.admin.domain.app.repository.AppRepository;
import com.adx.admin.domain.app.service.AppService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 应用服务实现
 */
@Service
public class AppServiceImpl implements AppService {

    private final AppRepository appRepository;

    public AppServiceImpl(AppRepository appRepository) {
        this.appRepository = appRepository;
    }

    @Override
    public AppListResponse list(AppListRequest request) {
        List<App> apps = appRepository.findAll(request);
        Long total = appRepository.count(request);

        List<AppDTO> items = apps.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return AppListResponse.builder()
                .items(items)
                .total(total)
                .page(request.getPage())
                .pageSize(request.getPageSize())
                .build();
    }

    @Override
    public AppDTO getById(Integer appId) {
        return appRepository.findById(appId)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("应用不存在: " + appId));
    }

    @Override
    @Transactional
    public void create(AppDTO appDTO) {
        App app = toEntity(appDTO);
        if (app.getIsEnable() == null) {
            app.setIsEnable(2); // 默认未审核
        }
        appRepository.save(app);
    }

    @Override
    @Transactional
    public void update(AppDTO appDTO) {
        App app = toEntity(appDTO);
        appRepository.update(app);
    }

    @Override
    @Transactional
    public void delete(Integer appId) {
        appRepository.delete(appId);
    }

    @Override
    @Transactional
    public void updateStatus(Integer appId, Integer status, String auditDesc) {
        App app = appRepository.findById(appId)
                .orElseThrow(() -> new RuntimeException("应用不存在: " + appId));
        app.setIsEnable(status);
        if (auditDesc != null) {
            app.setAuditDesc(auditDesc);
        }
        appRepository.update(app);
    }

    @Override
    public AppNameResponse getAppNames(Integer channelId) {
        List<AppNameResponse.AppNameItem> items = appRepository.findAppNames(channelId);
        return AppNameResponse.builder()
                .items(items)
                .build();
    }

    private AppDTO toDTO(App app) {
        return AppDTO.builder()
                .appId(app.getAppId())
                .channelId(app.getChannelId())
                .appType(app.getAppType())
                .appUrl(app.getAppUrl())
                .appName(app.getAppName())
                .appBundle(app.getAppBundle())
                .appDesc(app.getAppDesc())
                .cat(app.getCat())
                .secondCat(app.getSecondCat())
                .isEnable(app.getIsEnable())
                .appDau(app.getAppDau())
                .auditDesc(app.getAuditDesc())
                .onTheOrder(app.getOnTheOrder())
                .createTime(app.getCreateTime())
                .updateTime(app.getUpdateTime())
                .build();
    }

    private App toEntity(AppDTO dto) {
        return App.builder()
                .appId(dto.getAppId())
                .channelId(dto.getChannelId())
                .appType(dto.getAppType())
                .appUrl(dto.getAppUrl())
                .appName(dto.getAppName())
                .appBundle(dto.getAppBundle())
                .appDesc(dto.getAppDesc())
                .cat(dto.getCat())
                .secondCat(dto.getSecondCat())
                .isEnable(dto.getIsEnable())
                .appDau(dto.getAppDau())
                .auditDesc(dto.getAuditDesc())
                .onTheOrder(dto.getOnTheOrder())
                .createTime(dto.getCreateTime())
                .updateTime(dto.getUpdateTime())
                .build();
    }
}

