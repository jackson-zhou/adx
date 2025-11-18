package com.dezhong.adx.admin.jobhandler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.service.wrapper.report.ReportServiceCpa;
import com.xxl.job.core.handler.annotation.XxlJob;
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
import java.util.concurrent.TimeUnit;

/**
 * 数据合并
 *
 * @author by cjf on 2024/05/16.
 */
@Async
@Slf4j
@Component
public class DataMergeJob {
    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private ReportServiceCpa reportService;

    /**
     * 合并CPA临时表数据
     */
    //@Scheduled(cron = "0 0/1 * * * ?")
    @XxlJob("groupReportMinuteCpa")
    public void groupReportMinuteCpa() {
        String lockKey = "admin{groupReportMinuteCpa}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 50, TimeUnit.SECONDS);
        if (check != null && !check) {
            return;
        }
        try {
            log.info("groupReportMinuteCpa start");
            String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MINUTES)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.NORM_DATETIME_PATTERN));
            reportService.groupReportMinute(groupTime, 0);
            log.info("groupReportMinuteCpa end");
        } catch (Exception e) {
            elog.error("groupReportMinuteCpa error:{}", e.getMessage(), e);
        } finally {
            redis.unlink(lockKey);
        }
    }

    /**
     * 合并CPA报表数据
     */
    //@Scheduled(cron = "0 10 * * * ?")
    @XxlJob("groupReportCpa")
    public void groupReportCpa() {
        String lockKey = "admin{groupReportCpa}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }
        try {
            log.info("groupReportCpa start");
            String groupTime = LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
            reportService.groupReport(groupTime, 0);
            log.info("groupReportCpa end");
        } catch (Exception e) {
            elog.error("groupReportCpa error:{}", e.getMessage(), e);
        } finally {
            redis.unlink(lockKey);
        }
    }
}
