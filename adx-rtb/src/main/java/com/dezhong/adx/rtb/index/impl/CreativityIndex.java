package com.dezhong.adx.rtb.index.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.dao.entity.AdCreativity;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Szl
 * @date 2022/6/13 18:35
 */

@Component
public class CreativityIndex implements IndexAware<String, AdCreativity> {
    // k-> taskId_dspSlotId，v-> 实体
    private static final Map<String, List<AdCreativity>> objectMap;
    // k-> dspSlotId，v-> 实体
    private static final Map<Integer, List<AdCreativity>> creatives;

    static {
        objectMap = new ConcurrentHashMap<>();
        creatives = new ConcurrentHashMap<>();
    }

    @Override
    public AdCreativity get(String key) {
        return null;
    }

    @Override
    public void add(String key, AdCreativity value) {
        List<AdCreativity> objectMapData = objectMap.get(key);
        if (CollectionUtil.isEmpty(objectMapData)){
            objectMapData = new ArrayList<>();
        }
        objectMapData.add(value);
        objectMap.put(key, objectMapData);

        List<AdCreativity> creativesData = creatives.get(value.getDspSlotId());
        if (CollectionUtil.isEmpty(creativesData)){
            creativesData = new ArrayList<>();
        }
        creativesData.add(value);
        creatives.put(value.getDspSlotId(), creativesData);
    }

    @Override
    public void clear() {
        objectMap.clear();
        creatives.clear();
    }


    public List<AdCreativity> getAdCreativityList(String key){
        return objectMap.getOrDefault(key, null);
    }

    public List<AdCreativity> getCreativesList(Integer key){
        return creatives.getOrDefault(key, null);
    }
}
