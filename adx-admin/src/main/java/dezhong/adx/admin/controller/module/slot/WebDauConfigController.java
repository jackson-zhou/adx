package com.dezhong.adx.admin.controller.module.slot;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDauDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDauListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneDauConfigRes;
import com.dezhong.adx.admin.service.wrapper.slot.WebDauConfigService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;


/**
 * (WebDauConfig)
 *
 * @author makejava
 * @since 2022-12-01 18:51:12
 */
@RestController
@RequestMapping("webDauConfig")
@Api(value = "DAU设置页面", tags = "DAU设置页面")
public class WebDauConfigController {
    /**
     *
     */
    @Resource
    private WebDauConfigService webDauConfigService;


    @GetMapping("/list")
    @ApiOperation(value = "获取DAU列表", httpMethod = "GET")
    public R<Page<GetDauListRes>> getDauList(GetDauListReq req) {
        return R.ok(webDauConfigService.getDauList(req));
    }


    @PostMapping("/add")
    @ApiOperation(value = "添加DAU配置信息", httpMethod = "POST")
    public R<Object> addDauConfig(@RequestBody AddDauConfigReq req) {
        try {
            webDauConfigService.addDauConfig(req);
            return R.ok();
        } catch (Exception e) {
            return R.failed("-1",e.getMessage());
        }
    }

    @PutMapping(value = "/update")
    @ApiOperation(value = "修改DAU配置信息" , httpMethod = "PUT")
    public R<Object> updateDauConfig(@RequestBody UpdateDauConfigReq req){
        try {
            webDauConfigService.updateDauConfig(req);
            return R.ok();
        } catch (Exception e) {
            e.printStackTrace();
            return R.failed("-1",e.getMessage());
        }
    }


    @PutMapping(value = "/disable")
    @ApiOperation(value = "停用DAU配置" , httpMethod = "PUT")
    public R<Object> disableDauConfig(@RequestBody DisableDauConfigReq req){
        try {
            webDauConfigService.disableDauConfig(req);
            return R.ok();
        } catch (Exception e) {
            e.printStackTrace();
            return R.failed("-1",e.getMessage());
        }
    }

    @PutMapping(value = "/uniformPut")
    @ApiOperation(value = "停用DAU配置" , httpMethod = "PUT")
    public R<Object> updateDauUniformPutStatus(@RequestBody DisableDauUniformPutConfigReq req){
        try {
            webDauConfigService.updateDauUniformPutStatus(req);
            return R.ok();
        } catch (Exception e) {
            e.printStackTrace();
            return R.failed("-1",e.getMessage());
        }
    }

    @PutMapping(value = "/ignoreQps")
    @ApiOperation(value = "是否无视qps配置" , httpMethod = "PUT")
    public R<Object> updateIgnoreQpsStatus(@RequestBody DisableDauIgnoreQpsConfigReq req){
        try {
            webDauConfigService.updateIgnoreQpsStatus(req);
            return R.ok();
        } catch (Exception e) {
            e.printStackTrace();
            return R.failed("-1",e.getMessage());
        }
    }

    @GetMapping("/one")
    @ApiOperation(value = "获取DAU详情", httpMethod = "GET")
    public R<GetOneDauConfigRes> getOneDauConfig(GetOneDauConfigReq req) {
        return R.ok(webDauConfigService.getOneDauConfig(req));
    }


    @GetMapping("/detail/list")
    @ApiOperation(value = "获取DAU明细列表", httpMethod = "GET")
    public R<List<GetDauDetailListRes>> getDauDetailList(GetDauDetailListReq req) {
        return R.ok(webDauConfigService.getDauDetailList(req));
    }

}

