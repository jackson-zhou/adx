package com.dezhong.adx.admin.service.impl.slot;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotBudgetRes;
import com.dezhong.adx.admin.dao.entity.SlotBudget;
import com.dezhong.adx.admin.dao.mapper.SlotBudgetMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotBudgetService;
import com.dezhong.adx.admin.util.BeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/9/29 11:03
 */
@Slf4j
@Service
public class SlotBudgeServiceImpl implements SlotBudgetService {
    @Resource
    private SlotBudgetMapper slotBudgetMapper;


    @Override
    public List<SlotBudgetRes> getSlotBudget(){
        List<SlotBudget> list = slotBudgetMapper.selectList(new LambdaQueryWrapper<SlotBudget>().orderByDesc(SlotBudget::getOnTheOrder));
        return BeanUtil.copyList(list , SlotBudgetRes.class);
    }
}
