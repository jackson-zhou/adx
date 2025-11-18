package com.dezhong.adx.admin.jobhandler;

import com.dezhong.adx.admin.bean.LogErrAdWidthHighAlarmListRes;
import com.dezhong.adx.admin.bean.LogErrAdWidthHighSlotTotal;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.dao.entity.LogErrAdWidthHighAlarm;
import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogErrAdWidthHighAlarmService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogErrAdWidthHighService;
import com.dezhong.adx.admin.util.DateUtil;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @author by wenfang.shen on 2023/3/18
 */
@Slf4j
@Component
public class LogErrAdWithHightJob {

    @Resource
    private StringRedisTemplate redis;

    @Resource
    private LogErrAdWidthHighService logErrAdWidthHighService;

    @Resource
    private LogErrAdWidthHighAlarmService adWidthHighAlarmService;

    @Resource
    private WebsiteMessageService websiteMessageService;

    @Resource
    private TemplateEngine templateEngine;

    @XxlJob("saveAdWidthHighAlarmData")
    //@GetMapping("/saveAdWidthHighAlarmData")
    public void saveAdWidthHighErrorData() {
        String lockKey = "admin{saveAdWidthHighAlarmData}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 30, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }
        try {
            String beginTime = DateUtil.beginOfDay(DateUtil.yesterday()).toString(DatePatternExpand.PURE_DATETIME_PATTERN);
            String endTime = DateUtil.endOfDay(DateUtil.yesterday()).toString(DatePatternExpand.PURE_DATETIME_PATTERN);
            List<LogErrAdWidthHighSlotTotal> slotTotalList = logErrAdWidthHighService.getSlotTotal(beginTime, endTime);
            if (CollectionUtils.isEmpty(slotTotalList)) {
                return;
            }
            // 计算广告位异常比例
            List<LogErrAdWidthHighAlarm> alarmList = new ArrayList<>();
            for (LogErrAdWidthHighSlotTotal errSlotTotal : slotTotalList) {
                //Boolean isNotify = redis.opsForHash().hasKey(RedisConstants.CLK_MACRO_ERROR, errSlotTotal.getSlotId() + "_" + errSlotTotal.getErrType());
                //if (isNotify) {
                //    continue;
                //}
                BigDecimal slotTotal = BigDecimal.valueOf(errSlotTotal.getSlotTotal());
                double slotPercent = slotTotal.divide(new BigDecimal(errSlotTotal.getClkSmt()), 2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)).doubleValue();
                LogErrAdWidthHighAlarm errdata = LogErrAdWidthHighAlarm.builder()
                        .slotId(errSlotTotal.getSlotId())
                        .channelName(errSlotTotal.getChannelName())
                        .slotName(errSlotTotal.getSlotName())
                        .percent(Double.toString(slotPercent))
                        .errorTotal(slotTotal.intValue())
                        .timeRange(beginTime + "~" + endTime)
                        .errType(errSlotTotal.getErrType())
                        .build();
                if (errSlotTotal.getErrType() == 1 && slotPercent >= 5D) {
                    errdata.setAlarmType("未替换坐标");
                    alarmList.add(errdata);
                }
                if (errSlotTotal.getErrType() == 2 && slotPercent >= 0.1D) {
                    errdata.setAlarmType("点击坐标值超出广告位范围");
                    alarmList.add(errdata);
                }
                if (errSlotTotal.getErrType() == 3 && slotPercent >= 0.1D) {
                    errdata.setAlarmType("点击坐标数值非数值");
                    alarmList.add(errdata);
                }
                if (errSlotTotal.getErrType() == 4 && slotPercent >= 5D) {
                    errdata.setAlarmType("点击坐标数值非整形");
                    alarmList.add(errdata);
                }

            }
            // 邮件通知
            if (!CollectionUtils.isEmpty(alarmList)) {
                //Boolean flag = redis.hasKey(RedisConstants.CLK_MACRO_ERROR);
                //Map<String, String> notifyMap = new HashMap<>();
                //alarmList.forEach(item -> notifyMap.put(item.getSlotId() + "_" + item.getErrType(), item.getSlotId().toString()));
                //redis.opsForHash().putAll(RedisConstants.CLK_MACRO_ERROR, notifyMap);
                //if (Boolean.FALSE.equals(flag)) {
                //    redis.expire(RedisConstants.CLK_MACRO_ERROR, MorningTimerUtil.getZeroPointS(), TimeUnit.SECONDS);
                //}

                List<Map<String, String>> list = new ArrayList<>(alarmList.size());
                for (LogErrAdWidthHighAlarm adWidthHighAlarm : alarmList) {
                    Map<String, String> alarmMap = new HashMap<>();
                    alarmMap.put("slotId", adWidthHighAlarm.getSlotId().toString());
                    alarmMap.put("slotName", adWidthHighAlarm.getSlotName());
                    alarmMap.put("channelName", adWidthHighAlarm.getChannelName());
                    alarmMap.put("errorTotal", adWidthHighAlarm.getErrorTotal().toString());
                    alarmMap.put("errorPercent", adWidthHighAlarm.getPercent() + "%");
                    alarmMap.put("alarmPercent", adWidthHighAlarm.getAlarmPercent() + "%");
                    alarmMap.put("alarmType", adWidthHighAlarm.getAlarmType());
                    alarmMap.put("timeRange", adWidthHighAlarm.getTimeRange());
                    list.add(alarmMap);
                }
                // 发送邮件提醒
                if (!CollectionUtils.isEmpty(list)) {
                    Context context = new Context();
                    context.setVariable("alarmList", list);
                    String text = templateEngine.process("adWidthHighWarning", context);
                    websiteMessageService.sendEmail(text, 9);
                }
            }
        } catch (Exception e) {
            log.error("saveAdWidthHighAlarmData error:{}", e.getMessage(), e);
            XxlJobHelper.handleFail("saveAdWidthHighAlarmData error" + e.getMessage());
        } finally {
            redis.unlink(lockKey);
        }
    }


    @XxlJob("sendAdWidthHighAlarmData")
    //@GetMapping("/sendAdWidthHighAlarmData")
    public void alarmSlotAdWidthHigh() {
        String lockKey = "admin{sendAdWidthHighAlarmData}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }
        try {
            List<LogErrAdWidthHighAlarmListRes> alarmDataList = adWidthHighAlarmService.listBySendStatus();
            if (CollectionUtils.isEmpty(alarmDataList)) {
                return;
            }

            List<Integer> alarmIds = new ArrayList<>(alarmDataList.size());
            List<Map<String, String>> list = new ArrayList<>(alarmDataList.size());
            for (LogErrAdWidthHighAlarmListRes adWidthHighAlarm : alarmDataList) {
                Map<String, String> alarmMap = new HashMap<>();
                alarmMap.put("slotId", adWidthHighAlarm.getSlotId().toString());
                alarmMap.put("slotName", adWidthHighAlarm.getSlotName());
                alarmMap.put("errorTotal", adWidthHighAlarm.getErrorTotal().toString());
                alarmMap.put("errorPercent", adWidthHighAlarm.getPercent() + "%");
                alarmMap.put("alarmPercent", adWidthHighAlarm.getAlarmPercent() + "%");
                alarmMap.put("timeRange", adWidthHighAlarm.getTimeRange());
                list.add(alarmMap);
                alarmIds.add(adWidthHighAlarm.getId());
            }

            // 发送邮件提醒
            if (!CollectionUtils.isEmpty(list)) {
                Context context = new Context();
                context.setVariable("alarmList", list);
                String text = templateEngine.process("adWidthHighWarning", context);
                websiteMessageService.sendEmail(text, 9);
                XxlJobHelper.log("发送告警邮件成功！");
            }

            // 修改告警状态
            adWidthHighAlarmService.updateSendStatus(alarmIds);
        } catch (Exception e) {
            e.getStackTrace();
            log.error("sendAdWidthHighAlarmData error:{}", e.getMessage());
            XxlJobHelper.handleFail("sendAdWidthHighAlarmData error" + e.getMessage());
        } finally {
            redis.unlink(lockKey);
        }

    }

}
