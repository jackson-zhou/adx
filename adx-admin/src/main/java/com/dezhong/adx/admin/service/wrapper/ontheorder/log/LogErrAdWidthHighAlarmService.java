package com.dezhong.adx.admin.service.wrapper.ontheorder.log;

import com.dezhong.adx.admin.bean.LogErrAdWidthHighAlarmListRes;
import com.dezhong.adx.admin.dao.entity.LogErrAdWidthHighAlarm;

import java.util.List;

public interface LogErrAdWidthHighAlarmService {
    boolean batchAdd(List<LogErrAdWidthHighAlarm> dataList);

    List<LogErrAdWidthHighAlarmListRes> listBySendStatus();

    boolean updateSendStatus(List<Integer> ids);
}
