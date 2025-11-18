package com.dezhong.adx.admin.controller.module.idea;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.idea.AddIdeaReq;
import com.dezhong.adx.admin.controller.bean.req.idea.GetIdeaListReq;
import com.dezhong.adx.admin.controller.bean.req.idea.IdeaStatusReq;
import com.dezhong.adx.admin.controller.bean.req.idea.ReviseIdeaReq;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaListRes;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaOneRes;
import com.dezhong.adx.admin.service.wrapper.idea.WebIdeaService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author makejava
 * @since 2022-05-26 19:03:48
 */
@Slf4j
@RestController
@RequestMapping("webIdea")
@Api(value = "广告创意", tags = "广告创意IDEA")
public class WebIdeaController {

    @Resource
    private WebIdeaService webIdeaService;

    @PostMapping(value = "/add")
    @ApiOperation(value = "添加广告创意", httpMethod = "POST")
    public R<Object> add(@RequestBody AddIdeaReq req){
        webIdeaService.addIdea(req);
        return R.ok();
    }

    @PutMapping("/revise/creative")
    @ApiOperation(value = "修改创意广告", httpMethod = "PUT")
    public R<Object> reviseCreative(@RequestBody ReviseIdeaReq req){
        webIdeaService.reviseIdea(req);
        return R.ok();
    }

    @GetMapping(value = "/get")
    @ApiOperation(value = "获取广告创意", httpMethod = "GET")
    public R<GetIdeaOneRes> getIdea(@Param("ideaId") Integer ideaId) {
        return R.ok(webIdeaService.getByIdOne(ideaId));
    }


    @PutMapping("/revise/state")
    @ApiOperation(value = "修改创意广告状态", httpMethod = "PUT")
    public R<Object> reviseCreativeState(@RequestBody IdeaStatusReq req){
        webIdeaService.reviseIdeaState(req);
        return R.ok();
    }

    @GetMapping(value = "/list")
    @ApiOperation(value = "获取创意列表" , httpMethod = "GET")
    public R<Page<GetIdeaListRes>> getList(GetIdeaListReq req){
        return R.ok(webIdeaService.getIdeaList(req));
    }

    @GetMapping("/list/xlsx")
    @ApiOperation(value = "下载创意数据", httpMethod = "GET")
    public void downList(GetIdeaListReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("创意数据".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        webIdeaService.downIdeaList(response, req);
    }


}

