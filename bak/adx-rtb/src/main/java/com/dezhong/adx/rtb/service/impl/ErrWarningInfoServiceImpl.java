package com.dezhong.adx.rtb.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.rtb.bean.LogData;
import com.dezhong.adx.rtb.constant.DatePatternExpand;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.dao.entity.ErrWarningInfo;
import com.dezhong.adx.rtb.dao.mapper.ErrWarningInfoMapper;
import com.dezhong.adx.rtb.service.ErrWarningInfoService;
import com.dezhong.adx.rtb.util.DateUtil;
               import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Map;

/**
 * (ErrWarningInfo)表服务实现类
 *
 * @author cjf
 * @since 2023-05-21 12:42:59
 */
@Slf4j
@Service
public class ErrWarningInfoServiceImpl extends ServiceImpl<ErrWarningInfoMapper, ErrWarningInfo> implements ErrWarningInfoService {

    @Override
    public void checkUaError(LogData logData, Map<String, Object> header, EventTypeEnum event) {
        if (!EventTypeEnum.IMP.equals(event) && !EventTypeEnum.CLICK.equals(event)) {
            return;
        }
        Object reportUa = header.get("user-agent");
        if (reportUa == null || !StringUtils.hasText(reportUa.toString()) || !StringUtils.hasText(logData.getUa())) {
            return;
        }
        log.info("ua:{},hua:{},id:{}", logData.getUa(), reportUa, logData.getSlotId());
        if (!logData.getUa().equals(reportUa.toString())) {
            String date = DateUtil.date().toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
            this.save(ErrWarningInfo.builder()
                    .timeKey(date)
                    .channelId(logData.getChannelId())
                    .slotId(logData.getSlotId())
                    .dspId(logData.getDspId())
                    .dspSlotId(logData.getDspSlotId())
                    .appId(logData.getAppId())
                    .eventType(event.getKey())
                    .data(logData.getUa())
                    .errData(reportUa.toString())
                    .errType(1)
                    .build());
        }
    }
}

