package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.index.SlotPlanCreative;
import com.dezhong.adx.rtb.dao.entity.SlotPlan;

import java.util.List;

/**
 * 广告计划表(SlotPlan)表数据库访问层
 *
 * @author cjf
 * @since 2021-11-30 17:02:12
 */
public interface SlotPlanMapper extends BaseMapper<SlotPlan> {

    List<SlotPlanCreative> selectAllSlotPlan();
}

