package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.req.slot.SlotDspNameReq;
import com.dezhong.adx.admin.controller.bean.res.slot.RouteAddressRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotDspNameRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotDspService;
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
 * @author by cjf on 2021/08/09.
 */
@Slf4j
@RestController
@RequestMapping("slot/dsp")
@Api(value = "DSP广告位管理", tags = "DSP广告位管理")
public class SlotDspController {

    @Resource
    private SlotDspService slotDspService;

    @GetMapping(value = "/name")
    @ApiOperation(value = "获取DSP广告位名称", httpMethod = "GET")
    public R<List<SlotDspNameRes>> getDspSlotName(SlotDspNameReq req) {
        return R.ok(slotDspService.getDspSlotName(req));
    }


    @GetMapping(value = "/dim/name")
    @ApiOperation(value = "获取DSP广告位名称模糊查询", httpMethod = "GET")
    public R<List<SlotDspNameRes>> getDspSlotNameDimList(String name) {

        List<SlotDspNameRes> dspSlotNameDim = slotDspService.getDspSlotNameDimList(name);

        return R.ok(dspSlotNameDim);
    }



    @GetMapping(value = "/not/where/slot/dsp")
    @ApiOperation(value = "DSP编号获取DspSot广告位名称", httpMethod = "GET")
    public R<List<SlotDspNameRes>> getNotWhereDspSlotName(Integer dspId) {
        return R.ok(slotDspService.getNotWhereDspSlotName(dspId));
    }

    @GetMapping(value = "/cpd/name")
    @ApiOperation(value = "获取DSP类型为cpd的广告位名称", httpMethod = "GET")
    public R<List<SlotDspNameRes>> getCpdDspSlotName(Integer dspId) {
        return R.ok(slotDspService.getCpdDspSlotName(dspId));
    }

    @GetMapping(value = "/route/address")
    @ApiOperation(value = "获取服务器路由地址", httpMethod = "GET")
    public R<List<RouteAddressRes>> getRouteAddress(){
        return R.ok(slotDspService.getRouteAddress());
    }

}
