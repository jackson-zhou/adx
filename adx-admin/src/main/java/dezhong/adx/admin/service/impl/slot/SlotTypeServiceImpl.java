package com.dezhong.adx.admin.service.impl.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotTypeNameRes;
import com.dezhong.adx.admin.dao.entity.SlotType;
import com.dezhong.adx.admin.dao.mapper.SlotTypeMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotTypeService;
import com.dezhong.adx.admin.util.BeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/9/24 15:09
 */
@Slf4j
@Service
public class SlotTypeServiceImpl implements SlotTypeService{
    @Resource
    private SlotTypeMapper slotTypeMapper;

    @Override
    public List<GetSlotTypeNameRes> getSlotTypeName(){
        List<SlotType> list = slotTypeMapper.selectList(null);
        return BeanUtil.copyList(list , GetSlotTypeNameRes.class);
    }
}
