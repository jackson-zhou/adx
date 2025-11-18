package com.dezhong.adx.admin.controller.module.ontheorder;

import com.dezhong.adx.admin.controller.bean.req.ontheorder.OnTheOrderReq;
import com.dezhong.adx.admin.service.wrapper.ontheorder.OnTheOrderService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @author Szl
 * @date 2022/2/25 19:15
 */
@Slf4j
@RestController
@RequestMapping("uporder")
@Api(value = "热度排序", tags = "热度排序")
public class OnTheOrderController {
    @Resource
    private OnTheOrderService onTheOrderService;

    @PutMapping(value = "/on/the/order")
    @ApiOperation(value = "热度自增", httpMethod = "PUT")
    public R<Object> onTheOrder(@RequestBody OnTheOrderReq req) {
        onTheOrderService.onTheOrder(req);
        return R.ok();
    }
}
