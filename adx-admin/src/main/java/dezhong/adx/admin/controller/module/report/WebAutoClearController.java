package com.dezhong.adx.admin.controller.module.report;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.idea.AddIdeaReq;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.req.slot.ReviseCreativeReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetAutoClearListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetTimeReportRes;
import com.dezhong.adx.admin.service.wrapper.report.WebAutoClearService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;


/**
 * 收入自动结算表。 表里的DSP广告位所对应的渠道广告位都会被自动结算。
注意： income 为真实金额乘以1000万。(WebAutoClear)
 *
 * @author makejava
 * @since 2022-06-23 16:47:43
 */
@RestController
@RequestMapping("webAutoClear")
@Api(value = "收入自动结算表", tags = "收入自动结算表")
public class WebAutoClearController {

    @Resource
    private WebAutoClearService webAutoClearService;

    @GetMapping(value = "/list")
    @ApiOperation(value = "获取自动计算列表", httpMethod = "GET")
    public R<Page<GetAutoClearListRes>> listPage (GetAutoClearListReq req) {
        return R.ok(webAutoClearService.listPage(req));
    }

    @PostMapping(value = "/add")
    @ApiOperation(value = "添加要结算信息", httpMethod = "POST")
    public R<Object> save (@RequestBody AddAutoClearReq req){
        webAutoClearService.add(req);
        return R.ok();
    }


    @PutMapping("/update")
    @ApiOperation(value = "修改要结算信息", httpMethod = "PUT")
    public R<Object> update (@RequestBody UpdateAutoClearReq req){
        webAutoClearService.update(req);
        return R.ok();
    }


    @PostMapping(value = "/import")
    @ApiOperation(value = "手动导入数据", httpMethod = "POST")
    public R<String> importData(AutoClearBatchImportReq req) {
        return R.ok(webAutoClearService.importData(req.getFile()));
    }

    @GetMapping("/template")
    @ApiOperation(value = "下载模板", httpMethod = "GET")
    public void downBatchTemplate(HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("批量导入自动结算(模板)".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        webAutoClearService.downBatchTemplate(response);
    }


}

