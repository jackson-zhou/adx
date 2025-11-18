package com.dezhong.adx.admin.service.helper;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.SystemConstants;
import com.dezhong.adx.admin.controller.bean.req.task.DauUserClearReq;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author by wenfang.shen on 2023/6/8
 */
@Slf4j
@Service
public class TaskService {

    @Resource
    private StringRedisTemplate redis;

    @Async
    public void dauUserClear(DauUserClearReq req) {
        log.info("dauUserClear begin");
        DateTime bDate = DateUtil.parse(req.getBeginDate(), DatePatternExpand.NORM_DATE_FORMAT);
        DateTime eDate = DateUtil.parse(req.getEndDate(), DatePatternExpand.NORM_DATE_FORMAT);
        long days = DateUtil.betweenDay(bDate, eDate, true);
        if (days <= 0L) {
            return;
        }
        List<String> bucketPrefixList = new ArrayList<>();
        for (int day = 0; day <= days; day++) {
            String dayStr = DateUtil.format(DateUtil.offsetDay(bDate, day), DatePatternExpand.NORM_DATE_FORMAT);
            bucketPrefixList.add("r:dau:u:" + dayStr);
        }

        for (String bucketPrefix : bucketPrefixList) {
            long bTimes = System.currentTimeMillis();
            for (int i = 0; i <= SystemConstants.DAU_USER_BUCKET; i++) {
                redis.unlink(bucketPrefix + i);
            }
            log.info("dauUserClear task:{}, times:{}", bucketPrefix,System.currentTimeMillis() - bTimes);
        }

        log.info("dauUserClear end");

    }

}
