package com.dezhong.adx.admin.service.impl.log;

import com.dezhong.adx.admin.bean.LogErrAdWidthHighAlarmListRes;
import com.dezhong.adx.admin.dao.entity.LogErrAdWidthHighAlarm;
import com.dezhong.adx.admin.dao.mapper.LogErrAdWidthHighAlarmMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogErrAdWidthHighAlarmService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2023/3/18
 */
@Slf4j
@Service
public class LogErrAdWidthHighAlarmServiceImpl implements LogErrAdWidthHighAlarmService {
    @Resource
    private LogErrAdWidthHighAlarmMapper logErrAdWidthHighAlarmMapper;

    @Override
    public boolean batchAdd(List<LogErrAdWidthHighAlarm> dataList){
        Long addRows = logErrAdWidthHighAlarmMapper.batchAdd(dataList);
        if(Objects.isNull(addRows) || addRows == 0L){
            return false;
        }
        return true;
    }

    @Override
    public List<LogErrAdWidthHighAlarmListRes> listBySendStatus(){
        return logErrAdWidthHighAlarmMapper.listBySendStatus();
    }

    @Override
    public boolean updateSendStatus(List<Integer> ids) {
        Long updRows = logErrAdWidthHighAlarmMapper.updateSendStatus(ids);
        if (Objects.isNull(updRows) || updRows == 0L) {
            return false;
        }
        return true;
    }
}
