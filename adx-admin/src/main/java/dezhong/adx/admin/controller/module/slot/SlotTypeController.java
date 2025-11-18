package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotTypeNameRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotTypeService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/9/24 14:55
 */
@Slf4j
@RestController
@RequestMapping("slot")
@Api(value = "查询广告位类型", tags = "查询广告位类型")
public class SlotTypeController {
    @Resource
    private SlotTypeService slotTypeService;

    @GetMapping(value = "/getTypeName")
    @ApiOperation(value = "获取广告类型名称", httpMethod = "GET")
    public R<List<GetSlotTypeNameRes>>  getTypeName(){
        return R.ok(slotTypeService.getSlotTypeName());
    }
}
