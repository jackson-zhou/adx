package com.dezhong.adx.admin.service.wrapper.creative;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.bean.NotVerifyCreative;
import com.dezhong.adx.admin.controller.bean.req.slot.AddVerifyInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.ReviseVerifyInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotVerfyStatusListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotVerfyStatusListRes;
import com.dezhong.adx.admin.dao.entity.CreativeVerify;

import java.util.List;

/**
 * 创意审核表(CreativeVerify)表服务接口
 *
 * @author cjf
 * @since 2021-10-31 18:32:24
 */
public interface CreativeVerifyService extends IService<CreativeVerify> {

    List<NotVerifyCreative> notVerifyCreative();

    /**
     * 检查最终审核状态
     * @param creativeId 创意编号
     */
    Double checkCertStatus(Integer creativeId);

    /**
     * 添加媒体审核信息
     * @param req AddVerifyInfoReq
     */
    void addVerifyInfo(AddVerifyInfoReq req);

    /**
     * 修改媒体审核状态
     * @param req ReviseVerifyInfoReq
     */
    void reviseVerifyInfo(ReviseVerifyInfoReq req);

    /**
     * 获取媒体审核信息列表
     * @param req SlotVerfyStatusListReq
     * @return SlotVerfyStatusListRes
     */
    Page<SlotVerfyStatusListRes> getSlotVerfyStatusList(SlotVerfyStatusListReq req);
}

