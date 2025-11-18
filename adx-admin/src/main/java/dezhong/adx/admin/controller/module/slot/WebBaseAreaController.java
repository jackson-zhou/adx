package com.dezhong.adx.admin.controller.module.slot;

import com.dezhong.adx.admin.controller.bean.res.tree.TreeResponse;
import com.dezhong.adx.admin.dao.entity.WebBaseArea;
import com.dezhong.adx.admin.service.wrapper.slot.WebBaseAreaService;
import com.dezhong.adx.admin.support.R;
import com.dezhong.adx.admin.util.TreeUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;


/**
 * 基础城市表(WebBaseArea)
 *
 * @author makejava
 * @since 2022-05-31 16:44:46
 */
@RestController
@RequestMapping("webBaseArea")
@Api(value = "城市信息", tags = "城市信息")
public class WebBaseAreaController {

    @Resource
    private WebBaseAreaService webBaseAreaService;


    @GetMapping(value = "/getProv")
    @ApiOperation(value = "查询所有省份", httpMethod = "GET")
    public R<List<TreeResponse>> getProv(){
        return R.ok(TreeUtil.buildTreeNode(webBaseAreaService.getProv()));
    }


    @GetMapping(value = "/getCity")
    @ApiOperation(value = "根据省份查询城市", httpMethod = "GET")
    public R<List<WebBaseArea>> getCity(Integer cityCode){
        return R.ok(webBaseAreaService.getCity(cityCode));
    }

}

