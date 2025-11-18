package com.dezhong.adx.admin.service.wrapper.ontheorder.log;


import com.dezhong.adx.admin.bean.DspUserReqLimitData;
import com.dezhong.adx.admin.bean.DspUserUnLimitByDateTimeReq;
import com.dezhong.adx.admin.bean.DspUserUnLimitReq;
import com.dezhong.adx.admin.bean.UserLimitSelectReq;

import java.util.List;

public interface DspUserReqLimitService {
    void addDspUserReqLimit(Integer limitCount, Integer fillFlag, int limitDays, Long pageSize);

    void optimizeUserLimit(String partitionId);

    String getNextTime(String disableBeginTime);

    Long getLimitDspUserSize(String disableBeginTime);

    Long getLimitDspUserTotal(String beginCreateTime, String endCreateTime);

    List<DspUserReqLimitData> selectLimitDspUser(UserLimitSelectReq req);

    void mergePartition();

    Long getUnLimitDspUserTotal(int limitDays, String disableEndTime);

    Long getUnLimitDspUserTotalByDateTime(String tableName,String beginTime,String endTime);

    List<DspUserReqLimitData> selectUnLimitDspUser(DspUserUnLimitReq dspUserUnLimitReq);

    List<DspUserReqLimitData> selectUnLimitDspUserByDateTime(DspUserUnLimitByDateTimeReq dspUserUnLimitByDateTimeReq);

    void delLimitDspUserByDateTime(DspUserUnLimitByDateTimeReq dspUserUnLimitByDateTimeReq);

    Long countDelLimitDspUserByDateTime(DspUserUnLimitByDateTimeReq dspUserUnLimitByDateTimeReq);

    void delDspUserFreqUnLimit(String disableEndTime);

    Long countDelDspUserFreqUnLimit(String disableEndTime);

    void renameTab();

    void createTab();

    Integer getTable(String tabName);

    void addOldDataToNewTab(String beginTime,String endTime,String tabName);

    void delUserReqLimitView();

    void createUserReqLimitView();

    void dropTab(String tabName);

    String hashBigKey(String userId);

    byte[] hashSmallKey(String userId);

    byte[] hashVal(List<Integer> dspSlotList);

    byte[] appendHashVal(List<Integer> dspSlotList, Object bitSetObj);

    Integer bitSetIdx(Integer dspSlotId);
}
