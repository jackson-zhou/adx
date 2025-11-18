package com.adx.admin.domain.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 路由响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouterResponse {
    /** 路由名字 */
    private String name;
    /** 路由地址 */
    private String path;
    /** 是否隐藏路由 */
    private Boolean hidden;
    /** 重定向地址 */
    private String redirect;
    /** 组件地址 */
    private String component;
    /** 是否总是显示 */
    private Boolean alwaysShow;
    /** 元数据 */
    private Meta meta;
    /** 子路由 */
    private List<RouterResponse> children;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Meta {
        /** 菜单名称 */
        private String title;
        /** 菜单图标 */
        private String icon;
        /** 是否缓存 */
        private Boolean noCache;
    }
}

