package com.dezhong.adx.admin.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.AddFinanceReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetFinanceReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateFinanceReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetFinanceRes;
import com.dezhong.adx.admin.service.wrapper.ReportFinanceService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * (ReportFinance)表控制层
 *
 * @author szl
 * @since 2023-08-10 10:37:22
 */
@RestController
@RequestMapping("reportFinance")
@Api(value = "财务录入表", tags = "财务录入表")
public class ReportFinanceController {
    /**
     * 服务对象
     */
    @Resource
    private ReportFinanceService reportFinanceService;

    @PostMapping(value = "/add/finance")
    @ApiOperation(value = "添加财务录入" , httpMethod = "POST")
    public R<Object> addFinance(@RequestBody AddFinanceReq req){
        reportFinanceService.addFinance(req);
        return R.ok();
    }

    @PutMapping(value = "/update/finance")
    @ApiOperation(value = "修改财务录入" , httpMethod = "PUT")
    public R<Object> updateFinance(@RequestBody UpdateFinanceReq req){
        reportFinanceService.updateFinance(req);
        return R.ok();
    }

    @GetMapping(value = "/get/finance")
    @ApiOperation(value = "获取财务录入报表" , httpMethod = "GET")
    public R<Page<GetFinanceRes>> getFinance(GetFinanceReq req){
        return R.ok(reportFinanceService.getFinance(req));
    }

    @GetMapping("/down/finance")
    @ApiOperation(value = "下载财务录入报表", httpMethod = "GET")
    public void downFinanceXlsx(GetFinanceReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("财务录入报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        reportFinanceService.downFinanceXlsx(req, response);
    }

    @DeleteMapping(value = "/delete/finance")
    @ApiOperation(value = "删除财务录入报表" , httpMethod = "DELETE")
    public R<Object> deleteFinance(Integer reportId){
        reportFinanceService.deleteFinance(reportId);
        return R.ok();
    }
}

