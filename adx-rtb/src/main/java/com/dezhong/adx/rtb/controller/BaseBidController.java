package com.dezhong.adx.rtb.controller;

import com.dezhong.adx.rtb.service.BiddingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.UUID;

/**
 * 竞价请求响应父类
 *
 * @author by cjf on 2021/04/04.
 */
@Component
public abstract class BaseBidController {
    protected final Logger elog = LoggerFactory.getLogger("error");
    protected final Logger log = LoggerFactory.getLogger(getClass());

    @Resource
    protected BiddingService biddingService;

    /**
     * 获取竞价响应ID
     *
     * @return 竞价响应ID
     */
    protected static String getBidId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

}
