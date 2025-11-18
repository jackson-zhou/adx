package com.dezhong.adx.admin.controller.module.slot;


import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotMatchSetFlowReq;
import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotOneManageReq;
import com.dezhong.adx.admin.controller.bean.res.slot.DspSlotOneManageRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/12 19:58
 * @author root
 */
@Slf4j
@RestController
@RequestMapping("dspSlot/flowManage")
@Api(value = "DSP广告位流量管理", tags = "DSP广告位流量管理")
public class DspSlotManageController {
    @Resource
    private SlotFlowService slotFlowService;

    @PostMapping(value = "/matchSetFlow")
    @ApiOperation(value = "新增流量配置", httpMethod = "POST")
    public R<Object> matchSetFlow(@RequestBody DspSlotMatchSetFlowReq dspSlotMatchSetFlowReq){
        slotFlowService.matchSetFlow(dspSlotMatchSetFlowReq);
        return R.ok();
    }

    @GetMapping(value = "/slotOneFlowSet")
    @ApiOperation(value = "查询单条流量配置", httpMethod = "GET")
    public R<DspSlotOneManageRes> slotOneManage(DspSlotOneManageReq req){
        return R.ok(slotFlowService.slotOneManage(req));
    }

}
