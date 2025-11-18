package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotVerfyStatusListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotVerfyStatusListRes;
import com.dezhong.adx.admin.bean.NotVerifyCreative;
import com.dezhong.adx.admin.dao.entity.CreativeVerify;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 创意审核表(CreativeVerify)表数据库访问层
 *
 * @author cjf
 * @since 2021-10-31 18:32:24
 */
public interface CreativeVerifyMapper extends BaseMapper<CreativeVerify> {

    List<NotVerifyCreative> notVerifyCreative();

    Double checkCertStatus(@Param("creativeId") Integer creativeId);

    /**
     *获取媒体审核信息列表
     * @param page SlotVerfyStatusListRes
     * @param req SlotVerfyStatusListReq
     * @return SlotVerfyStatusListRes
     */
    List<SlotVerfyStatusListRes> getSlotVerfyStatusList(Page<SlotVerfyStatusListRes> page , @Param("req") SlotVerfyStatusListReq req);
}

