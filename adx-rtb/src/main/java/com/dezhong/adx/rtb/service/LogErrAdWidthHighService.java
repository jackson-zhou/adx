package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.dao.entity.LogErrAdWidthHigh;

import java.util.List;

public interface LogErrAdWidthHighService {
    Long batchAdd(List<LogErrAdWidthHigh> dataList);

    Long addTotalRecord(Integer batchRows,Long batchNum);
}
