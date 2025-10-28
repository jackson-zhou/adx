package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.GetDspSlotInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetTagReq;
import com.dezhong.adx.admin.controller.bean.req.slot.SlotDspNameReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspSlotInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneDspInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotDspNameRes;
import com.dezhong.adx.admin.dao.entity.SlotDsp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * DSP 广告位信息(WebSlotDsp)表数据库访问层
 *
 * @author cjf
 * @since 2021-08-09 17:23:36
 */
public interface SlotDspMapper extends BaseMapper<SlotDsp> {

    /**
     * 查询广告管理ID列表
     * @param page Page<GetDspSlotInfoRes>
     * @param req GetDspSlotInfoReq
     * @return List<GetDspSlotInfoRes>
     */
    List<GetDspSlotInfoRes> getDspSlotList(Page<GetDspSlotInfoRes> page , @Param("req") GetDspSlotInfoReq req);

    /**
     * 根据ID查询单个dsp广告信息
     * @param dspSlotId Integer
     * @return GetOneDspInfoRes
     */
    GetOneDspInfoRes getOneDspInfo(@Param("dspSlotId") Integer dspSlotId);


    /**
     * 根据ID查询单个dsp广告信息  DSP类型为CPD
     * */
    List<SlotDspNameRes> getCpdDspSlotName(@Param("dspId") Integer dspId);

    /**
     * 查询DSP广告位配置过的所有标签。
     * @return
     */
    List<String> selectDspSlotTagList(@Param("req") GetTagReq req);


    List<SlotDsp> getDspSlotName(@Param("req") SlotDspNameReq req);
}
