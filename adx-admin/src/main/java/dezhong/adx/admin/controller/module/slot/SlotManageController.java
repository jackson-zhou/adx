package com.dezhong.adx.admin.controller.module.slot;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.idea.IdeaStatusReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetKnotDataReq;
import com.dezhong.adx.admin.controller.bean.req.report.LedgerBatchImportReq;
import com.dezhong.adx.admin.controller.bean.req.report.SlotAuditReq;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotManageRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotOneManageRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotFlowService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.util.List;

import static com.alibaba.druid.sql.parser.Token.LOCK;

/**
 * Created by Szl on 2021/10/12 19:58
 */
@Slf4j
@RestController
@RequestMapping("slot/flowManage")
@Api(value = "广告位管理", tags = "广告位管理")
public class SlotManageController {
    @Resource
    private SlotFlowService slotFlowService;

    @PostMapping(value = "/matchSetFlow")
    @ApiOperation(value = "流量配置", httpMethod = "POST")
    public R<Object> matchSetFlow(@RequestBody MatchSetFlowReq matchSetFlowReq){
        slotFlowService.matchSetFlow(matchSetFlowReq);
        return R.ok();
    }

    @GetMapping("/batch/temlate/xlsx")
    @ApiOperation(value = "批量导入流量模板", httpMethod = "GET")
    public void downBatchTemplate(HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("批量导入流量配置(模板)".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        slotFlowService.downBatchTemplate(response);
    }

    @PostMapping(value = "/ledger/import/data")
    @ApiOperation(value = "手动导入批量配置广告流量", httpMethod = "POST")
    public R<Object> importFlowReportData(FlowBatchImportReq req) {
        slotFlowService.importFlowReportData(req);
        return R.ok();
    }

    @PutMapping(value = "/update/matchSetFlow")
    @ApiOperation(value = "修改流量配置", httpMethod = "PUT")
    public R<Object> updateMatchSetFlow(@RequestBody UpdateMatchSetFlowReq updateMatchSetFlowReq){
        slotFlowService.updateMatchSetFlow(updateMatchSetFlowReq);
        return R.ok();
    }

    @GetMapping(value = "/slotFlowSet")
    @ApiOperation(value = "查询流量配置", httpMethod = "GET")
    public R<Page<SlotManageRes>> slotManage(SlotManageReq slotManageReq) throws ParseException {
        return R.ok(slotFlowService.slotManage(slotManageReq));
    }

    @GetMapping(value = "/slotOneFlowSet")
    @ApiOperation(value = "查询单条流量配置", httpMethod = "GET")
    public R<SlotOneManageRes> slotOneManage(SlotOneManageReq req){
        return R.ok(slotFlowService.slotOneManage(req));
    }

    @PutMapping(value = "/slot/audit")
    @ApiOperation(value = "审核", httpMethod = "PUT")
    public R<Object> slotAudit(@RequestBody List<SlotAuditReq> req){
        slotFlowService.slotAudit(req);
        return R.ok();
    }

    @PutMapping("/revise/state")
    @ApiOperation(value = "修改广告位是否删除状态", httpMethod = "PUT")
    public R<Object> reviseCreativeState(@RequestBody SlotStatusReq req){
        slotFlowService.reviseSlotState(req);
        return R.ok();
    }
}
