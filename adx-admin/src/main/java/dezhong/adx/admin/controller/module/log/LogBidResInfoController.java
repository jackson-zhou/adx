package com.dezhong.adx.admin.controller.module.log;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidResReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetDspDataProReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidResReq;
import com.dezhong.adx.admin.controller.bean.res.log.GetDataViewRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetDspDataProRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogResBidRes;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidResInfoService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;


/**
 * (LogBidResInfo)表控制层
 *
 * @author Szl
 * @since 2022-03-30 09:51:58
 */
@RestController
@RequestMapping("logBidResInfo")
@Api(value = "截取响应信息", tags = "截取响应信息")
public class LogBidResInfoController {
    /**
     * 服务对象
     */
    @Resource
    private LogBidResInfoService logBidResInfoService;

    @GetMapping(value = "/get/log/bid/res/list")
    @ApiOperation(value = "获取响应日记表" , httpMethod = "GET")
    public R<Page<GetLogResBidRes>> getLogBidResList(GetLogBidResReq req){
        return R.ok(logBidResInfoService.getLogBidResList(req));
    }

    @GetMapping("/get/log/bid/res/list/xlsx")
    @ApiOperation(value = "下载响应日记表", httpMethod = "GET")
    public void downLogBidResList(HttpServletResponse response, DownLogBidResReq req) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("响应日记表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        logBidResInfoService.downLogBidResList(response, req);
    }

    @GetMapping(value = "data/view/list")
    @ApiOperation(value = "获取响应日记数据展示列表" , httpMethod = "GET")
    public R<Page<GetDataViewRes>> getDataViewList(GetLogBidResReq req){
        return R.ok(logBidResInfoService.getDataViewList(req));
    }

    @GetMapping(value = "dsp/data/por")
    @ApiOperation(value = "获取预算占比比例表" , httpMethod = "GET")
    public R<List<GetDspDataProRes>> getDspDataPro(GetDspDataProReq req){
        return R.ok(logBidResInfoService.getDspDataPro(req));
    }

    @GetMapping("dsp/data/por/excel")
    @ApiOperation(value = "下载预算占比比例表", httpMethod = "GET")
    public void downDspDataPro(HttpServletResponse response, GetDspDataProReq req) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("获取预算占比比例表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        logBidResInfoService.downDspDataPro(response, req);
    }

    @GetMapping("view/excel")
    @ApiOperation(value = "下载响应数据展示列表", httpMethod = "GET")
    public void downViewList(HttpServletResponse response, GetLogBidResReq req) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("响应数据展示表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        logBidResInfoService.downViewList(response, req);
    }

}

