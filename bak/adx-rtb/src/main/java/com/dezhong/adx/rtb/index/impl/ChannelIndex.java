package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.dao.entity.UserChannel;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by cjf on 2021/08/18.
 */
@Component
public class ChannelIndex implements IndexAware<Integer, UserChannel> {

    // k-> channelId，v-> 实体
    private static final Map<Integer, UserChannel> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }


    @Override
    public UserChannel get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, UserChannel value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }
}
