package com.dezhong.adx.rtb.service.helper;

import cn.hutool.core.util.RandomUtil;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;

/**
 * @author by cjf on 2022/05/05.
 */
@Component
public class RedisServiceHelper {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private RedisTemplate<String, Serializable> redis;
    @Resource(name = "byteRedisTemplate")
    private RedisTemplate<String, byte[]> byteRedis;

    private RedisScript<Boolean> limitScript;


    @PostConstruct
    public void initScript() {
        limitScript = RedisScript.of(new ClassPathResource("redis.script/qps-limit.lua"), Boolean.class);
    }

    /**
     * qps 限制
     *
     * @param key         key
     * @param limitCount  限制个数
     * @param limitPeriod 时间（秒）
     * @return ture 表示不限制
     */
    public boolean qpsLimit(String key, Integer limitCount, Integer limitPeriod) {
        try {
            return Boolean.TRUE.equals(redis.execute(limitScript, Collections.singletonList(key), limitCount, limitPeriod));
        } catch (Throwable e) {
            elog.error("qpsLimit error:{}", e.getLocalizedMessage());
            return false;
        }
    }


    /**
     * 域名获取 Code
     *
     * @param domainName 域名
     * @return Code
     */
    public String getDomainCodeMap(String domainName) {
        if (StringUtil.isEmpty(domainName)) {
            return null;
        }
        String domainCode = SystemMemory.DOMAIN_NAME_MAP.get(domainName);
        if (StringUtil.isEmpty(domainCode)) {
            Object redisVal = redis.opsForHash().get(RedisConstants.DOMAIN_NAME_MAP, domainName);
            if (ObjectUtil.isEmpty(redisVal)) {
                domainCode = RandomUtil.randomString(8);
                redis.opsForHash().putIfAbsent(RedisConstants.DOMAIN_NAME_MAP, domainName, domainCode);
                redis.opsForHash().putIfAbsent(RedisConstants.DOMAIN_NAME_CODE_MAP, domainCode, domainName);
            } else {
                domainCode = redisVal.toString();
            }
            SystemMemory.DOMAIN_NAME_MAP.put(domainName, domainCode);
            SystemMemory.DOMAIN_NAME_CODE_MAP.put(domainCode, domainName);
        }
        return domainCode;
    }

    /**
     * Code 获取域名
     *
     * @param domainCode Code
     * @return 域名
     */
    public String getDomainNameMap(String domainCode) {
        if (StringUtil.isEmpty(domainCode)) {
            return null;
        }
        String domainName = SystemMemory.DOMAIN_NAME_CODE_MAP.get(domainCode);
        if (StringUtil.isEmpty(domainName)) {
            Object redisVal = redis.opsForHash().get(RedisConstants.DOMAIN_NAME_CODE_MAP, domainCode);
            if (ObjectUtil.isEmpty(redisVal)) {
                elog.error("getDomainCodeMap error code:{}", domainCode);
            } else {
                domainName = redisVal.toString();
            }
            SystemMemory.DOMAIN_NAME_MAP.put(domainName, domainCode);
            SystemMemory.DOMAIN_NAME_CODE_MAP.put(domainCode, domainName);
        }
        return domainName;
    }


    /**
     * 匹配人群
     *
     * @param deviceIdMd5     设备id md5 字符串值
     * @param deviceIdMd5Byte 设备id md5 byte
     * @param tagIndex        TagIndexConstants
     * @return true 表示命中
     */
    public boolean matchDMP(String deviceIdMd5, byte[] deviceIdMd5Byte, int tagIndex) {
        String ikey = RedisConstants.USER_DMP + StringUtil.hashModulo(deviceIdMd5, SystemConstants.USER_DPM_BUCKET);
        Object indexData = byteRedis.opsForHash().get(ikey, deviceIdMd5Byte);
        if (indexData == null) {
            return false;
        }
        BitSet bitSet = BitSet.valueOf((byte[]) indexData);
        return bitSet.get(tagIndex);
    }


}
