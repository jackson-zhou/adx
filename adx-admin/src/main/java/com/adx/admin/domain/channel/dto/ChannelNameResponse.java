package com.adx.admin.domain.channel.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 渠道名称列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChannelNameResponse {
    private List<ChannelNameItem> items;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChannelNameItem {
        private Integer channelId;
        private String channelName;
        private Integer channelType;
    }
}

