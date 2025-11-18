package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetCpdReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdDetailReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetCpdReportRes;
import com.dezhong.adx.admin.service.wrapper.report.GetCpdReportService;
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
import java.util.List;

/**
 * Created by Szl on 2021/10/8 11:14
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "CPD 报表", tags = "CPD 报表")
public class CpdReportController {
    @Resource
    private GetCpdReportService getCpdReportService;

    @GetMapping("/cpd/list")
    @ApiOperation(value = "后端获取CPD报表", httpMethod = "GET")
    public R<Page<GetCpdReportRes>> getCpdReportList(GetCpdReportReq getCpdReportReq){
        return R.ok(getCpdReportService.getCpdReportList(getCpdReportReq));
    }

    @GetMapping("/cpd/detail/list")
    @ApiOperation(value = "后端获取CPD报表明细", httpMethod = "GET")
    public R<List<GetCpdDetailReportRes>> getCpdDetailReportList(GetCpdReportReq getCpdReportReq){
        return R.ok(getCpdReportService.getCpdDetailReportList(getCpdReportReq));
    }

    @GetMapping("/cpd/download")
    @ApiOperation(value = "后端下载CPD报表" , httpMethod = "GET")
    public void downCpdReportList(GetCpdReportReq getCpdReportReq , HttpServletResponse response){
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = getCpdReportService.downCpdReportList(getCpdReportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("CPD报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }
}
