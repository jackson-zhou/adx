package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotDspNameReq;
import com.dezhong.adx.admin.controller.bean.res.slot.RouteAddressRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotDspNameRes;
import com.dezhong.adx.admin.dao.entity.SlotDsp;

import java.util.List;

/**
 * DSP 广告位信息(WebSlotDsp)表服务接口
 *
 * @author cjf
 * @since 2021-08-09 17:23:39
 */
public interface SlotDspService extends IService<SlotDsp> {

    /**
     * 获取DSP广告位名称
     *
     * @param req SlotDspNameReq
     * @return SlotDspNameRes
     */
    List<SlotDspNameRes> getDspSlotName(SlotDspNameReq req);


    /**
     * 件获取 slotdsp 的name 与 编号
     *
     * @return SlotDspNameRes
     */
    List<SlotDspNameRes> getNotWhereDspSlotName(Integer dspId);

    /**
     * 获取dsp类型为Cpd的广告位名称。
     */
    List<SlotDspNameRes> getCpdDspSlotName(Integer dspId);

    /**
     * 获取服务器路由地址
     *
     * @return RouteAddressRes
     */
    List<RouteAddressRes> getRouteAddress();

    /**
     * 根据DSP名称模糊查询DSP列表。
     * @param name
     * @return
     */
    List<SlotDspNameRes> getDspSlotNameDimList(String name);
}
