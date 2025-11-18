package com.dezhong.adx.admin.service.impl.log;

import com.dezhong.adx.admin.dao.mapper.XxlLogMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.XxlLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @author by wenfang.shen on 2023/1/21
 */
@Slf4j
@Service
public class XxlLogServiceImpl implements XxlLogService {
    @Resource
    private XxlLogMapper xxlLogMapper;

    @Override
    public void truncateLog(){
        xxlLogMapper.truncateLog();
    }
}
