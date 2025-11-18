package com.dezhong.adx.admin.service.wrapper.ontheorder.log;

import com.dezhong.adx.admin.bean.LogErrAdWidthHighSlotTotal;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordReq;

import java.util.List;

public interface LogErrAdWidthHighService {
    Long getTotalByDateTime(String beginTime, String endTime);

    List<LogErrAdWidthHighSlotTotal> getSlotTotal(String beginTime, String endTime);


    List<LogErrAdWidthHighSlotTotal> getErrAdWhById(GetClkCoordReq req);
}
