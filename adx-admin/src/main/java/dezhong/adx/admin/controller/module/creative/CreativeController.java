package com.dezhong.adx.admin.controller.module.creative;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.CreativeStatusRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCreativeListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetNoeCreativeRes;
import com.dezhong.adx.admin.service.wrapper.creative.CreativeService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;


/**
 * 创意信息表(Creative)表控制层
 *
 * @author cjf
 * @since 2021-10-18 14:19:57
 */
@Slf4j
@RestController
@RequestMapping("creative")
@Api(value = "广告创意", tags = "广告创意")
public class CreativeController {
    /**
     * 服务对象
     */
    @Resource
    private CreativeService creativeService;

    @PostMapping(value = "/add/creative")
    @ApiOperation(value = "添加广告创意", httpMethod = "POST")
    public R<Object> addCreative(@RequestBody List<AddCreativeReq> reqs){
        creativeService.addCreative(reqs);
        return R.ok();
    }

    @GetMapping(value = "/get/creative/list")
    @ApiOperation(value = "获取创意列表" , httpMethod = "GET")
    public R<Page<GetCreativeListRes>> getCreativeList(GetCreativeListReq req){
        return R.ok(creativeService.getCreativeList(req));
    }

    @GetMapping(value = "/get/one/creative")
    @ApiOperation(value = "获取单条创意数据" , httpMethod = "GET")
    public R<GetNoeCreativeRes> getOneCreative(GetNoeCreativeReq req){
        return R.ok(creativeService.getOneCreative(req));
    }

    @GetMapping("/down/list/xlsx")
    @ApiOperation(value = "下载广告创意报表", httpMethod = "GET")
    public void downSlotCreativeList(DownCreativeListReq req, HttpServletResponse response){
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        // 设置输出格式头信息
        response.setContentType("application/xlsx");
        response.addHeader("Content-Disposition", "attachment; filename=" +new String("广告创意报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)+ ".xlsx");
        creativeService.downSlotCreativeList(req , response);
    }

    @PutMapping("/revise/creative")
    @ApiOperation(value = "修改创意广告", httpMethod = "PUT")
    public R<Object> reviseCreative(@RequestBody ReviseCreativeReq req){
        creativeService.reviseCreative(req);
        return R.ok();
    }

    @PutMapping("/revise/creative/state")
    @ApiOperation(value = "修改创意广告状态", httpMethod = "PUT")
    public R<Object> reviseCreativeState(@RequestBody ReviseCreativeStateReq req){
        creativeService.reviseCreativeState(req);
        return R.ok();
    }


    @GetMapping("/creative/status/list")
    @ApiOperation(value = "查询创意审核列表", httpMethod = "GET")
    public R<Page<CreativeStatusRes>> creativeStatusList(CreativeStatusReq req){
        return R.ok(creativeService.creativeStatusList(req));
    }

    @PutMapping("/revise/creative/review")
    @ApiOperation(value = "修改创意审核状态", httpMethod = "PUT")
    public R<Object> reviseCreativeReview(@RequestBody ReviseCreativeReviewReq req){
        creativeService.reviseCreativeReview(req);
        return R.ok();
    }
}

