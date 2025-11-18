package com.dezhong.adx.admin.controller.module.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.AddBillUrlReq;
import com.dezhong.adx.admin.controller.bean.req.report.BillStateReq;
import com.dezhong.adx.admin.controller.bean.req.report.MediaReconciliationReq;
import com.dezhong.adx.admin.controller.bean.res.report.MediaReconciliationRes;
import com.dezhong.adx.admin.service.wrapper.report.MediaReconciliationService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

/**
 * 媒体对账控制器
 * Created by Szl on 2021/10/28 10:17
 */
@Slf4j
@RestController
@RequestMapping("report")
@Api(value = "媒体对账", tags = "媒体对账")
public class MediaReconciliationController {
    @Resource
    private MediaReconciliationService mediaReconciliationService;

    @GetMapping("/media/reconciliation/list")
    @ApiOperation(value = "对账单", httpMethod = "GET")
    public R<Page<MediaReconciliationRes>> getMediaReconciliationList(MediaReconciliationReq req) {
        return R.ok(mediaReconciliationService.getMediaReconciliationList(req));
    }


    @PutMapping(value = "/add/file/url")
    @ApiOperation(value = "上传发票", httpMethod = "PUT")
    public R<Object> uploadBillFile(@RequestBody AddBillUrlReq req) {
        mediaReconciliationService.uploadBillFile(req);
        return R.ok();
    }

    @PutMapping(value = "/reconciliation/state")
    @ApiOperation(value = "开票状态", httpMethod = "PUT")
    public R<Object> isState(@RequestBody BillStateReq req) {
        mediaReconciliationService.isState(req);
        return R.ok();
    }
}
