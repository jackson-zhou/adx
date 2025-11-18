package com.dezhong.adx.admin.controller.module.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspSlotInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneDspInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SingleDspRes;
import com.dezhong.adx.admin.service.wrapper.slot.DspService;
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
 * Created by Szl on 2021/10/9 16:03
 */
@Slf4j
@RestController
@RequestMapping("Dsp")
@Api(value = "后端Dsp管理", tags = "后端Dsp管理")
public class DspController {
    @Resource
    private DspService dspService;

    @PutMapping(value = "/updateDsp")
    @ApiOperation(value = "修改Dsp公司信息" , httpMethod = "PUT")
    public R<Object> updateDspInfo(@RequestBody UpdateDspReq updateDspReq){
        dspService.updateDspInfo(updateDspReq);
        return R.ok();
    }

    @GetMapping(value = "/getSingleDsp")
    @ApiOperation(value = "根据ID查询Dsp公司信息", httpMethod = "GET")
    public R<SingleDspRes> getDspInfo(Integer DspId){
        return R.ok(dspService.getDspInfo(DspId));
    }

    @GetMapping(value = "/getDsp")
    @ApiOperation(value = "查询Dsp公司信息", httpMethod = "GET")
    public R<Page<GetDspInfoRes>> getDspInfoList(GetDspInfoReq getDspInfoReq){
        return R.ok(dspService.getDspInfoList(getDspInfoReq));
    }


    @PostMapping(value = "/appDsp")
    @ApiOperation(value = "添加Dsp公司信息", httpMethod = "POST")
    public R<Object> addDspInfo(@RequestBody AddDspReq addDspReq){
        dspService.addDspInfo(addDspReq);
        return R.ok();
    }

    @GetMapping(value = "/getTagList")
    @ApiOperation(value = "查询查询标签集合", httpMethod = "GET")
    public R<List<String>> getDspSlotTagList(GetTagReq req){
        return R.ok(dspService.getDspSlotTagList(req));
    }

    /**
     * 广告位ID管理
     * @param getDspSlotInfoReq getDspSlotList
     * @return GetDspSlotInfoRes
     */

    @GetMapping(value = "/getDspSlot")
    @ApiOperation(value = "查询DSP广告位", httpMethod = "GET")
    public R<Page<GetDspSlotInfoRes>> getDspSlotList(GetDspSlotInfoReq getDspSlotInfoReq){
        return R.ok(dspService.getDspSlotList(getDspSlotInfoReq));
    }

    /**
     * 根据ID查询单个dsp广告信息
     * @param dspSlotId getOneDspInfo
     * @return GetOneDspInfoRes
     */
    @GetMapping(value = "/getOnDspSlot")
    @ApiOperation(value = "根据id查询DSP广告位", httpMethod = "GET")
    public R<GetOneDspInfoRes> getOneDspInfo(Integer dspSlotId){
        return R.ok(dspService.getOneDspInfo(dspSlotId));
    }

    /**
     * 创建DSP
     * @param addDspSlotInfoReq addDspSlotInfo
     * @return Object
     */
    @PostMapping(value = "/addDspSlot")
    @ApiOperation(value = "添加DSP广告位", httpMethod = "POST")
    public R<Object> addDspSlotInfo(@RequestBody AddDspSlotInfoReq addDspSlotInfoReq){
        dspService.addDspSlotInfo(addDspSlotInfoReq);
        return R.ok();
    }


    @PutMapping(value = "/updateDspSlot")
    @ApiOperation(value = "修改DSP广告位", httpMethod = "PUT")
    public R<Object> updateDspSlotInfo(@RequestBody UpdateDspSlotInfoReq updateDspSlotInfoReq){
        dspService.updateDspSlotInfo(updateDspSlotInfoReq);
        return R.ok();
    }

    @DeleteMapping(value = "/delete/Dsp/flow")
    @ApiOperation(value = "删除已匹配媒体", httpMethod = "DELETE")
    public R<Object> deleteDspFlowInfo(@RequestBody DeleteFlowsReq deleteFlowsReq){
        dspService.deleteDspFlowInfo(deleteFlowsReq);
        return R.ok();
    }

    @PutMapping(value = "/revise/dsp/state")
    @ApiOperation(value = "修改DSP状态", httpMethod = "PUT")
    public R<Object> reviseDspState(@RequestBody ReviseDspState reviseDspState){
        dspService.reviseDspState(reviseDspState);
        return R.ok();
    }

    // 批量导入DSP广告位
    @PostMapping("/importDspSlot")
    @ApiOperation(value = "批量导入创建DSP广告位", httpMethod = "POST")
    public R<List<String>> importDspSlot(MultipartFile file) {
        dspService.importDspSlot(file);
        return R.ok();
    }

    @GetMapping("/slot/template")
    @ApiOperation(value = "获取批量创建DSP广告位的模板", httpMethod = "GET")
    public void downBatchTemplate(HttpServletResponse response) {
        response.setContentType("application/vnd.ms-excel;charset=utf-8");
        response.setContentType("application/xlsx");// 设置输出格式头信息
        response.addHeader("Content-Disposition", "attachment; filename=" + new String("批量导入DSP广告位(模板)".getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1) + ".xlsx");
        dspService.downBatchTemplate(response);
    }
}
