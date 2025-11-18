package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListReq;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportClkBehaviorService;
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
 * @author by cjf on 2023/04/19.
 */
@Slf4j
@RestController
@RequestMapping("clk/behavior")
@Api(value = "点击行为报表", tags = "点击行为报表")
public class ReportClkBehaviorController {

    @Resource
    private ReportClkBehaviorService reportClkBehaviorService;

    @GetMapping("/list")
    @ApiOperation(value = "获取点击行为报表", httpMethod = "GET")
    public R<Page<ClkBehaviorListRes>> getClkBehaviorList(ClkBehaviorListReq req) {
        return R.ok(reportClkBehaviorService.getClkBehaviorList(req));
    }

    @GetMapping(value = "/csv")
    @ApiOperation(value = "获取点击行为报表csv" , httpMethod = "GET")
    public void getClkBehaviorCsv(ClkBehaviorListReq req, HttpServletResponse response){
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = reportClkBehaviorService.getClkBehaviorCsv(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("点击行为报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }


}
