package com.adx.rtb.domain.bid.service.impl;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.service.GlobalMatchService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 全局匹配服务实现
 * 迁移自旧代码的 GlobalMatch
 */
@Slf4j
@Service
public class GlobalMatchServiceImpl implements GlobalMatchService {

    @Value("${spring.profiles.active:prod}")
    private String active;

    // TODO: 注入依赖
    // private StringRedisTemplate redis;

    @Override
    public boolean matchRules(FullBidRequest request) {
        return matchBlackRules(request);
    }

    /**
     * 匹配黑名单规则
     * @param request 竞价请求
     * @return true 表示命中规则（需要过滤）
     */
    public boolean matchBlackRules(FullBidRequest request) {
        // 1. 环境检查
        if (!"dev".equals(active) && !"test".equals(active)) {
            request.setTest(0);
        }

        // 2. IMEI 规格检查
        if (StringUtils.hasText(request.getDevice().getDid())) {
            try {
                long imei = Long.parseLong(request.getDevice().getDid());
                if (imei > 870000000000000L || imei < 850000000000000L) {
                    if (Boolean.TRUE.equals(request.getFlagLog())) {
                        log.info("IMEI 规格异常：{}", imei);
                    }
                    return true;
                }
            } catch (NumberFormatException e) {
                log.info("IMEI 格式异常：{}", request.getDevice().getDid());
                return true;
            }
        }

        // 3. 白名单检查
        // if (SystemMemory.USER_WHITE.contains(request.getUserId())) {
        //     request.setTest(1);
        // }

        // 4. 测试模式直接通过
        if (request.getTest() != null && request.getTest() == 1) {
            return false;
        }

        // 5. 用户ID检查
        if (!StringUtils.hasText(request.getUserId())) {
            return true;
        }

        // 6. 黑名单检查
        // if (request.getNocheck() == null || request.getNocheck() == 0) {
        //     if (Boolean.TRUE.equals(redis.opsForHash().hasKey(..., request.getUserId()))) {
        //         if (Boolean.TRUE.equals(request.getFlagLog())) {
        //             log.info("黑名单过滤 userId:{}", request.getUserId());
        //         }
        //         return true;
        //     }
        // }

        return false;
    }
}

