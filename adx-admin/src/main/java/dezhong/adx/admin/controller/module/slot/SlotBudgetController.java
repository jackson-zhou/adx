package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.req.slot.SlotBudgetRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotSizeRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotBudgetService;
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
 * Created by Szl on 2021/9/29 11:05
 */
@Slf4j
@RestController
@RequestMapping("slotBudget")
@Api(value = "预算类型", tags = "预算类型")
public class SlotBudgetController {

    @Resource
    private SlotBudgetService slotBudgetService;

    @GetMapping(value = "/getSlotBudget")
    @ApiOperation(value = "获取预算类型", httpMethod = "GET")
    public R<List<SlotBudgetRes>> getSlotBudget(){
        return R.ok(slotBudgetService.getSlotBudget());
    }
}
