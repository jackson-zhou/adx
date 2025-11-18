package com.dezhong.adx.admin.controller.module.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppReportRes;
import com.dezhong.adx.admin.service.wrapper.slot.AppInfoService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * @author by cjf on 2021/08/04.
 */
@Slf4j
@RestController
@RequestMapping("app")
@Api(value = "应用管理", tags = "应用管理")
public class AppController {

    @Resource
    private AppInfoService appInfoService;

    @PostMapping("channel")
    @ApiOperation(value = "新增应用信息", httpMethod = "POST")
    public R<Object> addAppInfo(@RequestBody AddAppInfoReq req) {
        appInfoService.addAppInfo(req);
        return R.ok();
    }

    @GetMapping(value = "channel/name")
    @ApiOperation(value = "获取渠道应用名称", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "channelId", value = "渠道编号", dataType = "Integer")
    })
    public R<List<GetAppNameRes>> getAppName(@RequestParam(required = false) Integer channelId) {
        return R.ok(appInfoService.getAppName(channelId));
    }

    @GetMapping("channel")
    @ApiOperation(value = "获取应用信息", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appId", value = "应用编号", dataType = "Integer")
    })
    public R<GetAppInfoRes> getAppInfo(@RequestParam Integer appId) {
        return R.ok(appInfoService.getAppInfo(appId));
    }

    @GetMapping("channel/list")
    @ApiOperation(value = "获取应用信息列表", httpMethod = "GET")
    public R<Page<GetAppInfoRes>> getAppInfoList(GetAppInfoReq req) {
        return R.ok(appInfoService.getAppInfoList(req));
    }

    @PutMapping("channel")
    @ApiOperation(value = "更新应用信息", httpMethod = "PUT")
    public R<Object> updateAppInfo(@RequestBody UpdateAppInfoReq req) {
        appInfoService.updateAppInfo(req);
        return R.ok();
    }

    @GetMapping("channel/report")
    @ApiOperation(value = "渠道应用报表", httpMethod = "GET")
    public R<Page<GetAppReportRes>> getAppReportRes(GetAppReportReq req) {
        return R.ok(appInfoService.getAppReportRes(req));
    }

    @PutMapping("channel/report")
    @ApiOperation(value = "修改应用审核状态", httpMethod = "PUT")
    public R<Object> reviseAppState(@RequestBody ReviseAppStateReq req) {
        appInfoService.reviseAppState(req);
        return R.ok();
    }

    @GetMapping("channel/report/csv")
    @ApiOperation(value = "下载渠道应用报表", httpMethod = "GET")
    public void downAppReportRes(GetAppReportReq req, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = appInfoService.downAppReportRes(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("应用报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }
}
