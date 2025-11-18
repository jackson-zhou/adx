package com.adx.admin.domain.channel.repository;

import com.adx.admin.domain.channel.dto.ChannelListRequest;
import com.adx.admin.domain.channel.dto.ChannelNameResponse;
import com.adx.admin.domain.channel.model.Channel;

import java.util.List;
import java.util.Optional;

/**
 * 渠道仓储接口
 */
public interface ChannelRepository {
    List<Channel> findAll(ChannelListRequest request);
    Long count(ChannelListRequest request);
    Optional<Channel> findById(Integer channelId);
    void save(Channel channel);
    void update(Channel channel);
    void delete(Integer channelId);
    List<ChannelNameResponse.ChannelNameItem> findChannelNames(Integer channelType);
}

