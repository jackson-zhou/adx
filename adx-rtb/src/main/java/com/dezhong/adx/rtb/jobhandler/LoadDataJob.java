package com.dezhong.adx.rtb.jobhandler;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.manager.RequestServiceManager;
import com.dezhong.adx.rtb.manager.didi.DidiParamAdapter;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.support.prometheus.PrometheusComponent;
import com.dezhong.adx.rtb.util.MonitorUtil;
import com.dezhong.adx.rtb.util.NetUtil;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 定时刷新数据
 *
 * @author by cjf on 2021/4/11.
 */
@Component
public class LoadDataJob {
    private final Logger elog = LoggerFactory.getLogger("error");
    private final Logger log = LoggerFactory.getLogger(getClass());

    @Resource
    private StringRedisTemplate redis;


    @XxlJob("resetThreadPool")
    public void reset() {
        XxlJobHelper.log("重置 poolReqGauge、dspResNumberGauge、dspReqStateGauge、dspReqTimeGauge、dspReqSuccessOrFail 线程池 begin");
        MonitorUtil.reset();
        XxlJobHelper.log("重置 poolReqGauge、dspResNumberGauge、dspReqStateGauge、dspReqTimeGauge、dspReqSuccessOrFail 线程池 end");
    }

    /**
     * 线程池监控以及qps每秒的重置信息
     */
    @XxlJob("threadPoolHealthContributor")
    public void threadPoolHealthContributor() {
        XxlJobHelper.log("threadPoolHealthContributor begin");
        log.info("线程池监控以及qps每秒的重置信息开始");
        if (MonitorUtil.toggle) {
            //设置开关
            MonitorUtil.toggle = false;
            //重置数值，给下一秒设置做准备
            //MonitorUtil.qpsMap1.forEach((key, value) -> PrometheusComponent.getInstance().qpsGauge().labels(key).set(0));
            qpsMapIterator(MonitorUtil.qpsMap1, true);

            //把上一秒获取到的数据添加给监控
            //MonitorUtil.qpsMap2.forEach((key, value) -> PrometheusComponent.getInstance().qpsGauge().labels(key).set(value));
            qpsMapIterator(MonitorUtil.qpsMap2, false);

            //清空即将过去这一秒的map集合
            //MonitorUtil.qpsMap1.clear();
        } else {
            MonitorUtil.toggle = true;
            //MonitorUtil.qpsMap2.forEach((key, value) -> PrometheusComponent.getInstance().qpsGauge().labels(key).set(0));
            qpsMapIterator(MonitorUtil.qpsMap2, true);
            //把上一秒获取到的数据添加给监控
            //MonitorUtil.qpsMap1.forEach((key, value) -> PrometheusComponent.getInstance().qpsGauge().labels(key).set(value));
            qpsMapIterator(MonitorUtil.qpsMap1, false);

            //MonitorUtil.qpsMap2.clear();
        }
        //调用转发线程池监控
        MonitorUtil.monitorThReadPool(RequestServiceManager.executors);
        XxlJobHelper.log("threadPoolHealthContributor end");
    }

    /**
     * 刷新系统内存数据
     */
    @XxlJob("refrshMemoryData")
    public void refrshMemoryData() {
        XxlJobHelper.log("refrshMemoryData start");
        try {
            if (Boolean.TRUE.equals(redis.hasKey(RedisConstants.DATA_REFRESH))) {
                Thread.sleep(5000);
                SystemMemory.init();
                redis.unlink(RedisConstants.DATA_REFRESH);
                DidiParamAdapter.DMP_SWITCH = true;
            }
        } catch (Exception e) {
            elog.error("refrshMemoryData error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
        XxlJobHelper.log("refrshMemoryData end");
    }


    @XxlJob("initData")
    public void initData() {
        XxlJobHelper.log("SystemMemory load begin");
        try {
            SystemMemory.init();
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
        XxlJobHelper.log("SystemMemory load end");
    }


    /**
     * 获取个推token
     * DOC：https://www.abeacon.com/docs/detail?category=traffic_query_api
     */
    @XxlJob("initGedengToken")
    public void initGedengToken() {
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{initGedengToken}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 1, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("initGedengToken begin");
            String user_code = "didi_shidai";
            String auth_code = "9PbG1jNs1i18179ze28Dy4";
            long timestamp = System.currentTimeMillis();
            String timestampMd5 = DigestUtils.md5DigestAsHex(Long.toString(timestamp).getBytes(StandardCharsets.UTF_8));
            String sign1 = DigestUtils.md5DigestAsHex((user_code + timestampMd5).getBytes(StandardCharsets.UTF_8));
            String sign2 = DigestUtils.md5DigestAsHex((user_code + auth_code + timestampMd5).getBytes(StandardCharsets.UTF_8));
            Map<String, Object> param = new HashMap<>();
            param.put("user_code", user_code);
            param.put("sign1", sign1);
            param.put("sign2", sign2);
            param.put("timestamp", timestamp);
            String content = NetUtil.httpGet("http://dmp-bullet.getui.com/accesser/auth", param);
            if (StringUtils.hasText(content)) {
                JSONObject result = JSON.parseObject(content);
                if (result.getInteger("code") == 0) {
                    redis.opsForValue().set(RedisConstants.GETUI_TOKEN, result.getString("access_token"));
                    // 刷新内存数据
                    redis.opsForValue().setIfAbsent(RedisConstants.DATA_REFRESH, RedisConstants.DATA_REFRESH);
                }
            }

        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("initGedengToken end");
        }
    }

    /**
     *  HashMap 迭代器
     *  解决，HashMap.forEach() ConcurrentModificationException
     */
    private void qpsMapIterator(Map<String, Integer> qpsMap, boolean clearFlag) {
        Iterator<Map.Entry<String, Integer>> qpsMapIterator = qpsMap.entrySet().iterator();
        XxlJobHelper.log("qpsMapIterator size:{},clearFlag:{}",qpsMap.size(),clearFlag);
        if (clearFlag) {
            while (qpsMapIterator.hasNext()) {
                Map.Entry<String, Integer> qpsMapEntry = qpsMapIterator.next();
                PrometheusComponent.getInstance().qpsGauge().labels(qpsMapEntry.getKey()).set(0);
            }
            qpsMap.clear();
            return;
        }
        while (qpsMapIterator.hasNext()) {
            Map.Entry<String, Integer> qpsMapEntry = qpsMapIterator.next();
            PrometheusComponent.getInstance().qpsGauge().labels(qpsMapEntry.getKey()).set(qpsMapEntry.getValue());
        }
    }

}
