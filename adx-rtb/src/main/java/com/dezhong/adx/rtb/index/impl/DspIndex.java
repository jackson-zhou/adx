package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.dao.entity.UserDsp;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by cjf on 2021/08/18.
 */
@Component
public class DspIndex implements IndexAware<Integer, UserDsp> {

    // k-> dspId，v-> 实体
    private static final Map<Integer, UserDsp> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }

    @Override
    public UserDsp get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, UserDsp value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }
}
