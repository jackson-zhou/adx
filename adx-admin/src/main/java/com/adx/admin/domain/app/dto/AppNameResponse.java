package com.adx.admin.domain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 应用名称列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppNameResponse {
    private List<AppNameItem> items;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AppNameItem {
        private Integer appId;
        private String appName;
    }
}

