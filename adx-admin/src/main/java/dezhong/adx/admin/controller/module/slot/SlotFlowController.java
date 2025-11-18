package com.dezhong.adx.admin.controller.module.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.AddSlotFlowReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetSlotFlowListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotFlowListRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

/**
 * @author by cjf on 2021/08/03.
 */
@RestController
@RequestMapping("slot/flow")
@Api(value = "广告位流量管理", tags = "广告位流量管理")
public class SlotFlowController {

    @Resource
    private SlotFlowService slotFlowService;

    @PostMapping(value = "/")
    @ApiOperation(value = "添加广告位流量配置", httpMethod = "POST")
    public R<Object> addSlotFlow(@RequestBody AddSlotFlowReq req) {
        slotFlowService.addSlotFlow(req);
        return R.ok();
    }

    @GetMapping(value = "/")
    @ApiOperation(value = "获取广告位流量配置", httpMethod = "GET")
    public R<GetSlotFlowListRes> getSlotFlow(@Param("slotId") Integer slotId) {
        return R.ok(slotFlowService.getSlotFlow(slotId));
    }


    @GetMapping(value = "/list")
    @ApiOperation(value = "获取广告位流量配置列表", httpMethod = "GET")
    public R<Page<GetSlotFlowListRes>> getSlotFlowList(GetSlotFlowListReq req) {
        return R.ok(slotFlowService.getSlotFLowList(req));
    }

    @GetMapping(value = "/get/slot/order")
    @ApiOperation(value = "获取对应广告位的自动优先级", httpMethod = "GET")
    public R<Integer> getSlotOrder(@Param("slotId") Integer slotId) {
        return R.ok(slotFlowService.getSlotOrder(slotId));
    }
}
