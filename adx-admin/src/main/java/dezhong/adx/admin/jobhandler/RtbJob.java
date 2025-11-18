package com.dezhong.adx.admin.jobhandler;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.dao.entity.LogBidReqInfo;
import com.dezhong.adx.admin.dao.entity.LogBidResInfo;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidReqInfoService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidResInfoService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBlackUsersService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * RTB 定时任务。后期迁移定时任务项目上
 *
 * @author by cjf on 2022/02/26.
 */
@Async
@Slf4j
@Component
public class RtbJob {
    private final static Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private LogBidReqInfoService logBidReqInfoService;
    @Resource
    private LogBlackUsersService logBlackUsersService;
    @Resource
    private LogBidResInfoService logBidResInfoService;

    @XxlJob("consumeReqLog")
    public void consumeReqLog() {

/*        String lockKey = "adm{consumeReqLog}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }*/

        try {
            XxlJobHelper.log("consumeReqLog");
            while (true) {
                Long count = redis.opsForList().size(RedisConstants.DATA_REQUEST_INFO);
                if (count == null || count < 0) {
                    break;
                }
                List<LogBidReqInfo> datas = new ArrayList<>();
                List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REQUEST_INFO, 0, 200);
                if (CollectionUtils.isEmpty(jsons)) {
                    return;
                }
                jsons.forEach(p -> {
                    LogBidReqInfo item = JSON.parseObject(p, LogBidReqInfo.class);
                    datas.add(item);
                });
                if (!CollectionUtils.isEmpty(datas)) {
                    try {
                        logBidReqInfoService.addLogBidReqInfo(datas);
                    } catch (Exception e) {
                        XxlJobHelper.log(e);
                        XxlJobHelper.log("consumeReqLog data:{}", JSON.toJSONString(datas));
                        XxlJobHelper.handleFail(e.getMessage());
                    }
                    redis.opsForList().trim(RedisConstants.DATA_REQUEST_INFO, jsons.size(), -1);
                }
            }
        } catch (Exception e) {
            //elog.error("consumeReqLog：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.delete(lockKey);
        }*/
    }


    @XxlJob("consumeResLog")
    public void consumeResLog() {

/*        String lockKey = "adm{consumeResLog}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }*/

        try {
            XxlJobHelper.log("consumeResLog");
            while (true) {
                Long count = redis.opsForList().size(RedisConstants.DATA_REQUEST_MATERIAL);
                if (count == null || count < 0) {
                    break;
                }
                List<LogBidResInfo> datas = new ArrayList<>();
                List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REQUEST_MATERIAL, 0, 200);
                if (CollectionUtils.isEmpty(jsons)) {
                    return;
                }
                jsons.forEach(p -> {
                    LogBidResInfo item = JSON.parseObject(p, LogBidResInfo.class);
                    datas.add(item);
                });
                if (!CollectionUtils.isEmpty(datas)) {
                    try {
                        logBidResInfoService.addLogBidResInfo(datas);
                    } catch (Exception e) {
                        XxlJobHelper.log(e);
                        XxlJobHelper.log("consumeResLog data:{}",JSON.toJSONString(datas));
                        XxlJobHelper.handleFail(e.getMessage());
                    }
                    redis.opsForList().trim(RedisConstants.DATA_REQUEST_MATERIAL, jsons.size(), -1);
                }
            }
        } catch (Exception e) {
            //elog.error("consumeResLog：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.delete(lockKey);
        }*/
    }

    /**
     * 每天凌晨 9 跑黑名单用数据
     */
    @XxlJob("loadBlackUser")
    public void loadBlackUser() {
/*        String lockKey = "admin{loadBlackUser}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/

        try {
            logBlackUsersService.loadBlackUser();
            logBlackUsersService.resetBlackData();
        } catch (Exception e) {
            //elog.error("loadBlackUser error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

    /**
     * 每天凌晨 8 跑滴滴有唤起用户
     */
    @XxlJob("loadDidiDpUser")
    public void loadDidiDpUser() {
/*        String lockKey = "admin{loadDidiDpUser}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 10, TimeUnit.MINUTES);
        if (check != null && !check) {
            return;
        }*/

        try {
            logBlackUsersService.loadDidiDpUser();
        } catch (Exception e) {
            //elog.error("loadDidiDpUser error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } /*finally {
            redis.unlink(lockKey);
        }*/
    }

}
