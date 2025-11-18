package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.dao.entity.ChannelMonitor;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by cjf on 2024/06/10.
 */
@Component
public class ChannelMonitorIndex implements IndexAware<Integer, ChannelMonitor> {
    // k-> channelId，v-> 实体
    private static final Map<Integer, ChannelMonitor> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }


    @Override
    public ChannelMonitor get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, ChannelMonitor value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }
}
