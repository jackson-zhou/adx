package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.ImportFielReq;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelSlotReportRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelSlotRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotNameRes;
import com.dezhong.adx.admin.dao.entity.SlotInfo;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 广告位信息(SlotInfo)表服务接口
 *
 * @author cjf
 * @since 2021-04-19 11:55:10
 */
public interface SlotInfoService extends IService<SlotInfo> {

    /**
     * 预警带 header 的广告位
     */
    void headerEarlyWarning();
    /**
     * 广告位名称列表
     *
     * @param req SlotNameRes
     * @return SlotNameRes
     */
    List<SlotNameRes> getChannelSlotName(GetChannelSlotNameReq req);

    /**
     * 添加渠道广告位
     *
     * @param req AddChannelSlotReq
     * @param channelId
     */
    Integer addChannelSlot(AddChannelSlotReq req,Integer isEnable,Integer channelId);

    /**
     * 获取渠道广告位信息
     *
     * @param slotId 广告位编号
     * @return GetChannelSlotRes
     */
    GetChannelSlotRes getChannelSlot(Integer slotId);

    /**
     * 获取广告位集合
     *
     * @param req GetChannelSlotReq
     * @return GetChannelSlotRes
     */
    Page<GetChannelSlotRes> getChannelSlotList(GetChannelSlotReq req);

    /**
     * 修改广告位信息
     *
     * @param req UpdateChannelSlotReq
     */
    void updateChannelSlot(UpdateChannelSlotReq req);

    /**
     * 获取渠道广告位报表
     *
     * @param req GetChannelSlotReportReq
     * @return GetChannelSlotReportRes
     */
    Page<GetChannelSlotReportRes> getChannelSlotReport(GetChannelSlotReportReq req);

    /**
     * 获取渠道广告位报表是否全部展示完成
     * @param req GetChannelDataAllShowReq
     * @return Double
     */
    Boolean getChannelDaraAllShow(GetChannelDataAllShowReq req);

    /**
     * 下载渠道广告位报表
     *
     * @param req GetChannelSlotReportReq
     * @return csv
     */
    String downChannelSlotReport(GetChannelSlotReportReq req);

    List<String> importChannelSlotData(ImportFielReq req);

    /**
     * 导入渠道广告位
     * @param file
     */
    void importChannelSlot(MultipartFile file);

    /**
     * 渠道广告位批量导入模板
     * @param response
     */
    void downBatchTemplate(HttpServletResponse response);

    /**
     * 下载渠道广告位
     * @param req
     * @return
     */
    String downChannelSlot(DownSlotReq req);

    List<SlotNameRes> getChannelSlotNameDim(GetChannelSlotNameDimReq req);
}
