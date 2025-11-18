package com.dezhong.adx.admin.controller.module.report;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdAppReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdAppReportRes;
import com.dezhong.adx.admin.service.wrapper.report.CpdAppReportService;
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

@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "CPD 应用报表", tags = "CPD 应用报表")
public class CpdAppReportController {

    @Resource
    private CpdAppReportService cpdAppReportService;

    @GetMapping("/cpdApp/list")
    @ApiOperation(value = "后端获取CPD应用报表", httpMethod = "GET")
    public R<Page<GetCpdAppReportRes>> getCpdAppReportList(GetCpdAppReportReq req){
        return R.ok(cpdAppReportService.getCpdReportList(req));
    }


    @GetMapping("/cpdApp/download")
    @ApiOperation(value = "后端下载CPD应用报表" , httpMethod = "GET")
    public void downCpdReportList(GetCpdAppReportReq req , HttpServletResponse response){
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = cpdAppReportService.downCpdAppReportList(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("CPDApp报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }


}
