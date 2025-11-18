package com.dezhong.adx.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.UaWarningInfo;
import com.dezhong.adx.admin.dao.entity.ErrWarningInfo;
import com.dezhong.adx.admin.dao.mapper.ErrWarningInfoMapper;
import com.dezhong.adx.admin.service.wrapper.ErrWarningInfoService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * (ErrWarningInfo)表服务实现类
 *
 * @author cjf
 * @since 2023-05-21 14:22:31
 */
@Service
public class ErrWarningInfoServiceImpl extends ServiceImpl<ErrWarningInfoMapper, ErrWarningInfo> implements ErrWarningInfoService {

    @Override
    public List<UaWarningInfo> statisticalAbnormalUaData(String startTime,String endTime) {
        return getBaseMapper().statisticalAbnormalUaData(startTime,endTime);
    }
}

