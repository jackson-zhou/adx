package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.LogErrAdWidthHighSlotTotal;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordReq;
import com.dezhong.adx.admin.dao.entity.LogErrAdWidthHigh;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/3/17
 */
public interface LogErrAdWidthHighMapper extends BaseMapper<LogErrAdWidthHigh> {
    Long getTotalByDateTime(@Param("beginTime") String beginTime, @Param("endTime") String endTime);

    List<LogErrAdWidthHighSlotTotal> getSlotTotal(@Param("beginTime") String beginTime, @Param("endTime") String endTime);

    List<LogErrAdWidthHighSlotTotal> getErrAdWhById(@Param("req") GetClkCoordReq req);
}
