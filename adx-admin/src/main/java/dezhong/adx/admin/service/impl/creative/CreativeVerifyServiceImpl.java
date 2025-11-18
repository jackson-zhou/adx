package com.dezhong.adx.admin.service.impl.creative;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.NotVerifyCreative;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.AddVerifyInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.ReviseVerifyInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotVerfyStatusListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotVerfyStatusListRes;
import com.dezhong.adx.admin.dao.entity.CreativeVerify;
import com.dezhong.adx.admin.dao.mapper.CreativeVerifyMapper;
import com.dezhong.adx.admin.service.helper.UpdateCreativeStates;
import com.dezhong.adx.admin.service.wrapper.creative.CreativeVerifyService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 创意审核表(CreativeVerify)表服务实现类
 *
 * @author cjf
 * @since 2021-10-31 18:32:24
 */
@Service
public class CreativeVerifyServiceImpl extends ServiceImpl<CreativeVerifyMapper, CreativeVerify> implements CreativeVerifyService {

    @Override
    public List<NotVerifyCreative> notVerifyCreative() {
        return getBaseMapper().notVerifyCreative();
    }

    @Override
    public Double checkCertStatus(Integer creativeId) {
        return getBaseMapper().checkCertStatus(creativeId);
    }

    @Resource
    CreativeVerifyMapper creativeVerifyMapper;

    @Resource
    UpdateCreativeStates updateCreativeStates;

    /**
     * 添加媒体审核信息
     * @param req AddVerifyInfoReq
     */
    @Override
    public void addVerifyInfo(AddVerifyInfoReq req) {
        try {
            //通过 BeanUtil.copyProperties 方法将 req 中与 CreativeVerify 同名的属性名称 映射
            CreativeVerify creativeVerify = BeanUtil.copyProperties(req , CreativeVerify.class);
            //执行添加
            creativeVerifyMapper.insert(creativeVerify);
            //执行更行 创意审核的第三方 审核状态
            updateCreativeStates.updateVerifyInfo(req.getCreativeId());
        }catch (Exception e){
            //捕获异常
            throw new ServiceException(SystemErrorEnum.ADD_VERIFY_INFO,e);
        }
    }

    /**
     * 修改媒体审核
     * @param req ReviseVerifyInfoReq
     */
    @Override
    public void reviseVerifyInfo(ReviseVerifyInfoReq req) {
        try {
            //通过 BeanUtil.copyProperties 方法将 req 中与 CreativeVerify 同名的属性名称 映射
            CreativeVerify creativeVerify = BeanUtil.copyProperties(req , CreativeVerify.class);
            //根据编号执行修改
            creativeVerifyMapper.updateById(creativeVerify);
            //执行更行 创意审核的第三方 审核状态
            updateCreativeStates.updateVerifyInfo(req.getCreativeId());
        }catch (Exception e){
            //捕获异常
            throw new ServiceException(SystemErrorEnum.REVISE_VERIFY_INFO,e);
        }
    }

    /**
     * 获取媒体审核信息
     * @param req SlotVerfyStatusListReq
     * @return SlotVerfyStatusListRes
     */
    @Override
    public Page<SlotVerfyStatusListRes> getSlotVerfyStatusList(SlotVerfyStatusListReq req) {
        try{
            Page<SlotVerfyStatusListRes> page = req.getPage(new Page<>() , "wcv.last_update_time");
            return page.setRecords(creativeVerifyMapper.getSlotVerfyStatusList(page , req));
        }catch (Exception e){
            //捕获异常
            throw new ServiceException(SystemErrorEnum.GET_SLOT_VERFY_STATUS_LIST,e);
        }
    }
}

