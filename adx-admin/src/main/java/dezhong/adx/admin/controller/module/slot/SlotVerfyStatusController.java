package com.dezhong.adx.admin.controller.module.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotVerfyStatusListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotVerfyStatusListRes;
import com.dezhong.adx.admin.service.wrapper.creative.CreativeVerifyService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @author Created by Szl on
 * @date 2021/11/16 19:04
 */

@Slf4j
@RestController
@RequestMapping("slotTemplate")
@Api(value = "获取媒体审核信息", tags = "获取媒体审核信息")
public class SlotVerfyStatusController {
    /**
     * 服务对象
     */
    @Resource
    private CreativeVerifyService creativeVerifyService;

    @GetMapping(value = "/slot/verfy/status/list")
    @ApiOperation(value = "获取媒体审核列表" , httpMethod = "GET")
    public R<Page<SlotVerfyStatusListRes>> getSlotVerfyStatusList(SlotVerfyStatusListReq req){
        return R.ok(creativeVerifyService.getSlotVerfyStatusList(req));
    }
}
