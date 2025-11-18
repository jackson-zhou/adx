package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.dao.entity.UserChannel;
import com.dezhong.adx.rtb.dao.mapper.UserChannelMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.ChannelIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/08/18.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class ChannelParser extends Parser {

    @Resource
    private ChannelIndex channelIndex;
    @Resource
    private UserChannelMapper userChannelMapper;


    @Override
    public void initParser() {
        log.info("initChannel start");
        channelIndex.clear();
        List<UserChannel> channels = userChannelMapper.selectList(null);
        if (CollectionUtil.isNotEmpty(channels)) {
            channels.forEach(channel -> channelIndex.add(channel.getChannelId(), channel));
        }
        log.info("initChannel end");
    }
}
