package com.adx.admin.domain.channel.dto;

import lombok.Data;

/**
 * 渠道列表请求
 */
@Data
public class ChannelListRequest {
    private Integer page = 1;
    private Integer pageSize = 20;
    private Integer channelType;
    private Integer isEnable;
    private String searchKey;
}

