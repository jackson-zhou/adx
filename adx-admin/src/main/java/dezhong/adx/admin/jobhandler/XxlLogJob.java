package com.dezhong.adx.admin.jobhandler;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.XxlLogService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @author by wenfang.shen on 2023/1/21
 */
@Slf4j
@Component
public class XxlLogJob {

    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private XxlLogService xxlLogService;

    @Resource
    private StringRedisTemplate redis;

    @XxlJob("truncateLogTab")
    public void truncateLogTab() {
        XxlJobHelper.log("truncateLogTab begin");

        String lockKey = "admin{truncateLogTab}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            xxlLogService.truncateLog();
        } catch (Exception e) {
            elog.error("truncateLogTab error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("truncateLogTab end");
        }
    }
}
