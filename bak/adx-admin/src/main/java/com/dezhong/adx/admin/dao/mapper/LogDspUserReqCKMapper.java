package com.dezhong.adx.admin.dao.mapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.DspUserReqData;
import com.dezhong.adx.admin.dao.entity.LogDspUserReqCK;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/1/4
 */


@DS("clickhouse")
public interface LogDspUserReqCKMapper extends BaseMapper<LogDspUserReqCK> {
    int addLogDspUserReq(@Param("list") List<DspUserReqData> list);
}
