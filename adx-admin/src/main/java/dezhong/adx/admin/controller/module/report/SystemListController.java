package com.dezhong.adx.admin.controller.module.report;

import com.dezhong.adx.admin.controller.bean.res.report.GetSystemListRes;
import com.dezhong.adx.admin.service.wrapper.report.GetSystemListService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/9/30 15:59
 */
@RestController
@RequestMapping("system")
@Api(value = "操作系统管理", tags = "操作系统管理")
public class SystemListController {

    @Resource
    private GetSystemListService getSystemListService;

    @GetMapping(value = "/system/list")
    @ApiOperation(value = "获取系统列表", httpMethod = "GET")
    public R<List<GetSystemListRes>> getSystemList() {
        return R.ok(getSystemListService.getSystemList());
    }
}
