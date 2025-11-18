package com.dezhong.adx.admin.controller.module.account;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.AddChannelInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetChannelUserReq;
import com.dezhong.adx.admin.controller.bean.req.slot.UpdateChannelReq;
import com.dezhong.adx.admin.controller.bean.res.account.ChannelNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelUserRes;
import com.dezhong.adx.admin.service.wrapper.account.UserChannelService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
@Slf4j
@RestController
@RequestMapping("account")
@Api(value = "渠道管理", tags = "渠道管理")
public class UserChannelController {

    @Resource
    private UserChannelService userChannelService;

    @GetMapping(value = "/channel/name")
    @ApiOperation(value = "获取渠道名称列表", httpMethod = "GET")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "channelType", value = "渠道类型", dataType = "Integer")
    })
    public R<List<ChannelNameRes>> getChannelName(@RequestParam(required = false) Integer channelType) {
        return R.ok(userChannelService.getChannelName(channelType));
    }

    @GetMapping(value = "/channel/list")
    @ApiOperation(value = "获取渠道列表", httpMethod = "GET")
    public R<Page<GetChannelUserRes>> getChannelList(GetChannelUserReq getChannelUserReq) {
        return R.ok(userChannelService.getChannelList(getChannelUserReq));
    }

    @GetMapping(value = "/channel/list/csv")
    @ApiOperation(value = "下载渠道列表", httpMethod = "GET")
    public void downChannelList(GetChannelUserReq getChannelUserReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = userChannelService.downChannelList(getChannelUserReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("渠道管理报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    @GetMapping(value = "/channel/info")
    @ApiOperation(value = "获取渠道信息", httpMethod = "GET")
    public R<GetChannelUserRes> getChannelInfo(Integer channelId) {
        return R.ok(userChannelService.getChannelInfo(channelId));
    }

    @PutMapping(value = "/channel/update")
    @ApiOperation(value = "修改渠道信息", httpMethod = "PUT")
    public R<Object> updateChannelInfo(@RequestBody UpdateChannelReq updateChannelReq) {
        userChannelService.updateChannelInfo(updateChannelReq);
        return R.ok();
    }

    @PostMapping(value = "/channel/add")
    @ApiOperation(value = "添加渠道信息", httpMethod = "POST")
    public R<Object> addChannelInfo(@RequestBody AddChannelInfoReq req) {
        userChannelService.addChannelInfo(req);
        return R.ok();
    }

}
