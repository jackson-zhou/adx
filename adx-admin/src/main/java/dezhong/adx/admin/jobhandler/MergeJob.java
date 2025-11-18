package com.dezhong.adx.admin.jobhandler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.service.wrapper.slot.WebCoordDefineService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * @author zby  2022/6/2 17:26
 * 合并数据
 */
@Async
@Slf4j
@Component
@AllArgsConstructor
public class MergeJob {
    @Resource
    WebCoordDefineService  webCoordDefineService;
    private final static Logger elog = LoggerFactory.getLogger(MergeJob.class);
    @Resource
    private StringRedisTemplate redis;
    /**
     * 定时一小时合并宏替换次数表中的数据
     */
    @XxlJob("groupCoordDefine")
    public void groupCoordDefine() {
/*        String lockKey = "admin{groupCoordDefine}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("groupCoordDefine start");
            String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
            webCoordDefineService.groupByHour(groupTime, 0);
            XxlJobHelper.log("groupCoordDefine end");
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
            //elog.error("groupCoordDefine error:{}", e.getMessage(), e);
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

}
