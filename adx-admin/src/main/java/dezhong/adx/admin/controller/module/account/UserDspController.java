package com.dezhong.adx.admin.controller.module.account;

import com.dezhong.adx.admin.controller.bean.res.account.DspNameRes;
import com.dezhong.adx.admin.controller.bean.res.account.GetDspNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDpsSlotNameRes;
import com.dezhong.adx.admin.service.wrapper.account.UserDspService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
@RestController
@RequestMapping("account")
@Api(value = "DSP管理", tags = "DSP管理")
public class UserDspController {

    @Resource
    private UserDspService userDspService;

    @GetMapping(value = "/dsp/name")
    @ApiOperation(value = "获取DSP列表名称", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "dspType", value = "渠道类型", dataType = "Integer")
    })
    public R<List<DspNameRes>> getDspName(@RequestParam(required = false) Integer dspType) {
        return R.ok(userDspService.getDspName(dspType));
    }

    @GetMapping(value = "/dsp/name/slot/flow")
    @ApiOperation(value = "获取DSP列表名称适用于广告配置流量", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "dspType", value = "渠道类型", dataType = "Integer")
    })
    public R<List<DspNameRes>> getDspNameSlotFlow(@RequestParam(required = false) Integer dspType) {
        return R.ok(userDspService.getDspNameSlotFlow(dspType));
    }

    @GetMapping(value = "/dsp/GetDspName")
    @ApiOperation(value = "无条件获取所有DSP用户名称" , httpMethod = "GET")
    public R<List<GetDspNameRes>> getGetDspName(){
        return R.ok(userDspService.getGetDspName());
    }

    @GetMapping(value = "/dsp/dspSlotName")
    @ApiOperation(value = "根据dps获取相对应的dps广告信息" , httpMethod = "GET")
    public R<GetDpsSlotNameRes> getDspSlotName(@RequestParam(required = false) Integer dspId){
        return R.ok(userDspService.getDspSlotName(dspId));
    }
}
