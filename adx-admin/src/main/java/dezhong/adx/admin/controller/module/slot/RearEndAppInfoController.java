package com.dezhong.adx.admin.controller.module.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.RearEndAppInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.UpdatesAppInfoReq;
import com.dezhong.adx.admin.controller.bean.res.app.GetAppNameAndIdReq;
import com.dezhong.adx.admin.controller.bean.res.slot.RearEndAppInfoRes;
import com.dezhong.adx.admin.service.wrapper.slot.RearEndAppInfoService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/10/9 10:10
 */
@Slf4j
@RestController
@RequestMapping("endApp")
@Api(value = "后端应用管理", tags = "后端应用管理")
public class RearEndAppInfoController {
    @Resource
    private RearEndAppInfoService rearEndAppInfoService;

    @GetMapping(value = "/appAdmin/nameandid")
    @ApiOperation(value = "获取应用名称及编号", httpMethod = "GET")
    public R<List<GetAppNameAndIdReq>> getAppNameAndId(@Param("channelId") Integer channelId){
        return R.ok(rearEndAppInfoService.getAppNameAndId(channelId));
    }

    @GetMapping(value = "/appAdmin")
    @ApiOperation(value = "应用管理", httpMethod = "GET")
    public R<Page<RearEndAppInfoRes>> getEndAppInfo(RearEndAppInfoReq rearEndAppInfoReq){
        return R.ok(rearEndAppInfoService.getEndAppInfo(rearEndAppInfoReq));
    }

    @PutMapping(value = "audit")
    @ApiOperation(value = "审核" , httpMethod = "PUT")
    public R<Object> auditInfo(UpdatesAppInfoReq updatesAppInfoReq){
        rearEndAppInfoService.auditInfo(updatesAppInfoReq);
        return R.ok();
    }
}
