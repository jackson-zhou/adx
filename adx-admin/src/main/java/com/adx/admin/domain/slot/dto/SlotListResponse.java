package com.adx.admin.domain.slot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 广告位列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlotListResponse {
    private List<SlotDTO> items;
    private Long total;
    private Integer page;
    private Integer pageSize;
}

