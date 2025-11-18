package com.dezhong.adx.admin.controller.module.task;

import com.dezhong.adx.admin.controller.bean.req.task.DauUserClearReq;
import com.dezhong.adx.admin.service.helper.TaskService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @author by wenfang.shen on 2023/6/8
 */
@RestController
@RequestMapping("/task")
@Api(value = "任务补跑", tags = "任务补跑")
public class TaskController {

    @Resource
    private TaskService taskService;

    @PostMapping("/dauUserClearTask")
    @ApiOperation(value = "Dau用户删除补跑")
    public R<Boolean> dauUserClearTask(@RequestBody DauUserClearReq req) {
        taskService.dauUserClear(req);
        return R.ok(true);
    }

}
