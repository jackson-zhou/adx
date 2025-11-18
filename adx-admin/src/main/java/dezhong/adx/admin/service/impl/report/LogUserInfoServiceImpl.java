package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.dao.entity.LogUserInfo;
import com.dezhong.adx.admin.dao.mapper.LogUserInfoMapper;
import com.dezhong.adx.admin.service.wrapper.report.LogUserInfoService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author by cjf on 2021/09/24.
 */
@Service
public class LogUserInfoServiceImpl extends ServiceImpl<LogUserInfoMapper, LogUserInfo> implements LogUserInfoService {


    @Resource
    private LogUserInfoMapper logUserInfoMapper;


    @Override
    public int getBiaduUserInfoCount(String date) {
        return logUserInfoMapper.getBiaduUserInfoCount(date);
    }

    @Override
    public List<LogUserInfo> getBiaduUserInfo(String date, int startPage, int endPage) {
        return logUserInfoMapper.getBiaduUserInfo(date, startPage, endPage);
    }

    @Override
    public void updateBaiduEfficientData(String pastDate, String nowDate) {
        LambdaUpdateWrapper<LogUserInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(LogUserInfo::getDate, nowDate).eq(LogUserInfo::getDate, pastDate);
        update(updateWrapper);
    }
}
