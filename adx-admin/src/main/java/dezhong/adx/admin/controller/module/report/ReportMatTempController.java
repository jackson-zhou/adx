package com.dezhong.adx.admin.controller.module.report;



import com.dezhong.adx.admin.service.wrapper.report.ReportMatTempService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;


/**
 * 后台报表信息(ReportMatTemp)表控制层
 *
 * @author Szl
 * @since 2022-05-25 20:10:52
 */
@RestController
@RequestMapping("reportMatTemp")
public class ReportMatTempController {
    /**
     * 服务对象
     */
    @Resource
    private ReportMatTempService reportMatTempService;

}

