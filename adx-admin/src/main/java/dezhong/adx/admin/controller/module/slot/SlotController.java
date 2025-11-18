package com.dezhong.adx.admin.controller.module.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.ImportFielReq;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelSlotReportRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelSlotRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotNameRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * @author by cjf on 2021/04/19.
 */
@Slf4j
@RestController
@RequestMapping("slot")
@Api(value = "广告位管理", tags = "广告位管理")
public class SlotController {

    @Resource
    private SlotInfoService slotInfoService;

    @GetMapping(value = "/channel/name")
    @ApiOperation(value = "获取渠道广告位名称", httpMethod = "GET")
    public R<List<SlotNameRes>> getChannelSlotName(GetChannelSlotNameReq req) {
        return R.ok(slotInfoService.getChannelSlotName(req));
    }
    @GetMapping(value = "/channel/dim")
    @ApiOperation(value = "获取渠道广告位名称 模糊搜索", httpMethod = "GET")
    public R<List<SlotNameRes>> getChannelSlotName(GetChannelSlotNameDimReq req) {
        return R.ok(slotInfoService.getChannelSlotNameDim(req));
    }

    @PostMapping("add/channel")
    @ApiOperation(value = "添加渠道广告位", httpMethod = "POST")
    public R<Object> addChannelSlot(@RequestBody AddChannelSlotReq req) {
        slotInfoService.addChannelSlot(req, 2, null);
        return R.ok();
    }

    @GetMapping("channel")
    @ApiOperation(value = "获取渠道广告位", httpMethod = "GET")
    public R<GetChannelSlotRes> getChannelSlot(@RequestParam Integer slotId) {
        return R.ok(slotInfoService.getChannelSlot(slotId));
    }


    @GetMapping("channel/list")
    @ApiOperation(value = "获取渠道广告位列表", httpMethod = "GET")
    public R<Page<GetChannelSlotRes>> getChannelSlotList(GetChannelSlotReq req) {
        return R.ok(slotInfoService.getChannelSlotList(req));
    }

    @PutMapping("channel")
    @ApiOperation(value = "修改渠道广告位", httpMethod = "PUT")
    public R<Object> updateChannelSlot(@RequestBody UpdateChannelSlotReq req) {
        slotInfoService.updateChannelSlot(req);
        return R.ok();
    }

    @PostMapping("channel/import")
    @ApiOperation(value = "导入创建渠道广告位", httpMethod = "POST")
    public R<List<String>> importChannelSlotData(ImportFielReq req) {
        return R.ok(slotInfoService.importChannelSlotData(req));
    }

    @GetMapping("channel/report")
    @ApiOperation(value = "获取渠道广告位报表", httpMethod = "GET")
    public R<Page<GetChannelSlotReportRes>> getChannelSlotReport(GetChannelSlotReportReq req) {
        return R.ok(slotInfoService.getChannelSlotReport(req));
    }

    @GetMapping("channel/report/data/all/show")
    @ApiOperation(value = "获取渠道广告位报表是否全部结算完成", httpMethod = "GET")
    public R<Boolean> getChannelDaraAllShow(GetChannelDataAllShowReq req) {
        return R.ok(slotInfoService.getChannelDaraAllShow(req));
    }

    @GetMapping("channel/report/csv")
    @ApiOperation(value = "下载渠道广告位报表", httpMethod = "GET")
    public void downChannelSlotReport(GetChannelSlotReportReq req, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = slotInfoService.downChannelSlotReport(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("广告位报表").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }

    // 批量导入渠道广告位
    @PostMapping("import")
    @ApiOperation(value = "批量导入创建渠道广告位", httpMethod = "POST")
    public R<List<String>> importChannelSlot(MultipartFile file) {
        try {
            slotInfoService.importChannelSlot(file);
        } catch (Exception e){
            return R.failed(e.getMessage());
        }
        return R.ok();
    }


    @GetMapping("template")
    @ApiOperation(value = "获取批量创建渠道广告位的模板", httpMethod = "GET")
    public void downBatchTemplate(HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("批量导入渠道广告位(模板)".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        slotInfoService.downBatchTemplate(response);
    }


    // 下载渠道广告位
    @GetMapping("channel/csv")
    @ApiOperation(value = "下载渠道广告位", httpMethod = "GET")
    public void downSlot(DownSlotReq req, HttpServletResponse response) {
        try {
            response.setCharacterEncoding("gbk");
            response.setContentType("application/csv;charset=gbk");
            String content = slotInfoService.downChannelSlot(req);
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + new String(("广告位信息").getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".csv\"");
            response.getWriter().print(content);
        } catch (Exception e) {
            log.error("Export csv error!!!", e);
        }
    }
}
