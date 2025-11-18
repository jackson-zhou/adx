package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.UaWarningInfo;
import com.dezhong.adx.admin.dao.entity.ErrWarningInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (ErrWarningInfo)表数据库访问层
 *
 * @author cjf
 * @since 2023-05-21 14:22:31
 */
public interface ErrWarningInfoMapper extends BaseMapper<ErrWarningInfo> {

    List<UaWarningInfo> statisticalAbnormalUaData(@Param("startTime") String startTime,@Param("endTime") String endTime);
}

