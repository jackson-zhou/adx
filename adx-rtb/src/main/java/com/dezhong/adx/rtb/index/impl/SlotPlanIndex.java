package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.bean.index.SlotPlanCreative;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 计划索引
 * @author by cjf on 2021/08/18.
 */
@Component
public class SlotPlanIndex implements IndexAware<Integer, SlotPlanCreative> {

    // k-> plan，v-> 实体
    private static final Map<Integer, SlotPlanCreative> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }


    @Override
    public SlotPlanCreative get(Integer key) {
        return objectMap.get(key);
    }

    @Override
    public void add(Integer key, SlotPlanCreative value) {
        objectMap.put(key, value);
    }

    @Override
    public void clear() {
        objectMap.clear();
    }
}
