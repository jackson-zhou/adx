package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetDspNameAndId;
import com.dezhong.adx.admin.controller.bean.res.slot.SingleDspRes;
import com.dezhong.adx.admin.service.wrapper.slot.DspNameAndIdService;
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
 * @author Created by Szl on
 * @date 2021/11/9 20:21
 */
@Slf4j
@RestController
@RequestMapping("user/dsp")
@Api(value = "获取预算", tags = "获取预算")
public class DspNameAndIdController {
    @Resource
    DspNameAndIdService dspNameAndIdService;

    @GetMapping(value = "/getSingleDsp")
    @ApiOperation(value = "获取dsp的名称与编号", httpMethod = "GET")
    public R<List<GetDspNameAndId>> getDspInfo(){
        return R.ok(dspNameAndIdService.getDspInfo());
    }
}
