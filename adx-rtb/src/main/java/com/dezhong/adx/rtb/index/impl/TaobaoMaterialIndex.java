package com.dezhong.adx.rtb.index.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.dao.entity.TaobaoMaterial;
import com.dezhong.adx.rtb.index.IndexAware;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author by cjf on 2021/08/24.
 */
@Component
public class TaobaoMaterialIndex implements IndexAware<String, TaobaoMaterial> {
    // k-> taskId_dspSlotId，v-> 实体
    private static final Map<String, List<TaobaoMaterial>> objectMap;

    static {
        objectMap = new ConcurrentHashMap<>();
    }

    @Override
    public TaobaoMaterial get(String key) {
        return null;
    }

    @Override
    public void add(String key, TaobaoMaterial value) {
        List<TaobaoMaterial> data = objectMap.get(key);
        if (CollectionUtil.isEmpty(data)) {
            data = new ArrayList<>();
        }
        data.add(value);
        objectMap.put(key, data);
    }

    @Override
    public void clear() {

    }

    public List<TaobaoMaterial> getList(String key) {
        return objectMap.getOrDefault(key, null);
    }

}
