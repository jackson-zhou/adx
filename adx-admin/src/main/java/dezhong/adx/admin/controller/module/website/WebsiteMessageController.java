package com.dezhong.adx.admin.controller.module.website;

import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @author Szl
 * @date 2021/12/21 10:27
 */
@RestController
@Api(value = "官网留言", tags = "官网留言")
public class WebsiteMessageController {
    @Resource
    private WebsiteMessageService websiteMessageService;

    @PostMapping(value = "website/message")
    @ApiOperation(value = "发送文本", httpMethod = "POST")
    public R<Object> uploadAppHandler(@RequestParam("onlineText") String onlineText) throws Exception {
        websiteMessageService.sendEmail(onlineText, 1);
        return R.ok();
    }
}
