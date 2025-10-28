package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.bean.LogErrAdWidthHighAlarmListRes;
import com.dezhong.adx.admin.dao.entity.LogErrAdWidthHighAlarm;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface LogErrAdWidthHighAlarmMapper extends BaseMapper<LogErrAdWidthHighAlarm> {
    Long batchAdd(@Param("dataList") List<LogErrAdWidthHighAlarm> dataList);

    List<LogErrAdWidthHighAlarmListRes> listBySendStatus();

    Long updateSendStatus(@Param("ids") List<Integer> ids);
}
