package com.adx.admin.domain.channel.service.impl;

import com.adx.admin.domain.channel.dto.ChannelDTO;
import com.adx.admin.domain.channel.dto.ChannelListRequest;
import com.adx.admin.domain.channel.dto.ChannelListResponse;
import com.adx.admin.domain.channel.dto.ChannelNameResponse;
import com.adx.admin.domain.channel.model.Channel;
import com.adx.admin.domain.channel.repository.ChannelRepository;
import com.adx.admin.domain.channel.service.ChannelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 渠道服务实现
 */
@Service
public class ChannelServiceImpl implements ChannelService {

    private final ChannelRepository channelRepository;

    public ChannelServiceImpl(ChannelRepository channelRepository) {
        this.channelRepository = channelRepository;
    }

    @Override
    public ChannelListResponse list(ChannelListRequest request) {
        List<Channel> channels = channelRepository.findAll(request);
        Long total = channelRepository.count(request);

        List<ChannelDTO> items = channels.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return ChannelListResponse.builder()
                .items(items)
                .total(total)
                .page(request.getPage())
                .pageSize(request.getPageSize())
                .build();
    }

    @Override
    public ChannelDTO getById(Integer channelId) {
        return channelRepository.findById(channelId)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("渠道不存在: " + channelId));
    }

    @Override
    @Transactional
    public void create(ChannelDTO channelDTO) {
        // TODO: 需要同时创建用户账号
        Channel channel = toEntity(channelDTO);
        channelRepository.save(channel);
    }

    @Override
    @Transactional
    public void update(ChannelDTO channelDTO) {
        Channel channel = toEntity(channelDTO);
        channelRepository.update(channel);
    }

    @Override
    @Transactional
    public void delete(Integer channelId) {
        channelRepository.delete(channelId);
    }

    @Override
    public ChannelNameResponse getChannelNames(Integer channelType) {
        List<ChannelNameResponse.ChannelNameItem> items = channelRepository.findChannelNames(channelType);
        return ChannelNameResponse.builder()
                .items(items)
                .build();
    }

    private ChannelDTO toDTO(Channel channel) {
        return ChannelDTO.builder()
                .channelId(channel.getChannelId())
                .accountId(channel.getAccountId())
                .ekey(channel.getEkey())
                .uri(channel.getUri())
                .macroParams(channel.getMacroParams())
                .channelName(channel.getChannelName())
                .accountNature(channel.getAccountNature())
                .companyName(channel.getCompanyName())
                .contactName(channel.getContactName())
                .contactPhone(channel.getContactPhone())
                .channelType(channel.getChannelType())
                .imageUrl(channel.getImageUrl())
                .taxPoint(channel.getTaxPoint())
                .onTheOrder(channel.getOnTheOrder())
                .bankName(channel.getBankName())
                .bank(channel.getBank())
                .bankAccount(channel.getBankAccount())
                .subjectId(channel.getSubjectId())
                .channelSubject(channel.getChannelSubject())
                .build();
    }

    private Channel toEntity(ChannelDTO dto) {
        return Channel.builder()
                .channelId(dto.getChannelId())
                .accountId(dto.getAccountId())
                .ekey(dto.getEkey())
                .uri(dto.getUri())
                .macroParams(dto.getMacroParams())
                .channelName(dto.getChannelName())
                .accountNature(dto.getAccountNature())
                .companyName(dto.getCompanyName())
                .contactName(dto.getContactName())
                .contactPhone(dto.getContactPhone())
                .channelType(dto.getChannelType())
                .imageUrl(dto.getImageUrl())
                .taxPoint(dto.getTaxPoint())
                .onTheOrder(dto.getOnTheOrder())
                .bankName(dto.getBankName())
                .bank(dto.getBank())
                .bankAccount(dto.getBankAccount())
                .subjectId(dto.getSubjectId())
                .channelSubject(dto.getChannelSubject())
                .build();
    }
}

