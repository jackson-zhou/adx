package com.dezhong.adx.admin.controller.module.log;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogBidRes;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidReqInfoService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;


/**
 * (LogBidReqInfo)表控制层
 *
 * @author Szl
 * @since 2022-02-22 16:06:45
 */
@RestController
@RequestMapping("logBidReqInfo")
@Api(value = "截取缺少参数信息", tags = "截取缺少参数信息")
public class LogBidReqInfoController {
    /**
     * 服务对象
     */
    @Resource
    private LogBidReqInfoService logBidReqInfoService;


    @GetMapping(value = "/get/log/bid/req/list")
    @ApiOperation(value = "获取请求日记表" , httpMethod = "GET")
    public R<Page<GetLogBidRes>> getLogBidReqList(GetLogBidReqReq req){
        return R.ok(logBidReqInfoService.getLogBidReqList(req));
    }

    @GetMapping("/get/log/bid/req/list/xlsx")
    @ApiOperation(value = "下载请求日记表", httpMethod = "GET")
    public void downLogBidReqList(HttpServletResponse response, DownLogBidReqReq req) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("请求日记表".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        logBidReqInfoService.downLogBidReqList(response, req);
    }

}

