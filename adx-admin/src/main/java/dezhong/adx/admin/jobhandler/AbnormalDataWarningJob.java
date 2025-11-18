package com.dezhong.adx.admin.jobhandler;

import com.dezhong.adx.admin.service.helper.AbnormalDataHelper;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * @author by cjf on 2021/12/10.
 */
@Async
@Slf4j
@Component
public class AbnormalDataWarningJob {
    @Resource
    private AbnormalDataHelper abnormalDataHelper;
    @Resource
    private StringRedisTemplate redis;


    /**
     * 每天凌晨 4 监测异常数据
     */
    @XxlJob("cpmWarning")
    public void cpmWarning() {
/*        String lockKey = "admin{cpmWarning}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/

        try {
            abnormalDataHelper.statisticalAbnormalData();
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
            //elog.error("cpmWarning error:{}", e.getMessage(), e);
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }


    /**
     * ua 上报和请求不一致预警
     */
    @XxlJob("uaWarning")
    public void uaWarning() {
        try {
            XxlJobHelper.log("uaWarning start");
            abnormalDataHelper.statisticalAbnormalUaData();
            XxlJobHelper.log("uaWarning end");
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }


}
