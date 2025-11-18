package com.dezhong.adx.admin.controller.module.subject;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectCollectReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpdateDspSubjectFormerNameReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpdateDspSubjectReq;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectCollectRes;
import com.dezhong.adx.admin.service.wrapper.SubjectCollectService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * 主体汇总报表(SubjectCollect)表控制层
 *
 * @author szl
 * @since 2023-07-24 14:03:37
 */
@RestController
@RequestMapping("subjectCollect")
@Api(value = "预算主体报表", tags = "预算主体报表")
public class SubjectCollectController {
    /**
     * 服务对象
     */
    @Resource
    private SubjectCollectService subjectCollectService;

    @GetMapping(value = "/get/subject/collect")
    @ApiOperation(value = "获取预算主体报表" , httpMethod = "GET")
    public R<Page<GetSubjectCollectRes>> getSubjectCollect(GetSubjectCollectReq req){
        return R.ok(subjectCollectService.getSubjectCollect(req));
    }

    @GetMapping("/down/subject/collect")
    @ApiOperation(value = "下载主体报表", httpMethod = "GET")
    public void downSubjectCollectXlsx(GetSubjectCollectReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("主体报表表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        subjectCollectService.downSubjectCollectXlsx(req, response);
    }

    @PutMapping(value = "/get/dsp/subject")
    @ApiOperation(value = "修改预算主体报表" , httpMethod = "PUT")
    public R<Object> getDspSubject(@RequestBody UpdateDspSubjectReq req){
        subjectCollectService.updateDspSubject(req);
        return R.ok();
    }

    @PutMapping(value = "/get/dsp/subject/former/name")
    @ApiOperation(value = "修改预算主体报表曾用名" , httpMethod = "PUT")
    public R<Object> getDspSubjectFormerNameReq(@RequestBody UpdateDspSubjectFormerNameReq req){
        subjectCollectService.getDspSubjectFormerNameReq(req);
        return R.ok();
    }
}

