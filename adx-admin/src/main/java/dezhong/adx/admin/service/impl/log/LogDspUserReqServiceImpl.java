package com.dezhong.adx.admin.service.impl.log;
import com.dezhong.adx.admin.bean.DspUserReqData;
import com.dezhong.adx.admin.dao.mapper.LogDspUserReqMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogDspUserReqService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by wenfang.shen on 2023/1/4
 */
@Slf4j
@Service
public class LogDspUserReqServiceImpl implements LogDspUserReqService {

    @Resource
    private LogDspUserReqMapper logDspUserReqMapper;

    @Override
    public void addLogDspUserReq(List<DspUserReqData> logDspUserReqLists) {
        logDspUserReqMapper.addLogDspUserReq(logDspUserReqLists);
    }

}
