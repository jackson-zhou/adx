package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.req.slot.SlotFlowTopReq;
import com.dezhong.adx.admin.service.wrapper.slot.TopService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/14 13:24
 */
@Slf4j
@RestController
@RequestMapping("top")
@Api(value = "置顶", tags = "置顶")
public class TopController {
    @Resource
    private TopService topService;

    @PutMapping(value = "flowTop")
    @ApiOperation(value = "置顶广告配置" , httpMethod = "PUT")
    public R<Object> slotFlowTop(@RequestBody SlotFlowTopReq slotFlowTopReq){
        topService.slotFlowTop(slotFlowTopReq);
        return R.ok();
    }
}
