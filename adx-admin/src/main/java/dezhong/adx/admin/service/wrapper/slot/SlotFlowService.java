package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.SlotAuditReq;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.DspSlotOneManageRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetSlotFlowListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotManageRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotOneManageRes;
import com.dezhong.adx.admin.dao.entity.SlotFlow;

import jakarta.servlet.http.HttpServletResponse;
import java.text.ParseException;
import java.util.List;

/**
 * 广告位流量配置(WebSlotFlow)表服务接口
 *
 * @author cjf
 * @since 2021-08-03 17:09:40
 */
public interface SlotFlowService extends IService<SlotFlow> {
    /**
     * 下载批量配置广告流量模板
     */
    void downBatchTemplate(HttpServletResponse response);
    /**
     * 手动批量导入广告流量配置
     */
    void importFlowReportData(FlowBatchImportReq req);
    /**
     * 获取广告流量自动优先级排序
     */
    Integer getSlotOrder(Integer slotId);
    /**
     * 检查每天即将过期的流量配置，并且邮件提醒
     */
    void durationOfFlow();

    /**
     * 获取所有广告配置
     */
    void getAllSlotFLow() throws Exception;

    /**
     * 获取广告位流量配置列表
     *
     * @param req GetSlotFlowListReq
     * @return GetSlotFlowListRes
     */
    Page<GetSlotFlowListRes> getSlotFLowList(GetSlotFlowListReq req);

    /**
     * 获取广告位流量配置
     *
     * @param slotId 广告位id
     * @return GetSlotFlowListRes
     */
    GetSlotFlowListRes getSlotFlow(Integer slotId);

    /**
     * 添加广告流量配置
     * @param req AddSlotFlowReq
     */
    void addSlotFlow(AddSlotFlowReq req);

    /**
     * 配置广告流量
     * @param matchSetFlowReq matchSetFlow
     */
    void matchSetFlow(MatchSetFlowReq matchSetFlowReq);

    /**
     * 配置DSP广告流量
     * @param req matchSetFlow
     */
    void matchSetFlow(DspSlotMatchSetFlowReq req);

    /**
     * 修改广告流量配置
     * @param updateMatchSetFlowReq updateMatchSetFlow
     */
    void updateMatchSetFlow(UpdateMatchSetFlowReq updateMatchSetFlowReq);

    /**
     * 查询广告管理
     */
    Page<SlotManageRes> slotManage(SlotManageReq slotManageReq) throws ParseException;

    /**
     * 查询单个广告管理
     */
    SlotOneManageRes slotOneManage(SlotOneManageReq req);

    /**
     * 查询单个DSP广告位管理
     * @param req
     * @return
     */
    DspSlotOneManageRes slotOneManage(DspSlotOneManageReq req);

    /**
     * 广告位审核
     */
    void slotAudit(List<SlotAuditReq> req);

    /**
     * 广告位删除与否
     * @param req
     */
    void reviseSlotState(SlotStatusReq req);
}
