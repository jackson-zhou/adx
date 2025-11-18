package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.DspSlotOneManageReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetSlotFlowListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotManageReq;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotOneManageReq;
import com.dezhong.adx.admin.controller.bean.res.slot.*;
import com.dezhong.adx.admin.dao.entity.SlotFlow;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 广告位流量配置(WebSlotFlow)表数据库访问层
 *
 * @author cjf
 * @since 2021-08-03 17:09:40
 */
public interface SlotFlowMapper extends BaseMapper<SlotFlow> {

    List<GetSlotFlowListRes> getSlotFlowList(Page<GetSlotFlowListRes> page, @Param("req") GetSlotFlowListReq req);

    List<SlotManageRes> slotManage(Page<SlotManageRes> page, @Param("req") SlotManageReq req);

    SlotOneManageRes slotOneManage(@Param("req") SlotOneManageReq req);

    DspSlotOneManageRes dspSlotOneManage(@Param("req") DspSlotOneManageReq req);

    List<SlotOneFlowSetRes> SlotOneFlowSet(@Param("req") SlotOneManageReq req);

    List<DspSlotOneFlowSetRes> dspSlotOneFlowSet(@Param("req") DspSlotOneManageReq req);

    List<MatchingTrafficSetRes> matchingTrafficSet(@Param("timeHour") Integer timeHour);

    List<MatchingTrafficSetRes> matchingTrafficSetDsp(@Param("timeHour") Integer timeHour);

    Integer getSlotOrder(@Param("slotId") Integer slotId);

    Integer updateFlowDeliveryStatus(@Param("slotIdList") List<Integer> slotIdList);

    /**
     * 停放广告位
     */
    Integer updateFlowStopStatus(@Param("dspSlotIds") String dspSlotIds, String slotId);


    /**
     * 暂停广告位
     *
     * @param reason     原因
     * @param dspSlotIds dsp广告位id
     * @param slotId     渠道广告位id
     * @return 次数
     */
    Integer updateStopStatus(@Param("reason") String reason, @Param("dspSlotId") Integer dspSlotIds, @Param("slotId") Integer slotId);
}
