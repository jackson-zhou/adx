package com.dezhong.adx.admin.service.impl.log;

import com.dezhong.adx.admin.bean.LogErrAdWidthHighSlotTotal;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordReq;
import com.dezhong.adx.admin.dao.mapper.LogErrAdWidthHighMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogErrAdWidthHighService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by wenfang.shen on 2023/3/17
 */
@Slf4j
@Service
public class LogErrAdWidthHighServiceImpl implements LogErrAdWidthHighService {
    @Resource
    private LogErrAdWidthHighMapper logErrAdWidthHighMapper;

    @Override
    public Long getTotalByDateTime(String beginTime, String endTime) {
        return logErrAdWidthHighMapper.getTotalByDateTime(beginTime,endTime);
    }

    @Override
    public List<LogErrAdWidthHighSlotTotal> getSlotTotal(String beginTime, String endTime) {
        return logErrAdWidthHighMapper.getSlotTotal(beginTime, endTime);
    }

    @Override
    public List<LogErrAdWidthHighSlotTotal> getErrAdWhById(GetClkCoordReq req){
        return logErrAdWidthHighMapper.getErrAdWhById(req);
    }

}
