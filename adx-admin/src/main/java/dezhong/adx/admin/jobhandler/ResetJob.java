package com.dezhong.adx.admin.jobhandler;

import com.dezhong.adx.admin.service.wrapper.report.FeedbackService;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * @author by cjf on 2024/06/10.
 */
@Async
@Slf4j
@Component
public class ResetJob {
    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private FeedbackService feedbackService;


    //@Scheduled(cron = "0 10 0 * * ? ")
    @XxlJob("deleteFeedbackDay")
    public void deleteFeedbackDay() {

        try {
            log.info("deleteFeedbackDay start");
            feedbackService.deleteFeedbackDay();
        } catch (Exception e) {
            elog.error("deleteFeedbackDay error:{}", e.getMessage(), e);
        }finally {
            log.info("deleteFeedbackDay end");
        }

    }
}
