package com.dezhong.adx.rtb.index;

import com.dezhong.adx.rtb.support.SystemMemory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author by cjf on 2020/08/01.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class IndexDataLoader {

    @Resource
    private StringRedisTemplate redis;
    private static final List<Parser> services = new ArrayList<>();

    public static void register(Parser service) {
        if (service != null && !services.contains(service)) {
            services.add(service);
        }
    }

    public void init() {
        log.info("IndexDataLoader start");
        services.forEach(Parser::initParser);
        SystemMemory.TEMP_ORIEN.clear();
        String s = redis.opsForValue().get("r:t:da:tempOrien");
        if (StringUtils.hasText(s)) {
            for (String s1 : s.split(",")) {
                SystemMemory.TEMP_ORIEN.add(Integer.valueOf(s1));
            }
        }
        log.info("IndexDataLoader end ...");
    }

}
