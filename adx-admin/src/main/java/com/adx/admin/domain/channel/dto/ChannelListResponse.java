package com.adx.admin.domain.channel.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 渠道列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChannelListResponse {
    private List<ChannelDTO> items;
    private Long total;
    private Integer page;
    private Integer pageSize;
}

