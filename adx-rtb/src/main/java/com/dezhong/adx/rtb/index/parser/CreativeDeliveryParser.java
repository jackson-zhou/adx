package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.index.CreativeDelivery;
import com.dezhong.adx.rtb.dao.mapper.CreativeMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.CreativeDeliveryIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/10/16.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class CreativeDeliveryParser extends Parser {

    @Resource
    private CreativeDeliveryIndex creativeDeliveryIndex;
    @Resource
    private CreativeMapper creativeMapper;


    @Override
    public void initParser() {
        log.info("initCreativeDelivery start");
        creativeDeliveryIndex.clear();
        List<CreativeDelivery> creativeDeliveries = creativeMapper.selectCreativeDelivery();
        if (CollectionUtil.isNotEmpty(creativeDeliveries)) {
            creativeDeliveries.forEach(item -> {
                String key = item.getSlotId() + "_" + item.getDspSlotId() + "_" + item.getCrmd5();
                creativeDeliveryIndex.add(key, item);
            });
        }
        log.info("initCreativeDelivery end");
    }
}
