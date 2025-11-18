package com.dezhong.adx.rtb.jobhandler;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.index.parser.SlotParser;
import com.dezhong.adx.rtb.service.WebCoordDefineService;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * 每天重置 Redis key 任务
 *
 * @author by cjf on 2021/4/11.
 */
@Component
public class ResetRedisKeyJob {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private SlotIndex slotIndex;
    @Resource
    private SlotParser slotParser;
    @Resource
    private WebCoordDefineService webCoordDefineService;
    @Value("${spring.profiles.active}")
    private String active;

    /**
     * 每一分钟获取一次rtb添加在redis中的宏替换数据
     */
    @XxlJob("getMacroSubstitution")
    public void getMacroSubstitution() {
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{msKey}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            XxlJobHelper.log("SynchronousMacroReplacement:Start");
            while (true){
                Long count = redis.opsForList().size(RedisConstants.MACRO_SUBSTITUTION);
                XxlJobHelper.log("from redis get [r:ms:msInfo] data count:{}",count);
                if (!"dev".equals(active)) {
                    if (count == null || count < 100) {
                        return;
                    }
                } else {
                    if (count == null || count < 1) {
                        return;
                    }
                }
                webCoordDefineService.getMacroSubstitution();
            }

        } catch (Exception e) {
            elog.error("SynchronousMacroReplacement:Error：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("SynchronousMacroReplacement:End");
        }
    }

    @XxlJob("clearKey")
    public void clearKey() {
        // todo 异步
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{clearKey}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("adxclear begin");
            redis.unlink(RedisConstants.SLOT_FLOW);
            redis.unlink(RedisConstants.SLOT_FLOW_TOTAL);
            redis.unlink(RedisConstants.SLOT_DSP_TOTAL);
            redis.unlink(RedisConstants.SLOT_DSP_FLOW);
            redis.unlink(RedisConstants.CREATIVE_PUSH_START);
            for (int i = 0; i < SystemConstants.USER_SWITCH_BUCKET; i++) {
                redis.unlink(RedisConstants.USER_SWITCH + i);
            }
            for (int i = 0; i < SystemConstants.USER_IMP_COUNT_BUCKET; i++) {
                redis.unlink(RedisConstants.USER_IMP_COUNT + i);
            }
            for (int i = 0; i < SystemConstants.REPEAT_REPORT_BUCKET; i++) {
                redis.unlink(RedisConstants.REPEAT_REPORT + i);
            }
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("adxclear end");
        }
    }

    /**
     * 每 5 分钟重置匀速投放限制
     */
    @XxlJob("resetEvenlySlot")
    public void resetEvenlySlot() {
        try {
            XxlJobHelper.log("resetEvenlySlot");
            Map<String, Slot> slotMap = slotIndex.getAll();
            for (Map.Entry<String, Slot> slot : slotMap.entrySet()) {
                if (slot.getValue().getIsEvenly()) {
                    XxlJobHelper.log("reset evenly slot:{}", slot.getKey());
                    log.info("reset evenly slot:{}", slot.getKey());
                    slotParser.parserSlotFlowLimit(slot.getValue());
                    // 删除前面统计数据
                    redis.opsForHash().delete(RedisConstants.SLOT_FLOW, slot.getKey());
                    SystemMemory.loadSlotSwitch(slot.getValue());
                }
            }
        } catch (Exception e) {
            elog.error("resetEvenlySlot：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    /**
     * 每一个小时清除日志统计限制
     */
    @XxlJob("resetReqLog")
    public void resetReqLog() {
        try {
            XxlJobHelper.log("resetReqLog");
            SystemMemory.USER_LOG_SWITCH.clear();
        } catch (Exception e) {
            elog.error("resetReqLog：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    /**
     * 清除滴滴设置黑名单用户过期时间
     */
    @XxlJob("clearDiDiBlackUser")
    public void clearDiDiBlackUser() {
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{clearDiDiBlackUser}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("clearDiDiBlackUser");
            // 删除直客统计
            for (int i = 0; i < SystemConstants.ZHIKE_USER_FREQUENCY_BUCKET; i++) {
                Set<Object> keys = redis.opsForHash().keys(RedisConstants.ZHIKEY_REPORT + i);
                for (Object key : keys) {
                    Long time = redis.opsForHash().increment(RedisConstants.ZHIKEY_REPORT + i, key, -86400);
                    if (time <= 0) {
                        redis.opsForHash().delete(RedisConstants.ZHIKEY_REPORT + i, key);
                    }
                }
            }

        } catch (Exception e) {
            elog.error("clearDiDiBlackUser：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("clearDiDiBlackUser end");
        }
    }

    /**
     * 清除直客用户频次限制
     */
    @XxlJob("clearZhikeUserFrequency")
    public void clearZhikeUserFrequency() {
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{clearZhikeUserFrequency}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("clearZhikeUserFrequency");
            for (int i = 0; i < SystemConstants.ZHIKE_USER_FREQUENCY_BUCKET; i++) {
                redis.unlink(RedisConstants.ZHIKE_USER_FREQUENCY + i);
            }
            for (int i = 0; i < SystemConstants.ZUIYOU_USER_FREQUENCY_BUCKET; i++) {
                redis.unlink(RedisConstants.ZUIYOU_USER_FREQUENCY + i);
            }
            redis.unlink(RedisConstants.ZUIYOU_USER_COUNT);
        } catch (Exception e) {
            elog.error("clearZhikeUserFrequency：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("clearZhikeUserFrequency end");
        }
    }

}
