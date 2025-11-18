package com.dezhong.adx.admin.controller.module.subject;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportRuleReq;
import com.dezhong.adx.admin.controller.bean.req.subject.AddSubjectReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectListReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectMatDataReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpSubjectReq;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectListRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectMatDataRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectNameRes;
import com.dezhong.adx.admin.service.wrapper.subject.SubjectInfoService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;


/**
 * (SubjectInfo)表控制层
 *
 * @author makejava
 * @since 2022-11-24 16:55:30
 */
@RestController
@RequestMapping("subjectInfo")
@Api(value = "获取主题信息", tags = "获取主题信息")
public class SubjectInfoController {
    /**
     * 服务对象
     */
    @Resource
    private SubjectInfoService subjectInfoService;

    @GetMapping(value = "/get/channel/info")
    @ApiOperation(value = "获取渠道是否填写主体" , httpMethod = "GET")
    public R<Boolean> getChannelSubject(){
        return R.ok(subjectInfoService.getChannelSubject());
    }

    @GetMapping(value = "/update/channel/info")
    @ApiOperation(value = "修改渠道主体关联绑定" , httpMethod = "GET")
    public R<Object> updateChannelSubject(Integer subjectId){
        subjectInfoService.updateChannelSubject(subjectId);
        return R.ok();
    }

    @GetMapping(value = "/get/subject")
    @ApiOperation(value = "获取主体名称" , httpMethod = "GET")
    public R<List<GetSubjectNameRes>> getSubject(Integer subjectId){
        return R.ok(subjectInfoService.getSubject(subjectId));
    }

    @GetMapping(value = "/get/slot/master/name")
    @ApiOperation(value = "获取全部广告主主体名称" , httpMethod = "GET")
    public R<List<GetSubjectNameRes>> getSlotMasterName(){
        return R.ok(subjectInfoService.getSlotMasterName());
    }

    @GetMapping(value = "/get/slot/channel/name")
    @ApiOperation(value = "获取全部渠道主体名称" , httpMethod = "GET")
    public R<List<GetSubjectNameRes>> getSlotChannelName(){
        return R.ok(subjectInfoService.getSlotChannelName());
    }

    @GetMapping(value = "/get/invoicing/subject")
    @ApiOperation(value = "获取全部发票主体名称" , httpMethod = "GET")
    public R<List<GetSubjectNameRes>> getInvoicingSubject(){
        return R.ok(subjectInfoService.getInvoicingSubject());
    }

    @GetMapping(value = "/get/subject/list")
    @ApiOperation(value = "获取主体信息列表" , httpMethod = "GET")
    public R<Page<GetSubjectListRes>> getSubjectList(GetSubjectListReq req){
        return R.ok(subjectInfoService.getSubjectList(req));
    }

    @GetMapping("/down/subject/xlsx")
    @ApiOperation(value = "下载主体信息表", httpMethod = "GET")
    public void downSubjectXlsx(GetSubjectListReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("主体信息表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        subjectInfoService.downSubjectXlsx(req, response);
    }

    @PostMapping(value = "/add/subject")
    @ApiOperation(value = "添加主体" , httpMethod = "POST")
    public R<Object> addSubject(@RequestBody AddSubjectReq req){
        subjectInfoService.addSubject(req);
        return R.ok();
    }

    @PutMapping(value = "/update/subject")
    @ApiOperation(value = "修改主体" , httpMethod = "PUT")
    public R<Object> updateSubject(@RequestBody UpSubjectReq req){
        subjectInfoService.updateSubject(req);
        return R.ok();
    }

    @DeleteMapping(value = "/delete/subject")
    @ApiOperation(value = "删除主体" , httpMethod = "DELETE")
    public R<Object> deleteSubject(Integer subjectId){
        subjectInfoService.deleteSubject(subjectId);
        return R.ok();
    }

    @GetMapping(value = "/get/subject/mat/data")
    @ApiOperation(value = "获取广告主报表数据" , httpMethod = "GET")
    public R<Page<GetSubjectMatDataRes>> getSubjectMatData(GetSubjectMatDataReq req){
        return R.ok(subjectInfoService.getSubjectMatData(req));
    }

    @GetMapping("/down/subject/mat/data/xlsx")
    @ApiOperation(value = "下载主体数据报表", httpMethod = "GET")
    public void downSubjectMatData(GetSubjectMatDataReq req, HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("主体数据报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        subjectInfoService.downSubjectMatData(req, response);
    }
}

