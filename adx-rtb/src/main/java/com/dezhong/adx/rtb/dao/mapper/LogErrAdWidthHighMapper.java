package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.dao.entity.LogErrAdWidthHigh;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/3/17
 */
public interface LogErrAdWidthHighMapper extends BaseMapper<LogErrAdWidthHigh> {
    Long batchAdd(@Param("dataList") List<LogErrAdWidthHigh> dataList);

    Long addOne(@Param("batchRows") Integer batchRows,@Param("batchNum") Long batchNum);
}
