package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotTemplateLimitReq;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotTemplateLimitRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotTemplateRes;
import com.dezhong.adx.admin.dao.entity.SlotTemplate;

import java.util.List;

/**
 * 广告位模板规格(SlotTemplate)表服务接口
 *
 * @author cjf
 * @since 2021-10-28 12:08:58
 */
public interface SlotTemplateService extends IService<SlotTemplate> {
    /**
     * 获取创意模板表
     * @return SlotTemplateRes
     */
    List<SlotTemplateRes> getSlotTemplateList();

    /**
     * 根据编号获取尺寸
     * @param req SlotTemplateLimitReq
     * @return SlotTemplateLimitRes
     */
//    SlotTemplateLimitRes getSlotTemplateLimit(SlotTemplateLimitReq req);
}

