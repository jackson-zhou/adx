package com.dezhong.adx.rtb.jobhandler;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.SlotDspRule;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.index.impl.SlotDspIndex;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Map;

/**
 * 限制校验定期器
 *
 * @author by cjf on 2022/02/21.
 */
@Component
public class LimitCheckJob {
    private final Logger elog = LoggerFactory.getLogger("error");
    private final Logger log = LoggerFactory.getLogger(getClass());

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private SlotDspIndex slotDspIndex;
    @Resource
    private SlotIndex slotIndex;


    @XxlJob("consumeDspSlotReqStatic")
    public void consumeDspSlotReqStatic() {
        try {
            XxlJobHelper.log("consumeDspSlotReqStatic");
            Map<Integer, Integer> dspSlotReqMap = SystemMemory.REQUEST_DSP_SLOT_VOLUME.getAll();
            XxlJobHelper.log("from memory get data size:{}",dspSlotReqMap.size());
            if (CollectionUtil.isNotEmpty(dspSlotReqMap)) {
                dspSlotReqMap.forEach((dspSlotId, count) -> {
                    SlotDspRule slotDsp = slotDspIndex.get(dspSlotId);
                    if (slotDsp != null && slotDsp.getFlowType() == 2) {
                        Long dspSloCountTotal = redis.opsForHash().increment(RedisConstants.SLOT_DSP_TOTAL, dspSlotId.toString(), count);
                        if (slotDsp.getFlowSize() <= dspSloCountTotal) {
                            // 通过 redis 订阅刷新
                            redis.convertAndSend(RedisConstants.SLOT_DSP_SWITCH_TOPIC, slotDsp.getDspSlotId() + "_1");
                            XxlJobHelper.log("DSP广告位：{},流量已达量:{}", slotDsp.getDspSlotId(), dspSloCountTotal);
                            log.info("DSP广告位：{},流量已达量:{}", slotDsp.getDspSlotId(), dspSloCountTotal);
                        }
                    }
                });
            }
            SystemMemory.REQUEST_DSP_SLOT_VOLUME.clear();
        } catch (Exception e) {
            elog.error("consumeDspSlotReqStatic error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    /**
     * 渠道广告位请求量统计到redis中。
     */
    @XxlJob("consumeSlotReqStatic")
    public void consumeSlotReqStatic() {
        try {
            XxlJobHelper.log("consumeSlotReqStatic");
            Map<String, Integer> slotReqMap = SystemMemory.REQUEST_SLOT_VOLUME.getAll();
            XxlJobHelper.log("from memory get data size:{}",slotReqMap.size());
            if (CollectionUtil.isNotEmpty(slotReqMap)) {
                slotReqMap.forEach((key, count) -> {
                    Slot slot = slotIndex.get(key);
                    if (slot != null && slot.getFlowType() == 2) {
                        Object flowCount = redis.opsForHash().get(RedisConstants.SLOT_FLOW, key);
                        Object flowCountTotal = redis.opsForHash().get(RedisConstants.SLOT_FLOW_TOTAL, key);
                        if ((flowCount != null && slot.getFlowSize() <= Integer.parseInt(flowCount.toString()))
                                || (flowCountTotal != null && slot.getFlowSizeTotal() <= Integer.parseInt(flowCountTotal.toString()))) {
                            // 通过 redis 订阅刷新
                            redis.convertAndSend(RedisConstants.SLOT_SWITCH_TOPIC, key + "_1");
                            XxlJobHelper.log("广告位：{},流量已达量:{},{}", key, flowCount, flowCountTotal);
                        }
                    }
                });

            }
            SystemMemory.REQUEST_SLOT_VOLUME.clear();
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }


    /**
     * 每 5 分钟重置投放限制
     * 遍历 dspSlot 判断是否需要限制。 需要就加入到开关中。
     */
    @XxlJob("resetEvenlySlotDsp")
    public void resetEvenlySlotDsp() {
        try {
            XxlJobHelper.log("resetEvenlySlotDsp");
            Map<Integer, SlotDspRule> slotMap = slotDspIndex.getAll();
            for (Map.Entry<Integer, SlotDspRule> slotDsp : slotMap.entrySet()) {
                XxlJobHelper.log("reset evenly slotDsp:{}", slotDsp.getKey());
                log.info("reset evenly slotDsp:{}", slotDsp.getKey());
                SystemMemory.loadSlotDspSwitch(slotDsp.getValue());
            }
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }


}
