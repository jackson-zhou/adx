package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.SlotDspRule;
import com.dezhong.adx.rtb.dao.entity.SlotDsp;

import java.util.List;

/**
 * DSP 广告位信息(SlotDsp)表数据库访问层
 *
 * @author cjf
 * @since 2022-02-21 16:43:37
 */
public interface SlotDspMapper extends BaseMapper<SlotDsp> {


    List<SlotDspRule> selectAllSlotDspInfo();
}

