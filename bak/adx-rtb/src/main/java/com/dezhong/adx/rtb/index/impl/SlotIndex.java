package com.dezhong.adx.rtb.index.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 广告位流量配置索引
 *
 * @author by cjf on 2021/04/05.
 */
@Component
public class SlotIndex implements IndexAware<String, Slot> {
    // k-> slotId_dspSlotId，v-> 实体
    private static final Map<String, Slot> objectMap;
    private static final Map<Integer, Integer> channelIdMap;
    private static final Map<Integer, Set<Slot>> dspSlotIdMap;

    static {
        objectMap = new ConcurrentHashMap<>();
        channelIdMap = new ConcurrentHashMap<>();
        dspSlotIdMap = new ConcurrentHashMap<>();
    }

    @Override
    public Slot get(String key) {
        return objectMap.get(key);
    }

    @Override
    public void add(String key, Slot value) {
        objectMap.put(key, value);
        channelIdMap.put(value.getSlotId(), value.getChannelId());
        Set<Slot> slots = dspSlotIdMap.get(value.getSlotId());
        if (CollectionUtil.isEmpty(slots)) {
            slots = new HashSet<>();
        }
        slots.add(value);
        dspSlotIdMap.put(value.getSlotId(), slots);
    }

    @Override
    public void clear() {
        objectMap.clear();
        channelIdMap.clear();
        dspSlotIdMap.clear();
    }

    public Map<String, Slot> getAll() {
        return objectMap;
    }

    public Set<Slot> getSlotListBySlotId(Integer slotId) {
        if (slotId != null && slotId == 0) {
            return null;
        }
        return dspSlotIdMap.getOrDefault(slotId, null);
    }

    public Integer getChannelBySlotId(Integer slotId) {
        return channelIdMap.get(slotId);
    }
}
