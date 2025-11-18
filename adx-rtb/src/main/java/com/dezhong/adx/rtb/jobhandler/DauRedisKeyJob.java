package com.dezhong.adx.rtb.jobhandler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.bean.index.UniformPutDauConfig;
import com.dezhong.adx.rtb.constant.DatePatternExpand;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.rtb.index.impl.DauConfigIndex;
import com.dezhong.adx.rtb.jobhandler.param.CalcRemoveKeyRangeReq;
import com.dezhong.adx.rtb.service.DauConfigService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author by wenfang.shen on 2022/12/10
 */
@Component
public class DauRedisKeyJob {
    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private StringRedisTemplate redis;

    @Resource
    private SlotFlowMapper slotFlowMapper;

    @Resource
    private DauConfigIndex dauIndex;

    @Resource
    private DauConfigService dauConfigService;

    /**
     * 每天凌晨删除dau共享统计总量key
     */
    @XxlJob("removeDauProportionKey")
    public void removeDauProportionKey() {
        String lockKey = "rtb{removeDauProportionKey}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            XxlJobHelper.log("removeDauProportionKey begin");
            // 放removeDauTotalKey 删除，有业务性
            //List<DspDauConfig> dspDauConfigs = dauConfigService.selectDauConfig();
            //if (CollectionUtils.isEmpty(dspDauConfigs)) {
            //    return;
            //}
            //Set<Integer> dauIdSet = dspDauConfigs.stream().map(DspDauConfig::getDauId).collect(Collectors.toSet());
            //Set<Integer> dauDspSlotIdSet = dspDauConfigs.stream().map(DspDauConfig::getDspSlotId).collect(Collectors.toSet());
            //dauIdSet.forEach(dauId -> {
            //    redis.unlink(RedisConstants.DAU_PROPORTION_TOTAL + dauId);
            //    redis.unlink(RedisConstants.DAU_PROPORTION_HOUR_TOTAL + dauId);
            //    dauDspSlotIdSet.forEach(dauDspSlotId -> {
            //        redis.unlink(RedisConstants.DAU_PROPORTION_NUM + dauId + dauDspSlotId);
            //        redis.unlink(RedisConstants.DAU_PROPORTION_HOUR_NUM + dauId + dauDspSlotId);
            //    });
            //});
        } catch (Exception e) {
            elog.error("removeDauProportionKey error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("removeDauProportionKey end");
        }
    }

    /**
     * 每天凌晨删除统计总量key
     */
    @XxlJob("removeDauTotalKey")
    public void removeDauTotalKey() {
        String lockKey = "rtb{removeDauTotalKey}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            XxlJobHelper.log("removeDauTotalKey begin");
            List<DspDauConfig> dspDauConfigs = dauConfigService.selectDauConfig();
            if (CollectionUtils.isEmpty(dspDauConfigs)) {
                return;
            }
            Set<Integer> dauIdSet = dspDauConfigs.stream().map(DspDauConfig::getDauId).collect(Collectors.toSet());
            // 先删除总数
            dauIdSet.forEach(dauId -> {
                redis.unlink(RedisConstants.DAU_TOTAL + dauId);
            });
            // 在删除分配比例数
            Set<Integer> dauDspSlotIdSet = dspDauConfigs.stream().map(DspDauConfig::getDspSlotId).collect(Collectors.toSet());
            dauIdSet.forEach(dauId -> {
                redis.unlink(RedisConstants.DAU_PROPORTION_TOTAL + dauId);
                redis.unlink(RedisConstants.DAU_PROPORTION_HOUR_TOTAL + dauId);
                dauDspSlotIdSet.forEach(dauDspSlotId -> {
                    redis.unlink(RedisConstants.DAU_PROPORTION_NUM + dauId + dauDspSlotId);
                    redis.unlink(RedisConstants.DAU_PROPORTION_HOUR_NUM + dauId + dauDspSlotId);
                });
            });
        } catch (Exception e) {
            elog.error("removeDauTotalKey error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("removeDauTotalKey end");
        }
    }


    /**
     * 删除超过7天的统计key
     * 每天凌晨执行
     */
    @XxlJob("removeDauSmtKey")
    public void removeDauSmtKey() {
        String lockKey = "rtb{removeDauSmtKey}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            XxlJobHelper.log("removeDauSmtKey begin");
            List<Slot> slots = slotFlowMapper.selectAllSlot();
            String date = LocalDateTimeUtil.offset(LocalDateTime.now(), -7, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATE_PATTERN));

