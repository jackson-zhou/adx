package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.CreativeStatusReq;
import com.dezhong.adx.admin.controller.bean.req.slot.DownCreativeListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetCreativeListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetNoeCreativeReq;
import com.dezhong.adx.admin.controller.bean.res.slot.CreativeStatusRes;
import com.dezhong.adx.admin.controller.bean.res.slot.DownCreativeListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCreativeListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetNoeCreativeRes;
import com.dezhong.adx.admin.dao.entity.Creative;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 创意信息表(Creative)表数据库访问层
 *
 * @author cjf
 * @since 2021-10-18 14:11:53
 */
public interface CreativeMapper extends BaseMapper<Creative> {

    /**
     * 获取创意列表
     * @param page GetCreativeListRes
     * @param req GetCreativeListReq
     * @return GetCreativeListRes
     */
    List<GetCreativeListRes> getCreativeList(Page<GetCreativeListRes> page , @Param("req") GetCreativeListReq req);

    /**
     * 下载创意报表
     * @param req DownCreativeListReq
     * @return DownCreativeListRes
     */
    List<DownCreativeListRes> downSlotCreativeList(@Param("req") DownCreativeListReq req);

    /**
     * 查询创意审核列表
     * @param page CreativeStatusRes
     * @param req CreativeStatusReq
     * @return CreativeStatusRes
     */
    List<CreativeStatusRes> creativeStatusList(Page<CreativeStatusRes> page, @Param("req") CreativeStatusReq req);

    /**
     * 根据创意编号获取数据创意编号的数据
     * @param req GetNoeCreativeReq
     * @return GetNoeCreativeRes
     */
    GetNoeCreativeRes getOneCreative(@Param("req") GetNoeCreativeReq req);

    Integer checkCreativeExists(@Param("crmd5") String crmd5, @Param("slotId") Integer slotId,@Param("dspSlotId") Integer dspSlotId);
}

