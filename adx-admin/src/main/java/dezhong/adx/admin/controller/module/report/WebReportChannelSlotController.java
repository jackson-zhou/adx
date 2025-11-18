package com.dezhong.adx.admin.controller.module.report;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelRealReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelDetailReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelRealReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetChannelReportRes;
import com.dezhong.adx.admin.service.wrapper.report.WebReportChannelSlotService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;


/**
 * 记录渠道广告位的真实请求个数。(WebReportChannelSlot)
 *
 * @author makejava
 * @since 2022-11-04 10:21:38
 */
@RestController
@RequestMapping("webReportChannelSlot")
@Slf4j
@Api(value = "渠道广告位真实请求数据列表", tags = "渠道广告位真实请求数据列表")
public class WebReportChannelSlotController {
    /**
     *
     */
    @Resource
    private WebReportChannelSlotService webReportChannelSlotService;


    @GetMapping("/list")
    @ApiOperation(value = "获取渠道真实请求报表", httpMethod = "GET")
    public R<Page<GetChannelRealReportRes>> getChannelRealReportList(GetChannelRealReportReq reportReq) {
        return R.ok(webReportChannelSlotService.getChannelRealReportList(reportReq));
    }


    @GetMapping("/csv")
    @ApiOperation(value = "下载渠道真实请求报表", httpMethod = "GET")
    public void downChannelRealReportList(GetChannelRealReportReq reportReq, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = webReportChannelSlotService.downChannelDetailReportList(reportReq);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("渠道真实点击报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }
}

