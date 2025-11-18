package com.adx.rtb.domain.slot.index.impl;

import com.adx.rtb.domain.slot.index.IndexAware;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 广告位索引
 * 迁移自旧代码的 SlotIndex
 */
@Component
public class SlotIndex implements IndexAware<String, BiddingSlot> {
    // k-> slotId_dspSlotId，v-> 实体
    private static final Map<String, BiddingSlot> objectMap;
    private static final Map<Integer, Integer> channelIdMap;
    private static final Map<Integer, Set<BiddingSlot>> slotIdMap;

    static {
        objectMap = new ConcurrentHashMap<>();
        channelIdMap = new ConcurrentHashMap<>();
        slotIdMap = new ConcurrentHashMap<>();
    }

    @Override
    public BiddingSlot get(String key) {
        return objectMap.get(key);
    }

    @Override
    public void add(String key, BiddingSlot value) {
        objectMap.put(key, value);
        channelIdMap.put(value.getSlotId(), value.getChannelId());
        Set<BiddingSlot> slots = slotIdMap.get(value.getSlotId());
        if (slots == null) {
            slots = new HashSet<>();
        }
        slots.add(value);
        slotIdMap.put(value.getSlotId(), slots);
    }

    @Override
    public void clear() {
        objectMap.clear();
        channelIdMap.clear();
        slotIdMap.clear();
    }

    public Map<String, BiddingSlot> getAll() {
        return objectMap;
    }

    /**
     * 根据 slotId 获取 Slot 列表
     */
    public Set<BiddingSlot> getSlotListBySlotId(Integer slotId) {
        if (slotId == null || slotId == 0) {
            return null;
        }
        return slotIdMap.get(slotId);
    }

    /**
     * 根据 slotId 获取 channelId
     */
    public Integer getChannelBySlotId(Integer slotId) {
        return channelIdMap.get(slotId);
    }
}

