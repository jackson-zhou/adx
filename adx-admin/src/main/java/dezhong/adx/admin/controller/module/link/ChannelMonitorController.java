package com.dezhong.adx.admin.controller.module.link;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.link.AddMonitorReq;
import com.dezhong.adx.admin.controller.bean.req.link.GetMonitorInfoReq;
import com.dezhong.adx.admin.controller.bean.req.link.UpdateMonitorReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorRes;
import com.dezhong.adx.admin.service.wrapper.link.ChannelMonitorService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2024/04/22.
 */
@Slf4j
@RestController
@RequestMapping("channel/monitor")
@Api(value = "渠道监测链接管理", tags = "渠道监测链接管理")
public class ChannelMonitorController {

    @Resource
    private ChannelMonitorService channelMonitorService;


    @PostMapping(value = "addMonitor")
    @ApiOperation(value = "添加监测链接信息", httpMethod = "POST")
    public R<Object> addMonitor(@RequestBody AddMonitorReq addMonitorReq){
        channelMonitorService.addMonitor(addMonitorReq);
        return R.ok();
    }

    @PutMapping(value = "updateMonitor")
    @ApiOperation(value = "修改监测链接信息" , httpMethod = "PUT")
    public R<Object> updateMonitor(@RequestBody UpdateMonitorReq updateMonitorReq){
        channelMonitorService.updateMonitor(updateMonitorReq);
        return R.ok();
    }

    @GetMapping(value = "getMonitorList")
    @ApiOperation(value = "查询监测链接信息列表", httpMethod = "GET")
    public R<Page<GetMonitorRes>> getMonitorList(GetMonitorInfoReq getMonitorInfoReq){
        return R.ok(channelMonitorService.getMonitorList(getMonitorInfoReq));
    }

    //@GetMapping(value = "getMonitor")
    //@ApiOperation(value = "获取监测链接信息", httpMethod = "GET")
    //public R<Page<GetInfoRes>> getMonitor(GetInfoReq getInfoReq){
    //    return R.ok(channelMonitorService.getInfoList(getInfoReq));
    //}

    @GetMapping(value = "getMonitorName")
    @ApiOperation(value = "获取监测链接信息名称", httpMethod = "GET")
    public R<List<GetMonitorNameRes>> getMonitorName(Integer channelId){
        return R.ok(channelMonitorService.getMonitorName(channelId));
    }

    @DeleteMapping(value = "delete/{monitorId}")
    @ApiOperation(value = "删除监测链接链接信息", httpMethod = "DELETE")
    public R<List<GetDspLinkNameRes>> deleteMonitor(@PathVariable Integer monitorId) {
        channelMonitorService.deleteMonitor(monitorId);
        return R.ok();
    }
}
