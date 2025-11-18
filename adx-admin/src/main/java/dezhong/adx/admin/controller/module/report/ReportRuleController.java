package com.dezhong.adx.admin.controller.module.report;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportRuleReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportRuleListRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportRuleService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * (ReportRule)表控制层
 *
 * @author szl
 * @since 2023-05-30 17:06:28
 */
@RestController
@RequestMapping("reportRule")
@Api(value = "请求过滤规则", tags = "请求过滤规则")
public class ReportRuleController {
    /**
     * 服务对象
     */
    @Resource
    private ReportRuleService reportRuleService;

    @GetMapping("/list")
    @ApiOperation(value = "获取参数规则列表", httpMethod = "GET")
    public R<Page<GetReportRuleListRes>> getRuleList(GetReportRuleReq req) {
        return R.ok(reportRuleService.getRuleList(req));
    }

    @GetMapping("/list/xlsx")
    @ApiOperation(value = "下载规则报表", httpMethod = "GET")
    public void downRuleList(GetReportRuleReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("规则报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        reportRuleService.downRuleList(req, response);
    }
}

