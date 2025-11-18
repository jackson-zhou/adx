package com.dezhong.adx.rtb.config.redis;

import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.support.SystemMemory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

@Component
public class FlowSwitchReceiver {
    private static final Logger logger = LoggerFactory.getLogger(FlowSwitchReceiver.class);

    @Resource
    private StringRedisTemplate redis;

    public void receiveDataUpdateMessage(String message) {
        logger.info("刷新内存数据：{}", message);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
    }

    public void receiveSlotMessage(String message) {
        String switchs = message.split("_")[2];
        String key = message.split("_")[0] + "_" + message.split("_")[1];
        if ("0".equals(switchs)) {
            SystemMemory.SLOT_SWITCH.remove(key);
        } else {
            SystemMemory.SLOT_SWITCH.add(key);
        }
    }
    public void receiveSlotDspMessage(String message) {
        String switchs = message.split("_")[1];
        String key = message.split("_")[0];
        if ("0".equals(switchs)) {
            SystemMemory.SLOT_DSP_SWITCH.remove(Integer.parseInt(key));
        } else {
            SystemMemory.SLOT_DSP_SWITCH.add(Integer.parseInt(key));
        }
    }

}
