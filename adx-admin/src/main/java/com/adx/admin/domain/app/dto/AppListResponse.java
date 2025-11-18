package com.adx.admin.domain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 应用列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppListResponse {
    private List<AppDTO> items;
    private Long total;
    private Integer page;
    private Integer pageSize;
}

