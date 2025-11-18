package com.dezhong.adx.admin.controller.module.report;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetDspReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportSecondhandReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetDspReportRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportSecondhandRes;
import com.dezhong.adx.admin.service.wrapper.report.ReportSecondhandService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;


/**
 * 秒针过滤统计表(ReportSecondhand)表控制层
 *
 * @author Szl
 * @since 2022-08-11 16:42:52
 */
@Slf4j
@RestController
@RequestMapping("reportSecondhand")
@Api(value = "秒针管理", tags = "秒针管理")
public class ReportSecondhandController {
    /**
     * 服务对象
     */
    @Resource
    private ReportSecondhandService reportSecondhandService;

    @GetMapping("/secondhand/list")
    @ApiOperation(value = "获取秒针数据", httpMethod = "GET")
    public R<Page<GetReportSecondhandRes>> getReportSecondhand(GetReportSecondhandReq req) {
        return R.ok(reportSecondhandService.getReportSecondhand(req));
    }
}

