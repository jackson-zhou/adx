package com.dezhong.adx.admin.controller.module.report;

import com.dezhong.adx.admin.controller.bean.req.report.DownDetailCFReq;
import com.dezhong.adx.admin.service.wrapper.report.ReportConfluenceService;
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
 * 下载明细
 * Created by Szl on 2021/10/28 10:19
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "下载明细", tags = "下载明细")
public class DownloadDetailsController {
    @Resource
    private ReportConfluenceService reportConfluenceService;

//    @GetMapping(value = "/confluence/detail/Media/xlsx")
//    @ApiOperation(value = "媒体对账单明细", httpMethod = "GET")
//    public void downDetailMediaList(DownDetailCFReq req, HttpServletResponse response) {
//        response.setContentType("application/vnd.ms-excel;charset=utf-8");
//        // 设置输出格式头信息
//        response.setContentType("application/xlsx");
//        response.addHeader("Content-Disposition", "attachment; filename=" + new String("明细报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
//        reportConfluenceService.downDetailMediaList(response, req);
//    }

    @GetMapping(value = "/confluence/detail/xlsx")
    @ApiOperation(value = "明细下载", httpMethod = "GET")
    public void downDetailCFList(DownDetailCFReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("明细（模板）".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        reportConfluenceService.downDetailCFList(response, req);
    }
}
