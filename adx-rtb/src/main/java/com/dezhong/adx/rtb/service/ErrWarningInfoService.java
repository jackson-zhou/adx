package com.dezhong.adx.rtb.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.rtb.bean.LogData;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.dao.entity.ErrWarningInfo;

import java.util.Map;

/**
 * (ErrWarningInfo)表服务接口
 *
 * @author cjf
 * @since 2023-05-21 12:42:48
 */
public interface ErrWarningInfoService extends IService<ErrWarningInfo> {

    /** 检查 ua 请求和上报是否一致 */
    void checkUaError(LogData logData, Map<String, Object> header, EventTypeEnum event);
}

