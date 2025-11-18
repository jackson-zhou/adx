package com.adx.admin.domain.channel.service;

import com.adx.admin.domain.channel.dto.ChannelDTO;
import com.adx.admin.domain.channel.dto.ChannelListRequest;
import com.adx.admin.domain.channel.dto.ChannelListResponse;
import com.adx.admin.domain.channel.dto.ChannelNameResponse;

/**
 * 渠道服务接口
 */
public interface ChannelService {
    ChannelListResponse list(ChannelListRequest request);
    ChannelDTO getById(Integer channelId);
    void create(ChannelDTO channel);
    void update(ChannelDTO channel);
    void delete(Integer channelId);
    ChannelNameResponse getChannelNames(Integer channelType);
}

