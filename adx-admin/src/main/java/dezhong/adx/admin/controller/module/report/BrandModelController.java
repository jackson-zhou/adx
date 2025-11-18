package com.dezhong.adx.admin.controller.module.report;


import com.dezhong.adx.admin.controller.bean.res.report.GetBrandModelListRes;
import com.dezhong.adx.admin.service.wrapper.report.BrandModelService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;


/**
 * 设备品牌表(BrandModel)表控制层
 *
 * @author Szl
 * @since 2021-10-28 17:30:34
 */
@Slf4j
@RestController
@RequestMapping("brandModel")
@Api(value = "设备列表", tags = "设备列表")
public class BrandModelController {
    /**
     * 服务对象
     */
    @Resource
    private BrandModelService brandModelService;

    @GetMapping(value = "/get/brand/model")
    @ApiOperation(value = "获取设备信息", httpMethod = "GET")
    public R<List<GetBrandModelListRes>> getBrandModelList(){
        return R.ok(brandModelService.getBrandModelList());
    }

}

