package com.dezhong.adx.admin.dao.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.DspUserReqLimitData;
import com.dezhong.adx.admin.dao.entity.DspUserReqLimit;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DspUserReqLimitMapper extends BaseMapper<DspUserReqLimit> {
    int addDspUserReqLimit(@Param("limitCount") Integer limitCount, @Param("fillFlag") Integer fillFlag,@Param("limitDays") int limitDays);

    String getNextTime(@Param("createTime") String createTime);

    Long getLimitDspUserSize(@Param("disableBeginTime") String disableBeginTime);

    List<DspUserReqLimitData> selectLimitDspUser(@Param("disableBeginTime") String disableBeginTime);
    List<DspUserReqLimitData> selectUnLimitDspUser(@Param("limitDays") int limitDays,@Param("disableEndTime") String disableEndTime);

    int delDspUserFreqUnLimit(@Param("disableEndTime") String disableEndTime);
}
