package com.dezhong.adx.admin.dao.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.DspUserReqData;
import com.dezhong.adx.admin.bean.DspUserReqLimitData;
import com.dezhong.adx.admin.dao.entity.LogDspUserReq;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/1/4
 */

public interface LogDspUserReqMapper extends BaseMapper<LogDspUserReq> {
    int addLogDspUserReq(@Param("list") List<DspUserReqData> list);
}
