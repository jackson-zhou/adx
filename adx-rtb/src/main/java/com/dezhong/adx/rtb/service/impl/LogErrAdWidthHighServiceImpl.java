package com.dezhong.adx.rtb.service.impl;

import com.dezhong.adx.rtb.dao.entity.LogErrAdWidthHigh;
import com.dezhong.adx.rtb.dao.mapper.LogErrAdWidthHighMapper;
import com.dezhong.adx.rtb.service.LogErrAdWidthHighService;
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
    public Long batchAdd(List<LogErrAdWidthHigh> dataList){
        return logErrAdWidthHighMapper.batchAdd(dataList);
    }

    @Override
    public Long addTotalRecord(Integer batchRows,Long batchNum){
        return logErrAdWidthHighMapper.addOne(batchRows, batchNum);
    }
}
