package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.bean.SlotDspRule;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * DSP广告位信息
 *
 * @author by cjf on 2021/04/05.
 */
@Component
public class SlotDspIndex implements IndexAware<Integer, SlotDspRule> {
    // k->dspSlotId，v-> 实体
    private static final Map<Integer, SlotDspRule> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }

    @Override
    public SlotDspRule get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, SlotDspRule value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }

    public  Map<Integer, SlotDspRule> getAll() {
        return objectMap;
    }

}
