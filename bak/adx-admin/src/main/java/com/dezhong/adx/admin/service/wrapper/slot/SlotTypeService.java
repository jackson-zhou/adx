package com.dezhong.adx.admin.service.wrapper.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotTypeNameRes;

import java.util.List;

/**
 * 查询广告类型名称
 * Created by Szl on 2021/9/24 14:57
 */

public interface SlotTypeService{
    List<GetSlotTypeNameRes> getSlotTypeName();
}
