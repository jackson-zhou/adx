package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import com.dezhong.adx.admin.dao.entity.LogBid;

/**
 * RTB 数据宽表(LogBid)表数据库访问层
 *
 * @author Szl
 * @since 2022-02-14 18:43:51
 */
public interface LogBidMapper extends BaseMapper<LogBid> {
    Integer deleteLogBidReqSmtData(@Param("time") Integer time);
    Integer deleteLogBidResSmtData(@Param("time") Integer time);
    Integer deleteLogBidReqDurationData(@Param("time") Integer time);

    void updateTableName(@Param("newTableName") String newTableName);

    void createTable(@Param("newTableName") String newTableName);
}

