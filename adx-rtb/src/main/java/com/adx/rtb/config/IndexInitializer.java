package com.adx.rtb.config;

import com.adx.rtb.domain.slot.index.IndexDataLoader;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 索引初始化器
 * 在应用启动时加载所有索引
 */
@Slf4j
@Component
public class IndexInitializer implements CommandLineRunner {

    private final IndexDataLoader indexDataLoader;

    public IndexInitializer(IndexDataLoader indexDataLoader) {
        this.indexDataLoader = indexDataLoader;
    }

    @Override
    public void run(String... args) {
        log.info("Starting index initialization...");
        try {
            indexDataLoader.init();
            log.info("Index initialization completed successfully");
        } catch (Exception e) {
            log.error("Failed to initialize indexes", e);
            throw new RuntimeException("Index initialization failed", e);
        }
    }
}

