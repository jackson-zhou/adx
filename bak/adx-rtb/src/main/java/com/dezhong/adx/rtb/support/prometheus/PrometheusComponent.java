package com.dezhong.adx.rtb.support.prometheus;

import com.dezhong.adx.rtb.support.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.prometheus.client.CollectorRegistry;
import io.prometheus.client.Gauge;
import io.prometheus.client.Histogram;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.actuate.autoconfigure.metrics.MeterRegistryCustomizer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Szl
 * @date 2022/6/27 19:54
 */
@Configuration
public class PrometheusComponent implements ApplicationContextAware {

    @Bean
    MeterRegistryCustomizer<MeterRegistry> configurer(@Value("${spring.application.name}") String applicationName) {
        return (registry) -> registry.config().commonTags("application", applicationName);
    }

    private static PrometheusComponent instance;


    /**
     * 请求总数
     */
    private static Counter reqCounter;

    /**
     * 每秒qps统计
     */
    private Gauge qpsReqGauge;

    /**
     * 线程统计情况
     */
    private Gauge poolReqGauge;

    /**
     * 统计平均 qps 每秒时长
     */
    private Gauge reqTimeGauge;

    /**
     * 预算填充数量与无填充数
     */
    private Gauge dspResNumberGauge;

    /**
     * 预算请求响应的code码
     */
    private Gauge dspReqStateGauge;

    /**
     * 预算请求耗时
     */
    private Gauge dspReqTimeGauge;

    /**
     * 预算请求成功数
     */
    private Gauge dspReqSuccessOrFail;

    /**
     * 直方图，请求分布情况
     */
    private Histogram reqLatencyHistogram;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        instance = this;
        CollectorRegistry collectorRegistry = applicationContext.getBean(CollectorRegistry.class);
        qpsReqGauge = Gauge.build()
                .name("rtb_rest_inprogress_req").labelNames("channelName")
                .help("每秒请求数量").register(collectorRegistry);

        poolReqGauge = Gauge.build()
                .name("sum_pool_executor_service").labelNames("type")
                .help("线程池监控").register(collectorRegistry);

        reqTimeGauge = Gauge.build()
                .name("rtb_rest_inprogress_time").labelNames("channelName")
                .help("qps每秒平均时长").register(collectorRegistry);




        dspResNumberGauge = Gauge.build()
                .name("rtb_rest_inprogress_dsp_res_or_on").labelNames("dspName", "state")
                .help("DSP填充数与无填充数").register(collectorRegistry);

        dspReqStateGauge = Gauge.build()
                .name("rtb_rest_inprogress_dsp_state").labelNames("dspName", "code")
                .help("DSP请求状态码").register(collectorRegistry);

        dspReqTimeGauge = Gauge.build()
                .name("rtb_rest_inprogress_dsp_req_time").labelNames("dspName")
                .help("DSP请求消耗时长MS").register(collectorRegistry);

        dspReqSuccessOrFail = Gauge.build()
                .name("rtb_rest_inprogress_dsp_req_success_or_fail").labelNames("dspName", "state")
                .help("DSP请求成功数与失败数").register(collectorRegistry);
    }

    public static PrometheusComponent getInstance() {
        return instance;
    }

    public Counter counter() {
        return reqCounter;
    }

    public Gauge qpsGauge() {
        return qpsReqGauge;
    }

    public Gauge poolReqGauge(){return poolReqGauge;}

    public Gauge reqTimeGauge(){
        return reqTimeGauge;
    }

    public Gauge dspResNumberGauge(){
        return dspResNumberGauge;
    }

    public Gauge dspReqStateGauge(){
        return dspReqStateGauge;
    }

    public Gauge dspReqTimeGauge(){
        return dspReqTimeGauge;
    }

    public Gauge dspReqSuccessOrFail() { return dspReqSuccessOrFail;}

    public Histogram histogram() {
        return reqLatencyHistogram;
    }
}
