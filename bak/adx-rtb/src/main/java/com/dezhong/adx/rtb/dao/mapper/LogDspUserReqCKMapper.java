package com.dezhong.adx.rtb.dao.mapper;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.DspUserReqData;
import com.dezhong.adx.rtb.bean.DspUserReqLimitData;
import com.dezhong.adx.rtb.dao.entity.LogDspUserReqCK;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/1/4
 */


@DS("clickhouse")
public interface LogDspUserReqCKMapper extends BaseMapper<LogDspUserReqCK> {
    int addLogDspUserReq(@Param("list") List<DspUserReqData> list);

    /**
     * 查询需要限制请求用户
     * @param reqTime 请求时间
     * @param limitCount 请求次数
     * @param fillFlag 0无填充1有填充
     */
    List<DspUserReqLimitData> selectLimitUser(@Param("reqTime") String reqTime, @Param("limitCount") Integer limitCount, @Param("fillFlag") Integer fillFlag);
}
