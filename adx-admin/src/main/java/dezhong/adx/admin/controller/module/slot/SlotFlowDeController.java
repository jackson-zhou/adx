package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.req.slot.DeleteSlotFlowInfosReq;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowDeService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * Created by Szl on 2021/10/14 11:29
 */
@Slf4j
@RestController
@RequestMapping("flow")
@Api(value = "删除广告配置", tags = "删除广告配置")
public class SlotFlowDeController {
    @Resource
    private SlotFlowDeService slotFlowDeService;

    @DeleteMapping(value = "/delete")
    @ApiOperation(value = "删除广告配置", httpMethod = "DELETE")
    public R<Object> deleteSlotFlowInfo(@RequestBody DeleteSlotFlowInfosReq deleteSlotFlowInfosReq) {
        slotFlowDeService.deleteSlotFlowInfo(deleteSlotFlowInfosReq);
        return R.ok();
    }
}