            slots.forEach(slot -> {
                // 删除统计 key
                redis.unlink(RedisConstants.DAU_SLOT_TOTAL + slot.getSlotId() + "_" + date);
                redis.unlink(RedisConstants.DAU_DSP_SLOT_TOTAL + slot.getDspSlotId() + "_" + date);
                redis.unlink(RedisConstants.DAU_SLOT_DSP_SLOT_TOTAL + slot.getSlotId() + "_" + slot.getDspSlotId() + "_" + date);

                // 删除计算key
                redis.unlink(RedisConstants.DAU_LAST_SMT_SLOT + slot.getSlotId() + "_" + date);
                redis.unlink(RedisConstants.DAU_LAST_SMT_DSP_SLOT + slot.getDspSlotId() + "_" + date);
                redis.unlink(RedisConstants.DAU_LAST_SMT_SLOT_DSP_SLOT + slot.getSlotId() + "_" + slot.getDspSlotId() + "_" + date);
            });

        } catch (Exception e) {
            elog.error("removeDauSmtKey error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("removeDauSmtKey end");
        }
    }

    /**
     * job 设置成广播
     * 删除 dau 用户
     * 每天凌晨
     */
    @XxlJob("dauUserClear")
    public void dauUserClear() {
        try {
            XxlJobHelper.log("dauUserClear begin");
            int dayOfMonth = LocalDateTimeUtil.now().plusDays(-1).getDayOfMonth();

            while (true) {
                String removeRange = redis.opsForList().rightPop("dauRemoveKeyQueue");
                if (!StringUtils.hasText(removeRange)) {
                    return;
                }
                XxlJobHelper.log("dauUserClear clearKey range:{}", removeRange);
                String[] removeArr = removeRange.split("-");
                int min = Integer.parseInt(removeArr[0]);
                int max = Integer.parseInt(removeArr[1]);
                String bucketPrefix = RedisConstants.DAU_DSP_USER + dayOfMonth + ":";
                for (int i = min; i <= max; i++) {
                    redis.unlink(bucketPrefix + i);
                }
            }
        } catch (Exception e) {
            elog.error("dauUserClear error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("dauUserClear end");
        }
    }

    /**
     * 删除 dau 用户范围计算存到队列中
     * 每天 23：55 分
     */
    @XxlJob("calcRemoveKeyRange")
    public void calcRemoveKeyRange() {
        String lockKey = "rtb{calcRemoveKeyRange}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        int machineNum = 6;
        if (StringUtils.hasText(XxlJobHelper.getJobParam())) {
            CalcRemoveKeyRangeReq jobParamReq = JSON.parseObject(XxlJobHelper.getJobParam(), CalcRemoveKeyRangeReq.class);
            machineNum = jobParamReq.getMachineNum();
        }
        try {
            XxlJobHelper.log("calcRemoveKeyRange begin");
            int dauUserBucket = SystemConstants.DAU_USER_BUCKET;
            int num = dauUserBucket / machineNum + 1;

            for (int i = 1; i <= machineNum; i++) {
                int min = (i - 1) * num;
                int max = i * num - 1;
                redis.opsForList().leftPush("dauRemoveKeyQueue", min + "-" + max);
                XxlJobHelper.log("dauRemoveKeyQueue:{},range:{}", i, min + "-" + max);
            }

        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("calcRemoveKeyRange end");
        }

    }

    /**
     * 删除不匀速投放的小时dau
     */
    @XxlJob("delUniformVelocityKey")
    public void delUniformVelocityKey() {
        XxlJobHelper.log("delUniformVelocityKey begin");
        String lockKey = "rtb{delUniformVelocityKey}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            List<UniformPutDauConfig> uniformPutDauConfigList = dauConfigService.selectUniformPut(1);
            if (CollectionUtils.isEmpty(uniformPutDauConfigList)) {
                return;
            }
            for (UniformPutDauConfig dauConfig : uniformPutDauConfigList) {
                String hourDauKey = RedisConstants.DAU_HOUR_TOTAL + dauConfig.getDauId();
                if (Boolean.TRUE.equals(redis.hasKey(hourDauKey))) {
                    redis.delete(hourDauKey);
                }
            }
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("delUniformVelocityKey end");
        }
    }

}
