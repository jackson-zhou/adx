package com.dezhong.adx.rtb.service.impl;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.ReqLogData;
import com.dezhong.adx.rtb.bean.ResLogData;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.constant.DatePatternExpand;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.service.LogService;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.Date;

/**
 * 日志记录操作类
 *
 * @author by cjf on 2022/02/26.
 */
@Slf4j
@Service
public class LogServiceImpl implements LogService {

    @Resource
    private StringRedisTemplate redis;

    @Override
    public void headerReqLog(Slot slot, BidRequest bidRequest, String dspReqJson) {
        if (SystemMemory.checkUserLog(slot.getSlotId(), slot.getDspSlotId(), "_req")) {
            SystemMemory.USER_LOG_SWITCH.add(slot.getSlotId() + "_" + slot.getDspSlotId() + "_req");
            ReqLogData reqLogData = ReqLogData.builder()
                    .timeHour(DateUtil.format(new Date(), DatePatternExpand.PURE_DATETIME_HOUR_PATTERN))
                    .channelId(slot.getChannelId())
                    .dspId(slot.getDspId())
                    .slotId(slot.getSlotId())
                    .dspSlotId(slot.getDspSlotId())
                    .reason(bidRequest.getCheckInfo())
                    .reqBody(JSON.toJSONString(bidRequest))
                    .build();
            if (StringUtils.hasText(dspReqJson)) {
                reqLogData.setDspReqBody(dspReqJson);
            }
            redis.opsForList().rightPush(RedisConstants.DATA_REQUEST_INFO, JSON.toJSONString(reqLogData));
        }
    }

    @Override
    public void materialLog(Slot slot, BidResponse bidResponse, String res) {
        if (SystemMemory.checkUserLog(slot.getSlotId(), slot.getDspSlotId(), "_res")) {
            SystemMemory.USER_LOG_SWITCH.add(slot.getSlotId() + "_" + slot.getDspSlotId() + "_res");
            ResLogData resLogData = ResLogData.builder()
                    .timeHour(DateUtil.format(new Date(), DatePatternExpand.PURE_DATETIME_HOUR_PATTERN))
                    .channelId(slot.getChannelId())
                    .dspId(slot.getDspId())
                    .slotId(slot.getSlotId())
                    .dspSlotId(slot.getDspSlotId())
                    .resBody(JSON.toJSONString(bidResponse))
                    .dspResBody(res)
                    .build();
            redis.opsForList().rightPush(RedisConstants.DATA_REQUEST_MATERIAL, JSON.toJSONString(resLogData));
        }
    }
}
