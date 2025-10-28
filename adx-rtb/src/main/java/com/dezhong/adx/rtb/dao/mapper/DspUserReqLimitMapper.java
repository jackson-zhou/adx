package com.dezhong.adx.rtb.dao.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.DspUserReqLimitData;
import com.dezhong.adx.rtb.dao.entity.DspUserReqLimit;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface DspUserReqLimitMapper extends BaseMapper<DspUserReqLimit> {
    int addDspUserFreqLimit(@Param("reqTime") String reqTime, @Param("limitCount") Integer limitCount, @Param("fillFlag") Integer fillFlag,@Param("limitDays") int limitDays);

    LocalDateTime getMaxTime(@Param("disableBeginTime") String disableBeginTime);

    Long getLimitDspUserSize(@Param("disableBeginTime") String disableBeginTime);
    List<DspUserReqLimitData> selectLimitDspUser(@Param("disableBeginTime") String disableBeginTime);
    List<DspUserReqLimitData> selectUnLimitDspUser(@Param("limitDays") int limitDays,@Param("disableEndTime") String disableEndTime);

    int delDspUserFreqUnLimit(@Param("disableEndTime") String disableEndTime);
}
