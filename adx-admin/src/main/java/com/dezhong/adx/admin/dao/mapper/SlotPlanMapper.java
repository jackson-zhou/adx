package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.DownSlotPlanListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetOneSlotPlanReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetSlotPlanListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.DownSlotPlanListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneSlotPlanRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotPlanListRes;
import com.dezhong.adx.admin.dao.entity.SlotPlan;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 广告计划表(SlotPlan)表数据库访问层
 *
 * @author Szl
 * @since 2021-10-28 19:27:24
 */
public interface SlotPlanMapper extends BaseMapper<SlotPlan> {
    /**
     * 获取 广告计划 列表
     * @param page GetSlotPlanListRes
     * @param req GetSlotPlanListReq
     * @return GetSlotPlanListRes
     */
    List<GetSlotPlanListRes> getSlotPlanList(Page<GetSlotPlanListRes> page, @Param("req") GetSlotPlanListReq req);

    /**
     * 获取 单挑广告计划 数据
     * @param req GetOneSlotPlanReq
     * @return GetOneSlotPlanRes
     */
    GetOneSlotPlanRes getOneSlotPlan(@Param("req") GetOneSlotPlanReq req);

    /**
     * 下载广告计划列表
     * @param req DownSlotPlanListReq
     * @return DownSlotPlanListRes
     */
    List<DownSlotPlanListRes> downSlotPlanList(@Param("req") DownSlotPlanListReq req);

}

