package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneSlotPlanRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetPlanNameIdRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotPlanListRes;
import com.dezhong.adx.admin.dao.entity.SlotPlan;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 广告计划表(SlotPlan)表服务接口
 *
 * @author Szl
 * @since 2021-10-28 19:27:24
 */
public interface SlotPlanService extends IService<SlotPlan> {
    /**
     *创建广告计划
     * @param req AddSlotPlanReq
     */
    void addSlotPlan(AddSlotPlanReq req);

    /**
     * 获取 广告计划 列表
     * @return GetSlotPlanListRes
     */
    Page<GetSlotPlanListRes> getSlotPlanList(GetSlotPlanListReq req);

    /**
     * 获取单条 广告计划 数据
     */
    GetOneSlotPlanRes getOneSlotPlan(GetOneSlotPlanReq req);

    /**
     * 下载广告计划列表
     * @param req GetSlotPlanListReq
     * @param response downSlotPlanList
     */
    void downSlotPlanList(DownSlotPlanListReq req, HttpServletResponse response);

    /**
     * 根据编号修改广告计划
     * @param req UpdateSlotPlanReq
     */
    void updateOneSlotPlan(UpdateSlotPlanReq req);

    /**
     * 获取广告计划名称编号
     */
    List<GetPlanNameIdRes> getPlanNameId();

    /**
     * 修改广告计划 的状体 状态（0-暂停 1-开启 2-删除）
     * @param req UpdatePlanStateReq
     */
    void updatePlanState(UpdatePlanStateReq req);
}

