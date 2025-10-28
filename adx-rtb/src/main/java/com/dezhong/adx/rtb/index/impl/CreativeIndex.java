package com.dezhong.adx.rtb.index.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.dao.entity.Creative;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 创意索引
 *
 * @author by cjf on 2021/08/18.
 */
@Component
public class CreativeIndex implements IndexAware<Integer, Creative> {

    // k-> dsp_slot_id，v-> 实体
    private static final Map<Integer, List<Creative>> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }


    @Override
    public Creative get(Integer dspSlotId) {
        return null;
    }

    @Override
    public void add(Integer creativeId, Creative value) {
        List<Creative> data = objectMap.get(creativeId);
        if (CollectionUtil.isEmpty(data)) {
            data = new ArrayList<>();
        }
        data.add(value);
        objectMap.put(creativeId, data);
    }

    @Override
    public void clear() {

    }

    public List<Creative> getList(Integer dspSlotId) {
        return objectMap.getOrDefault(dspSlotId, null);
    }
}
