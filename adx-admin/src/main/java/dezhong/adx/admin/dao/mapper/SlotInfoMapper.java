package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.DownSlotRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelSlotReportRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetChannelSlotRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotNameRes;
import com.dezhong.adx.admin.dao.entity.SlotInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 广告位信息(SlotInfo)表数据库访问层
 *
 * @author cjf
 * @since 2021-04-19 11:55:10
 */
public interface SlotInfoMapper extends BaseMapper<SlotInfo> {

    List<GetChannelSlotRes> getChannelSlotList(Page<GetChannelSlotRes> page, @Param("req") GetChannelSlotReq req, @Param("channelId") Integer channelId);

    /**
     * 下载广告位信息。
     * @param page
     * @param req
     * @return
     */
    List<DownSlotRes> downChannelSlotList(Page<GetChannelSlotRes> page, @Param("req") DownSlotReq req);

    List<GetChannelSlotReportRes> getChannelSlotReport(Page<GetChannelSlotReportRes> page, @Param("req") GetChannelSlotReportReq req, @Param("channelId") Integer accountTypeId);

    Double getChannelDaraAllShow(@Param("req") GetChannelDataAllShowReq req, @Param("channelId") Integer channelId);

    List<SlotNameRes> getChannelSlotName(@Param("req") GetChannelSlotNameReq req);
}
