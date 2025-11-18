package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotTypeNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotSizeRes;
import com.dezhong.adx.admin.dao.mapper.SlotSizeMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotSizeService;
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
 * Created by Szl on 2021/9/29 10:17
 */
@Slf4j
@RestController
@RequestMapping("slotSize")
@Api(value = "广告尺寸大小", tags = "广告尺寸大小")
public class SlotSizeController {
    @Resource
    private SlotSizeService slotSizeService;

    @GetMapping(value = "/getSlotSize")
    @ApiOperation(value = "获取广告尺寸大小", httpMethod = "GET")
    public R<List<SlotSizeRes>> getSlotSize(){
        return R.ok(slotSizeService.getSlotSize());
    }
}
