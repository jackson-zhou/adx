//package com.dezhong.adx.admin.service.impl.creative;
//
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//import com.dezhong.adx.admin.controller.bean.res.slot.SlotTemplateRes;
//import com.dezhong.adx.admin.dao.entity.SlotTemplate;
//import com.dezhong.adx.admin.dao.mapper.SlotTemplateMapper;
//import com.dezhong.adx.admin.service.wrapper.creative.SlotTemplateService;
//import com.dezhong.adx.admin.util.BeanUtil;
//import org.springframework.stereotype.Service;
//
//import jakarta.annotation.Resource;
//import java.util.List;
//
///**
// * 广告位模板规格(SlotTemplate)表服务实现类
// *
// * @author cjf
// * @since 2021-10-28 12:08:58
// */
//@Service
//public class SlotTemplateServiceImpl extends ServiceImpl<SlotTemplateMapper, SlotTemplate> implements SlotTemplateService {
//    @Resource
//    private SlotTemplateMapper slotTemplateMapper;
//
//    /**
//     * 获取创意模板表
//     * @return SlotTemplateRes
//     */
//    @Override
//    public List<SlotTemplateRes> getSlotTemplateList() {
//        return BeanUtil.copyList(slotTemplateMapper.selectList(null) , SlotTemplateRes.class);  //查询出全部穿衣模板
//    }
//}
