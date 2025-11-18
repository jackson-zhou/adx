package com.adx.rtb.domain.dsp.adapter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

/**
 * DSP 适配器注册表
 * 根据 DSP ID 查找对应的 RequestService 实现
 */
@Slf4j
@Component
public class DspAdapterRegistry {

    private final ApplicationContext applicationContext;
    private final Map<Integer, RequestService> adapters = new HashMap<>();

    public DspAdapterRegistry(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @PostConstruct
    public void init() {
        // 注册所有 RequestService 实现
        // 注意：这里需要根据实际的 DSP ID 来注册
        // 暂时通过类名或配置来映射，后续可以通过注解或配置文件来管理
        
        // 示例：手动注册几个主要的 DSP 适配器
        // 实际应该从数据库或配置中读取 DSP ID 和适配器的映射关系
        Map<String, RequestService> beans = applicationContext.getBeansOfType(RequestService.class);
        for (RequestService service : beans.values()) {
            String beanName = service.getClass().getSimpleName();
            // 根据类名推断 DSP ID（简化实现，实际应该通过配置）
            if (beanName.contains("KuaiShou")) {
                register(2009, service); // 快手 DSP ID
            } else if (beanName.contains("GuangDianTong")) {
                register(2010, service); // 广点通 DSP ID
            } else if (beanName.contains("BaiDu")) {
                // 百度可能需要特殊的处理
            }
        }
        log.info("DSP 适配器注册完成，共注册 {} 个适配器", adapters.size());
    }

    /**
     * 根据 DSP ID 获取适配器
     */
    public RequestService getAdapter(Integer dspId) {
        return adapters.get(dspId);
    }

    /**
     * 注册适配器
     */
    public void register(Integer dspId, RequestService adapter) {
        adapters.put(dspId, adapter);
    }
}

