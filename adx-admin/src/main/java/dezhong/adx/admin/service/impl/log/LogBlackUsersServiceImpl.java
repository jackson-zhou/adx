package com.dezhong.adx.admin.service.impl.log;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.BlackConstants;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.SystemConstants;
import com.dezhong.adx.admin.dao.entity.LogBlackUsers;
import com.dezhong.adx.admin.dao.mapper.LogBlackUsersMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBlackUsersService;
import com.dezhong.adx.admin.util.StringUtil;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

/**
 * (LogBlackUsers)表服务实现类
 *
 * @author cjf
 * @since 2022-03-06 22:37:09
 */
@Service
public class LogBlackUsersServiceImpl extends ServiceImpl<LogBlackUsersMapper, LogBlackUsers> implements LogBlackUsersService {

    @Resource
    private StringRedisTemplate redis;


    @Override
    public void loadBlackUser() {
        String yesterday = DateUtil.yesterday().toString(DatePattern.NORM_DATE_PATTERN);
        loadBlackIp(yesterday);
        loadBlackUser(yesterday);
        loadBalckUserIpIncon(yesterday);
    }

    @Override
    public void resetBlackData() {
        resetBlackDataProcess(SystemConstants.USER_BLACK_IP_BUCKET, RedisConstants.USER_BLACK_IP);
        resetBlackDataProcess(SystemConstants.USER_BLACK_BUCKET, RedisConstants.USER_BLACK);
    }

    @Override
    public void loadDidiDpUser() {
        String day = DateUtil.yesterday().toString(DatePattern.NORM_DATE_PATTERN);
        List<String> users = this.baseMapper.loadDidiDpUser(day);
        if (CollectionUtils.isNotEmpty(users)) {
            users.forEach(userid -> {
                String md5 = DigestUtils.md5DigestAsHex(userid.getBytes(StandardCharsets.UTF_8));
                redis.opsForHash().put(RedisConstants.USER_ORIEN_DIDI + StringUtil.hashModulo(md5,
                        SystemConstants.USER_ORIEN_DIDI_BUCKET), md5, "com.sdu.didi.psnger");
            });
        }
    }

    public void resetBlackDataProcess(int bucket, String redisKey) {
        for (int i = 0; i < bucket; i++) {
            Set<Object> keys = redis.opsForHash().keys(redisKey + i);
            for (Object key : keys) {
                Long time = redis.opsForHash().increment(redisKey + i, key, -1);
                if (time <= 0) {
                    redis.opsForHash().delete(redisKey + i, key);
                }
            }
        }
    }


    private void loadBlackIp(String day) {
        getBaseMapper().addBlackIp();
        // 单IP单点位曝光频次过高,超过5次
        pageLoadBlack(day, RedisConstants.USER_BLACK_IP, SystemConstants.USER_BLACK_IP_BUCKET, BlackConstants.IP_FREQUENCY, 7);
    }

    private void loadBlackUser(String day) {
        getBaseMapper().addBlackUser();
        // 加载高频曝光用户
        pageLoadBlack(day, RedisConstants.USER_BLACK, SystemConstants.USER_BLACK_BUCKET, BlackConstants.USER_FREQUENCY, 7);
    }

    /**
     * 加载用户黑名单，ip和上报不一致
     *
     * @param day 日期
     */
    private void loadBalckUserIpIncon(String day) {
        getBaseMapper().addBalckUserIpIncon();
        // 加载ip和上报不一致用户
        pageLoadBlack(day, RedisConstants.USER_BLACK, SystemConstants.USER_BLACK_BUCKET, BlackConstants.IP_INCONSISTENT, 1);

    }

    private void pageLoadBlack(String day, String redisKey, Integer bucket, Integer blackType, Integer blackDay) {
        LambdaQueryWrapper<LogBlackUsers> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LogBlackUsers::getDateRes, day);
        queryWrapper.eq(LogBlackUsers::getBlackType, blackType);
        // 创建 Page 对象
        int currentPage = 1; // 当前页
        int pageSize = 5000; // 每页记录数
        boolean hasMoreData = true;
        while (hasMoreData) {
            Page<LogBlackUsers> page = new Page<>(currentPage, pageSize);
            List<LogBlackUsers> records = getBaseMapper().selectPage(page, queryWrapper).getRecords();
            if (records.isEmpty()) {
                hasMoreData = false;
            } else {
                records.forEach(item -> {
                    if (Boolean.FALSE.equals(redis.opsForHash().hasKey(redisKey + StringUtil.hashModulo(item.getUserId(),
                            bucket), item.getUserId()))) {
                        redis.opsForHash().increment(redisKey + StringUtil.hashModulo(item.getUserId(),
                                bucket), item.getUserId(), blackDay);
                    }
                });
                // 更新当前页码，为下一次查询做准备
                currentPage++;
            }
        }
    }


}

