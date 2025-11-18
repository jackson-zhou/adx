package com.dezhong.adx.admin.controller.module.link;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.link.AddDspLinkReq;
import com.dezhong.adx.admin.controller.bean.req.link.GetDspLinkInfoReq;
import com.dezhong.adx.admin.controller.bean.req.link.UpdateDspLinkReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkRes;
import com.dezhong.adx.admin.service.wrapper.link.DspLinkService;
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
@RequestMapping("dsp/link")
@Api(value = "DSP投放链接管理", tags = "DSP投放链接管理")
public class DspLinkController {


    @Resource
    private DspLinkService dspLinkService;


    @PostMapping(value = "addLink")
    @ApiOperation(value = "添加Dsp链接信息", httpMethod = "POST")
    public R<Object> addLink(@RequestBody AddDspLinkReq addLinkReq) {
        dspLinkService.addLink(addLinkReq);
        return R.ok();
    }

    @PutMapping(value = "updateLink")
    @ApiOperation(value = "修改Dsp链接信息", httpMethod = "PUT")
    public R<Object> updateLink(@RequestBody UpdateDspLinkReq updateLinkReq) {
        dspLinkService.updateLink(updateLinkReq);
        return R.ok();
    }

    @GetMapping(value = "getLinkList")
    @ApiOperation(value = "查询Dsp链接信息列表", httpMethod = "GET")
    public R<Page<GetDspLinkRes>> getLinkList(GetDspLinkInfoReq getLinkInfoReq) {
        return R.ok(dspLinkService.getLinkList(getLinkInfoReq));
    }

    //@GetMapping(value = "getLink")
    //@ApiOperation(value = "获取Dsp链接信息", httpMethod = "GET")
    //public R<Page<GetDspInfoRes>> getLink(GetDspInfoReq getDspInfoReq){
    //    return R.ok(dspLinkService.getDspInfoList(getDspInfoReq));
    //}

    @GetMapping(value = "getLinkName")
    @ApiOperation(value = "获取Dsp链接信息名称", httpMethod = "GET")
    public R<List<GetDspLinkNameRes>> getLinkName(Integer dspId) {
        return R.ok(dspLinkService.getLinkName(dspId));
    }


    @DeleteMapping(value = "delete/{linkId}")
    @ApiOperation(value = "删除Dsp链接信息", httpMethod = "DELETE")
    public R<List<GetDspLinkNameRes>> deleteLink(@PathVariable Integer linkId) {
        dspLinkService.deleteLink(linkId);
        return R.ok();
    }

}
