package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.dao.entity.DspLink;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by cjf on 2024/05/11.
 */
@Component
public class DspLinkIndex implements IndexAware<Integer, DspLink> {
    // k-> channelId，v-> 实体
    private static final Map<Integer, DspLink> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }


    @Override
    public DspLink get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, DspLink value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }
}
