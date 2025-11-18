package com.adx.rtb.domain.slot.index;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 索引数据加载器
 * 迁移自旧代码的 IndexDataLoader
 */
@Slf4j
@Component
public class IndexDataLoader {

    private final StringRedisTemplate redis;
    private static final List<Parser> parsers = new ArrayList<>();

    public IndexDataLoader(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public static void register(Parser parser) {
        if (parser != null && !parsers.contains(parser)) {
            parsers.add(parser);
        }
    }

    /**
     * 初始化所有索引
     */
    public void init() {
        log.info("IndexDataLoader start");
        parsers.forEach(Parser::initParser);
        log.info("IndexDataLoader end");
    }

    /**
     * 重新加载所有索引
     */
    public void reload() {
        log.info("IndexDataLoader reload start");
        parsers.forEach(Parser::initParser);
        log.info("IndexDataLoader reload end");
    }
}

