package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.DspUserUnLimitByDateTimeReq;
import com.dezhong.adx.admin.bean.DspUserUnLimitReq;
import com.dezhong.adx.admin.bean.DspUserReqLimitAddReq;
import com.dezhong.adx.admin.bean.DspUserReqLimitData;
import com.dezhong.adx.admin.bean.UserLimitSelectReq;
import com.dezhong.adx.admin.dao.entity.DspUserReqLimitCK;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@DS("clickhouse")
public interface DspUserReqLimitCKMapper extends BaseMapper<DspUserReqLimitCK> {
    int addDspUserReqLimit(@Param("req") DspUserReqLimitAddReq req);

    Long getTotalRows();

    String getNextTime(@Param("createTime") String createTime);

    Long getLimitDspUserSize(@Param("disableBeginTime") String disableBeginTime);

    Long getLimitDspUserTotal(@Param("beginCreateTime") String beginCreateTime,@Param("endCreateTime") String endCreateTime);

    List<DspUserReqLimitData> selectLimitDspUser(@Param("req") UserLimitSelectReq req);

    void mergePartition();

    Long getUnLimitDspUserTotal(@Param("limitDays") int limitDays, @Param("disableEndTime") String disableEndTime);

    Long getUnLimitDspUserTotalByDateTime(@Param("tableName") String tableName,@Param("beginTime") String beginTime,@Param("endTime") String endTime);

    List<DspUserReqLimitData> selectUnLimitDspUser(@Param("req") DspUserUnLimitReq req);

    List<DspUserReqLimitData> selectUnLimitDspUserByDateTime(@Param("req") DspUserUnLimitByDateTimeReq req);

    void delLimitDspUserByDateTime(@Param("req") DspUserUnLimitByDateTimeReq req);

    Long countDelLimitDspUserByDateTime(@Param("req") DspUserUnLimitByDateTimeReq req);

    int delDspUserFreqUnLimit(@Param("disableEndTime") String disableEndTime);

    Long countDelDspUserFreqUnLimit(@Param("disableEndTime") String disableEndTime);

    void renameTab();

    void createTab();

    Integer getTable(@Param("tabName") String tabName);

    void addOldDataToNewTab(@Param("beginTime") String beginTime,@Param("endTime") String endTime,@Param("tabName") String tabName);

    void delUserReqLimitView();

    void createUserReqLimitView();

    void dropTab(@Param("tabName") String tabName);

    void optimizeUserLimit(@Param("partitionId") String partitionId);
}
