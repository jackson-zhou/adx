package com.dezhong.adx.admin.service.impl.slot;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotTypeNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotSizeRes;
import com.dezhong.adx.admin.dao.entity.SlotSize;
import com.dezhong.adx.admin.dao.mapper.SlotSizeMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotSizeService;
import com.dezhong.adx.admin.util.BeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/9/29 10:42
 */
@Slf4j
@Service
public class SlotSizeServiceImpl implements SlotSizeService {
    @Resource
    private SlotSizeMapper slotSizeMapper;

    @Override
    public List<SlotSizeRes> getSlotSize(){
        List<SlotSize> list = slotSizeMapper.selectList(new LambdaUpdateWrapper<SlotSize>().orderByDesc(SlotSize::getOnTheOrder));
        return BeanUtil.copyList(list , SlotSizeRes.class);
    }
}
