package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.rtb.dao.entity.ChannelMonitor;
import com.dezhong.adx.rtb.dao.mapper.ChannelMonitorMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.ChannelMonitorIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2024/06/10.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class ChannelMonitorParser extends Parser {
    @Resource
    private ChannelMonitorIndex channelMonitorIndex;
    @Resource
    private ChannelMonitorMapper channelMonitorMapper;

    @Override
    public void initParser() {
        log.info("initChannelMonitor start");
        channelMonitorIndex.clear();
        List<ChannelMonitor> channelMonitorList = channelMonitorMapper
                .selectList(new LambdaQueryWrapper<ChannelMonitor>().eq(ChannelMonitor::getIsDelete, 0));
        if (CollectionUtil.isNotEmpty(channelMonitorList)) {
            channelMonitorList.forEach(monitor -> channelMonitorIndex.add(monitor.getMonitorId(), monitor));
        }
        log.info("initChannelMonitor end");
    }
}
