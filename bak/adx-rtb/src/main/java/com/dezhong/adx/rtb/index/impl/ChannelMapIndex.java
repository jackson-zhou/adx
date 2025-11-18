package com.dezhong.adx.rtb.index.impl;

import com.dezhong.adx.rtb.dao.entity.WebSlotInfo;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author zby  2022/6/7 11:12
 */
@Component
public class ChannelMapIndex implements IndexAware<String, Integer> {

    private static final Map<String, Integer> objectMap;
    private static final Map<Integer, String> slotExtMap;

    static {
        objectMap = new ConcurrentHashMap<>();
        slotExtMap = new ConcurrentHashMap<>();
    }


    @Override
    public Integer get(String key) {
        return objectMap.get(key);
    }

    @Override
    public void add(String key, Integer value) {
        objectMap.put(key, value);
    }

    public void addSlotInfoExt(WebSlotInfo slotInfo) {
        if(StringUtils.hasText(slotInfo.getSlotExt())){
            slotExtMap.put(slotInfo.getSlotId(), slotInfo.getSlotExt());
        }
    }

    public String getSlotInfoExt(Integer slotId) {
        return slotExtMap.get(slotId);
    }

    @Override
    public void clear() {
        objectMap.clear();
        slotExtMap.clear();
    }


    public Map<String, Integer> getAll() {
        return objectMap;
    }
}
