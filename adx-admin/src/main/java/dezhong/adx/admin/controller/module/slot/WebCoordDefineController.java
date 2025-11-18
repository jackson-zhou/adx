package com.dezhong.adx.admin.controller.module.slot;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.DownCoordDefineListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordRes;
import com.dezhong.adx.admin.controller.bean.req.slot.GetCoordDefineListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCoordDefineListRes;
import com.dezhong.adx.admin.service.wrapper.slot.WebCoordDefineService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * @author makejava
 * @since 2022-06-01 16:37:27
 */
@Slf4j
@RestController
@RequestMapping("webCoordDefine")
@Api(value = "座标宏管理", tags = "座标宏管理")
public class WebCoordDefineController {

    @Resource
    private WebCoordDefineService webCoordDefineService;

    @GetMapping(value = "/list")
    @ApiOperation(value = "获取坐标宏列表" , httpMethod = "GET")
    public R<Page<GetCoordDefineListRes>> getList(GetCoordDefineListReq req){
        return R.ok(webCoordDefineService.listPage(req));
    }

    @GetMapping(value = "/heatmap")
    @ApiOperation(value = "获取热力图坐标" , httpMethod = "GET")
    public R<GetClkCoordRes> getClkCoord(GetClkCoordReq req){
        return R.ok(webCoordDefineService.getClkCoord(req));
    }

    @GetMapping(value = "/heatmap/csv")
    @ApiOperation(value = "获取热力图坐标csv" , httpMethod = "GET")
    public void getClkCoordCsv(GetClkCoordReq req,HttpServletResponse response){
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = webCoordDefineService.getClkCoordCsv(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("热力图坐标").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    @GetMapping("/list/xlsx")
    @ApiOperation(value = "下载座标宏数据", httpMethod = "GET")
    public void downList(DownCoordDefineListReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("坐标宏替换".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        webCoordDefineService.downList(response, req);
    }
}


