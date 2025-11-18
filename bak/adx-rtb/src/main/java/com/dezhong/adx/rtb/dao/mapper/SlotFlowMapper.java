package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.dao.entity.SlotFlow;

import java.util.List;


/**
 * 广告位流量配置(WebSlotFlow)表数据库访问层
 *
 * @author makejava
 * @since 2021-04-05 17:29:45
 */
public interface SlotFlowMapper extends BaseMapper<SlotFlow> {

    List<Slot> selectAllSlotInfo();
    /** 获取所以配置信息，包含没有启动配置 */
    List<Slot> selectAllSlot();
}
