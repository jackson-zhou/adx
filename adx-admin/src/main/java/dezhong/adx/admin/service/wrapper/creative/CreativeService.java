package com.dezhong.adx.admin.service.wrapper.creative;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.CreativeStatusRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCreativeListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetNoeCreativeRes;
import com.dezhong.adx.admin.dao.entity.Creative;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 创意信息表(Creative)表服务接口
 *
 * @author cjf
 * @since 2021-10-18 14:11:54
 */
public interface CreativeService extends IService<Creative> {
    /**
     * 数据源：ADX-CPM-RTB 系统提交到 reids
     * 检查是否有DSP创意要提交审核
     */
    void pushDspCreative();
    /**
     * 检查创意是否要推送给渠道审核
     */
    void checkCreativePush();
    /**
     * 检查创意渠道审核状态
     */
    void checkCreativeStatus();

    /**
     *
     * @param reqs AddCreativeReq
     */
    void addCreative(List<AddCreativeReq> reqs);

    /**
     * 获取创意广告列表
     * @param req GetCreativeListReq
     * @return GetCreativeListRes
     */
    Page<GetCreativeListRes> getCreativeList(GetCreativeListReq req);

    /**
     * 下载创意广告报表
     * @param req DownCreativeListReq
     * @param response downSlotCreativeList
     */
    void downSlotCreativeList(DownCreativeListReq req, HttpServletResponse response);

    /**
     * 根据编号获取数据
     * @param req GetCreativeListReq
     * @return GetNoeCreativeRes
     */
    GetNoeCreativeRes getOneCreative(GetNoeCreativeReq req);

    /**
     * 根据编号修改 创意广告信息
     * @param req ReviseCreativeReq
     */
    void reviseCreative(ReviseCreativeReq req);

    /**
     * 根据编号修改 创意状态
     * @param req ReviseCreativeStateReq
     */
    void reviseCreativeState(ReviseCreativeStateReq req);

    /**
     * 获取创意审核列表
     * @param req CreativeStatusReq
     * @return CreativeStatusRes
     */
    Page<CreativeStatusRes> creativeStatusList(CreativeStatusReq req);

    /**
     * 修改管理员的审核
     * @param req ReviseCreativeReviewReq
     */
    void reviseCreativeReview(ReviseCreativeReviewReq req);
}

