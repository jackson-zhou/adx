package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetPlanNameIdRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotPlanService;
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
 * Created by Szl on 2021/11/1 15:42
 */
@Slf4j
@RestController
@RequestMapping("slot")
@Api(value = "获取广告计划", tags = "获取广告计划")
public class SlotPlanTextController {
    @Resource
    private SlotPlanService slotPlanService;

    @GetMapping(value = "/get/name/id")
    @ApiOperation(value = "获取广告计划名称编号" , httpMethod = "GET")
    public R<List<GetPlanNameIdRes>> getPlanNameId(){
        return R.ok(slotPlanService.getPlanNameId());
    }
}
