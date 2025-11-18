package com.adx.admin.domain.creative.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 创意列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreativeListResponse {
    private List<CreativeDTO> items;
    private Long total;
    private Integer page;
    private Integer pageSize;
}

