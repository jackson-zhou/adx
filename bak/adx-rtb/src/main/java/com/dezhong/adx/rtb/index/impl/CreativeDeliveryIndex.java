package com.dezhong.adx.rtb.index.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.index.CreativeDelivery;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by cjf on 2021/10/16.
 */
@Component
public class CreativeDeliveryIndex implements IndexAware<String, CreativeDelivery> {

    /**
     * key: slotId_dspSlotId_素材md5值
     */
    private static final Map<String, CreativeDelivery> objectMap;
    private static final Map<Integer,List<CreativeDelivery>> creatives;


    static {
        objectMap = new ConcurrentHashMap<>();
        creatives = new ConcurrentHashMap<>();
    }

    @Override
    public CreativeDelivery get(String key) {
        return objectMap.get(key);
    }

    @Override
    public void add(String key, CreativeDelivery value) {
        objectMap.put(key, value);

        List<CreativeDelivery> data = creatives.get(value.getDspSlotId());
        if (CollectionUtil.isEmpty(data)) {
            data = new ArrayList<>();
        }
        data.add(value);
        creatives.put(value.getDspSlotId(), data);
    }

    @Override
    public void clear() {
        objectMap.clear();
        creatives.clear();
    }

    public List<CreativeDelivery> getList(Integer dspSlotId) {
        return creatives.getOrDefault(dspSlotId, null);
    }
}
