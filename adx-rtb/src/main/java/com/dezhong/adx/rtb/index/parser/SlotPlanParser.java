package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.index.SlotPlanCreative;
import com.dezhong.adx.rtb.dao.mapper.SlotPlanMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.CreativeIndex;
import com.dezhong.adx.rtb.index.impl.SlotPlanIndex;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/11/30.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class SlotPlanParser extends Parser {

    @Resource
    private SlotPlanMapper slotPlanMapper;
    @Resource
    private SlotPlanIndex slotPlanIndex;
    @Resource
    private CreativeIndex creativeIndex;

    @Override
    public void initParser() {
        log.info("initSlotPlan start");
        List<SlotPlanCreative> slotPlanList = slotPlanMapper.selectAllSlotPlan();
        slotPlanIndex.clear();
        creativeIndex.clear();
        if (CollectionUtil.isNotEmpty(slotPlanList)) {
            slotPlanList.forEach(planCreative -> {
                // 判断日量级到了么，如果到了剔除数据
                // 解析投放时段
                // 是否均匀投放,计算对应的日量级
                if (CollectionUtil.isNotEmpty(planCreative.getCreativeList())) {
                    planCreative.getCreativeList().forEach(item -> creativeIndex.add(item.getDspSlotId(), item));
                }
            });
        }
        log.info("initSlotPlan end");
    }
}


