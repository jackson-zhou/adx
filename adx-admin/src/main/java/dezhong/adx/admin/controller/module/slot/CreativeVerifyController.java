package com.dezhong.adx.admin.controller.module.slot;



import com.dezhong.adx.admin.controller.bean.req.slot.AddVerifyInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.ReviseVerifyInfoReq;
import com.dezhong.adx.admin.service.wrapper.creative.CreativeVerifyService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;


/**
 * 创意审核表(CreativeVerify)表控制层
 *
 * @author makejava
 * @since 2021-11-08 16:03:46
 */
@Slf4j
@RestController
@RequestMapping("creativeVerify")
@Api(value = "媒体审核广告创意", tags = "媒体审核广告创意")
public class CreativeVerifyController {
    /**
     * 服务对象
     */
    @Resource
    private CreativeVerifyService creativeVerifyService;

    @PostMapping(value = "/add/verify/info")
    @ApiOperation(value = "添加媒体审核信息" , httpMethod = "POST")
    public R<Object> addVerifyInfo(@RequestBody AddVerifyInfoReq req){
        creativeVerifyService.addVerifyInfo(req);
        return R.ok();
    }

    @PutMapping(value = "/revise/verify/info")
    @ApiOperation(value = "修改媒体审核信息" , httpMethod = "PUT")
    public R<Object> reviseVerifyInfo(@RequestBody ReviseVerifyInfoReq req){
        creativeVerifyService.reviseVerifyInfo(req);
        return R.ok();
    }
}

