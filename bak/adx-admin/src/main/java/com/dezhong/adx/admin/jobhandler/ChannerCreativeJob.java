package com.dezhong.adx.admin.jobhandler;

import com.dezhong.adx.admin.service.wrapper.creative.CreativeService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * @author by cjf on 2021/10/15.
 */
@Async
@Slf4j
@Component
@AllArgsConstructor
public class ChannerCreativeJob {

    private final static Logger elog = LoggerFactory.getLogger(ChannerCreativeJob.class);

    private final StringRedisTemplate redis;

    private final CreativeService creativeService;


    /**
     * 数据源：ADX-CPM-RTB 系统提交到 reids
     * 检查是否有DSP创意要提交审核
     */
    @XxlJob("checkDspCreativeSubmit")
    public void checkDspCreativeSubmit() {
/*        String lockKey = "admin{checkDspCreativeSubmit}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("checkDspCreativeSubmit start");
            creativeService.pushDspCreative();
            XxlJobHelper.log("checkDspCreativeSubmit end");
        } catch (Exception e) {
            //elog.error("checkDspCreativeSubmit error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

    /**
     * 检查创意是否要推送给渠道审核
     */
    @XxlJob("checkCreativePush")
    public void checkCreativePush() {
/*        String lockKey = "admin{checkCreativePush}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("checkCreativePush start");
            creativeService.checkCreativePush();
            XxlJobHelper.log("checkCreativePush end");
        } catch (Exception e) {
            //elog.error("checkCreativePush error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }


    /**
     * 检查创意渠道审核状态
     */
        @XxlJob("checkCreativeStatus")
    public void checkCreativeStatus() {
/*        String lockKey = "admin{checkCreativeStatus}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/
        try {
            XxlJobHelper.log("checkCreativeStatus start");
            creativeService.checkCreativeStatus();
            XxlJobHelper.log("checkCreativeStatus end");
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
            //elog.error("checkCreativeStatus error:{}", e.getMessage(), e);
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }
}
