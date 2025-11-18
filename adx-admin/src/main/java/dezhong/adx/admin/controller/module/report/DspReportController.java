package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.DauInspectionReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetDspReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.DauInspectionRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetDspReportRes;
import com.dezhong.adx.admin.service.wrapper.report.DspReportService;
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
 * DSP 报表
 *
 * @author by cjf on 2021/09/01.
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "后端DSP 报表", tags = "后端DSP 报表")
public class DspReportController {

    @Resource
    private DspReportService dspReportService;

    @GetMapping("/dsp/list")
    @ApiOperation(value = "获取DSP报表", httpMethod = "GET")
    public R<Page<GetDspReportRes>> getDspReportList(GetDspReportReq reportReq) {
        return R.ok(dspReportService.getDspReportList(reportReq));
    }

    @GetMapping("/dsp/list/csv")
    @ApiOperation(value = "下载DSP报表", httpMethod = "GET")
    public void downDspReportList(GetDspReportReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = dspReportService.downDspReportList(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("DSP报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    /**
     * 下载DSO报表
     * @param response HttpServletResponse
     * @param reportReq GetDspReportReq
     */
    @GetMapping("/dsp/list/xlsx")
    @ApiOperation(value = "下载DSP报表", httpMethod = "GET")
    public void downDspReportListInfo(HttpServletResponse response , GetDspReportReq reportReq){
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" +new String("DSP报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)+ ".xlsx");
        dspReportService.downDspReportListInfo(response , reportReq);
    }


    /**
     * 下载DSO报表
     * @param response HttpServletResponse
     * @param reportReq GetDspReportReq
     */
    @GetMapping("/dsp/list/xlsx2")
    @ApiOperation(value = "下载DSP报表", httpMethod = "GET")
    public void downDspReportListInfo2(HttpServletResponse response , GetDspReportReq reportReq){
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" +new String("DSP报表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)+ ".xlsx");
        dspReportService.downDspReportListInfo2(response , reportReq);
    }



    @GetMapping("/dsp/dau/inspect")
    @ApiOperation(value = "DAU检查", httpMethod = "GET")
    public R<DauInspectionRes> dauInspect(DauInspectionReq req) {
        try {
            return R.ok(dspReportService.dauInspect(req));
        } catch (Exception e) {
            e.printStackTrace();
            return R.failed(-1,e.getMessage());
        }
    }

}
