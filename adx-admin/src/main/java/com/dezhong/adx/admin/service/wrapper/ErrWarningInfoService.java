package com.dezhong.adx.admin.service.wrapper;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.bean.UaWarningInfo;
import com.dezhong.adx.admin.dao.entity.ErrWarningInfo;

import java.util.List;

/**
 * (ErrWarningInfo)表服务接口
 *
 * @author cjf
 * @since 2023-05-21 14:22:31
 */
public interface ErrWarningInfoService extends IService<ErrWarningInfo> {


    List<UaWarningInfo> statisticalAbnormalUaData(String startTime,String endTime);
}

