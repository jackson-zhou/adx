package com.dezhong.adx.admin.controller.module.slot;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneSlotPlanRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotPlanListRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotPlanService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * 广告计划表(SlotPlan)表控制层
 *
 * @author Szl
 * @since 2021-10-28 19:27:24
 */
@Slf4j
@RestController
@RequestMapping("slot")
@Api(value = "广告计划", tags = "广告计划")
public class SlotPlanController {
    /**
     * 服务对象
     */
    @Resource
    private SlotPlanService slotPlanService;

    @PostMapping(value = "/add/slot/plan")
    @ApiOperation(value = "新建广告计划" , httpMethod = "POST")
    public R<Object> addSlotPlan(@RequestBody AddSlotPlanReq req){
        slotPlanService.addSlotPlan(req);
        return R.ok();
    }

    @GetMapping(value = "/slot/plan/list")
    @ApiOperation(value = "获取广告计划列表" , httpMethod = "GET")
    public R<Page<GetSlotPlanListRes>> getSlotPlanList(GetSlotPlanListReq req){
        return R.ok(slotPlanService.getSlotPlanList(req));
    }

    @GetMapping("/plan/list/xlsx")
    @ApiOperation(value = "下载广告计划报表", httpMethod = "GET")
    public void downSlotPlanList(DownSlotPlanListReq req, HttpServletResponse response){
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        // 设置输出格式头信息
        response.setContentType("application/xlsx");
        response.addHeader("Content-Disposition", "attachment; filename=" +new String("广告计划报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)+ ".xlsx");
        slotPlanService.downSlotPlanList(req , response);
    }

    @GetMapping(value = "/one/slot/plan")
    @ApiOperation(value = "获取单条广告计划信息" , httpMethod = "GET")
    public R<GetOneSlotPlanRes> getOneSlotPlan(GetOneSlotPlanReq req){
        return R.ok(slotPlanService.getOneSlotPlan(req));
    }

    @PutMapping(value = "/update/slot/plan")
    @ApiOperation(value = "根据编号修改广告计划" , httpMethod = "PUT")
    public R<Object> updateOneSlotPlan(@RequestBody UpdateSlotPlanReq req){
        slotPlanService.updateOneSlotPlan(req);
        return R.ok();
    }

    @PutMapping(value = "/update/plan/state")
    @ApiOperation(value = "根据编号修改广告状态" , httpMethod = "PUT")
    public R<Object> updatePlanState(@RequestBody UpdatePlanStateReq req){
        slotPlanService.updatePlanState(req);
        return R.ok();
    }

}

