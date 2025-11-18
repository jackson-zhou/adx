package com.dezhong.adx.admin.controller.module.slot;



import com.dezhong.adx.admin.controller.bean.res.slot.SlotTemplateRes;
import com.dezhong.adx.admin.service.wrapper.slot.SlotTemplateService;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;


/**
 * 广告位模板规格(SlotTemplate)表控制层
 *
 * @author Szl
 * @since 2021-11-01 14:43:57
 */
@Slf4j
@RestController
@RequestMapping("slotTemplate")
@Api(value = "获取创意模板", tags = "获取创意模板")
public class SlotTemplateController {
    /**
     * 服务对象
     */
    @Resource
    private SlotTemplateService slotTemplateService;

    @GetMapping(value = "/slot/template/list")
    @ApiOperation(value = "获取创意模板" , httpMethod = "GET")
    public R<List<SlotTemplateRes>> getSlotTemplateList(){
        return R.ok(slotTemplateService.getSlotTemplateList());
    }

//    @GetMapping(value = "/slot/template/list")
//    @ApiOperation(value = "根据编号获取尺寸" , httpMethod = "GET")
//    public R<SlotTemplateLimitRes> getSlotTemplateLimit(SlotTemplateLimitReq req){
//        return R.ok(slotTemplateService.getSlotTemplateLimit(req));
//    }
}

