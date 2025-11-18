package com.dezhong.adx.admin.controller.module.app;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author by cjf on 2024/03/27.
 */
@RestController
@RequestMapping("app/data")
@Slf4j
@Api(value = "国内应用投诉入口", tags = "国内应用投诉入口")
public class AppDataController {



    @PostMapping("feedback")
    @ApiOperation(value = "建议接口", httpMethod = "POST")
    public void userFeedBack(@RequestBody String data){
        log.info("feedback data:{}",data);
    }

}
