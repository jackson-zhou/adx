package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by wenfang.shen on 2022/12/5
 */
@Component
public class DauConfigIndex  implements IndexAware<Integer, DspDauConfig> {

    // k-> dspId，v-> 实体
    private static final Map<Integer, DspDauConfig> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }


    @Override
    public DspDauConfig get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, DspDauConfig value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }

    public Map<Integer, DspDauConfig> getAll() {
        return objectMap;
    }
}
