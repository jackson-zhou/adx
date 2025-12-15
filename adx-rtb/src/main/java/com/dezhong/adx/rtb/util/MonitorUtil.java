package com.dezhong.adx.rtb.util;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.controller.alliance.req.AllianceBidReq;
import com.dezhong.adx.rtb.support.prometheus.PrometheusComponent;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author Szl
 * @date 2022/7/6 16:41
 * 监控类
 */
@Slf4j
public class MonitorUtil {

    //请求时的时长记录变量使用 ThreadLocal 是应为 只有当前线程才能访问这个变量。不会因为并发问题而记录错乱时长。
    public static ThreadLocal<Long> reqTimeMs = new ThreadLocal<>();
    //当前收集qps信息。
    public static Map<String, Integer> qpsMap1 = new ConcurrentHashMap<>(128);
    //未来收集qps信息。
    public static Map<String, Integer> qpsMap2 = new ConcurrentHashMap<>(128);
    //布尔值用来切换添加到当前qps或者未来qps信息 默认不切换 true 为当前qps收集Map
    public static Boolean toggle = false;


    //当前收集qps时长信息。
    public static Map<String, List<Integer>> qpsTimeMap1 = new HashMap<>();
    //未来收集qps时长信息。
    public static Map<String, List<Integer>> qpsTimeMap2 = new HashMap<>();

    /**
     * 监控每秒qps
     *
     * @param slot Slot
     */
    public static void monitorQps(Slot slot) {
        //不管请求成功与失败，都是来请求了一次
        if (toggle) {
            qpsMap2.put(slot.getChannelName(), ObjectUtil.isNotEmpty(qpsMap2.get(slot.getChannelName())) ? qpsMap2.get(slot.getChannelName()) + 1 : 1);
        } else {
            qpsMap1.put(slot.getChannelName(), ObjectUtil.isNotEmpty(qpsMap1.get(slot.getChannelName())) ? qpsMap1.get(slot.getChannelName()) + 1 : 1);
        }



    }

    /**
     * 监控线程池
     *
     * @param executorService ExecutorService
     */
    public static void monitorThReadPool(ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        PrometheusComponent.getInstance().poolReqGauge().labels("核心线程数").set(threadPoolExecutor.getCorePoolSize());
        PrometheusComponent.getInstance().poolReqGauge().labels("活跃线程数").set(threadPoolExecutor.getActiveCount());
        PrometheusComponent.getInstance().poolReqGauge().labels("完成的任务数").set(threadPoolExecutor.getCompletedTaskCount());
        PrometheusComponent.getInstance().poolReqGauge().labels("线程数历史高峰线").set(threadPoolExecutor.getLargestPoolSize());
        PrometheusComponent.getInstance().poolReqGauge().labels("当前池中线程数").set(threadPoolExecutor.getPoolSize());
        PrometheusComponent.getInstance().poolReqGauge().labels("队列剩余空间数").set(threadPoolExecutor.getQueue().remainingCapacity());
        PrometheusComponent.getInstance().poolReqGauge().labels("队列中的任务").set(threadPoolExecutor.getQueue().size());
        PrometheusComponent.getInstance().poolReqGauge().labels("最大线程数").set(threadPoolExecutor.getMaximumPoolSize());
    }


    /**
     * Dsp计数方法
     *
     * @param dspName   本次请求的预算名称
     * @param code      请求响应的状态码
     * @param reqTimeMs 本次请求预算耗时单位（Ms）
     */
    public static void monitorDspCodeTime(String dspName, Integer code, Integer reqTimeMs) {
//        PrometheusComponent.getInstance().dspReqStateGauge().labels(dspName, code.toString()).inc();
//        PrometheusComponent.getInstance().dspReqTimeGauge().labels(dspName).set(reqTimeMs);
    }


    /**
     * 记录请求成功或失败
     * @param dspName        本次请求的预算名称
     * @param successOrFail     本次请求成功则为true，失败则为 false
     */
    public static void monitorDspReqSuccessOrFail(String dspName, Boolean successOrFail){
//        PrometheusComponent.getInstance().dspReqSuccessOrFail().labels(dspName, successOrFail ? "是" : "否").inc();
    }

    /**
     * 统计Dsp请求填充或者无填充信息
     *
     * @param dspName 本次请求的预算名称
     * @param isRes   是否填充，若本次请求填充了则给true 反之则false
     */
    public static void monitorDspIsRes(String dspName, Boolean isRes) {
        PrometheusComponent.getInstance().dspResNumberGauge().labels(dspName, isRes ? "是" : "否").inc();
    }


    /**
     * 重置并且回收数据，不用担心之前记录的数据会丢失。prometheus会记录之前的信息
     */
    public static void reset() {
        //每天00点重置线程池的数据   这里直接回收即可。
        PrometheusComponent.getInstance().poolReqGauge().clear();
        PrometheusComponent.getInstance().dspResNumberGauge().clear();
        PrometheusComponent.getInstance().dspReqStateGauge().clear();
        PrometheusComponent.getInstance().dspReqTimeGauge().clear();
        PrometheusComponent.getInstance().dspReqSuccessOrFail().clear();
    }


    public static void qpsTimeCount(String channelName, Map<String, List<Integer>> qpsTime, Integer reqTime) {
        List<Integer> averageTimes = new ArrayList<>();
        averageTimes.add(reqTime);
        averageTimes.addAll(CollectionUtil.isNotEmpty(qpsTime.get(channelName)) ? qpsTime.get(channelName) : new ArrayList<>());
        qpsTime.put(channelName, averageTimes);
//        System.out.println(qpsTime.get(channelName));
    }

    /**
     * 统计Qps每秒平均时长
     *
     * @param channelName String
     * @param reqTime     Integer
     */
    public static void monitorQpsTime(String channelName, Integer reqTime) {
        if (toggle) {
            qpsTimeCount(channelName, qpsTimeMap2, reqTime);


            MonitorUtil.qpsTimeMap1.forEach((key, value) -> PrometheusComponent.getInstance().reqTimeGauge().labels(key).set(0));

            MonitorUtil.qpsTimeMap2.forEach((key, value) -> {
                PrometheusComponent.getInstance().reqTimeGauge().labels(key).set(Double.valueOf(value.stream().mapToLong(Integer::intValue).average().orElse(0)).intValue());
            });
            MonitorUtil.qpsTimeMap1.clear();
        } else {
            qpsTimeCount(channelName, qpsTimeMap1, reqTime);


            MonitorUtil.qpsTimeMap2.forEach((key, value) -> PrometheusComponent.getInstance().reqTimeGauge().labels(key).set(0));

            MonitorUtil.qpsTimeMap1.forEach((key, value) -> {
                PrometheusComponent.getInstance().reqTimeGauge().labels(key).set(Double.valueOf(value.stream().mapToLong(Integer::intValue).average().orElse(0)).intValue());
            });
            MonitorUtil.qpsTimeMap2.clear();
        }
    }

    public static void main(String[] args) {

        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");

        AllianceBidReq bidRequest = JSON.parseObject("{ \"app\": { \"bundle\": \"com.xzh.huazhuang\", \"id\": \"21905\", \"name\": \"化妆教程\", \"ver\": \"1.0.0\" }, \"at\": 0, \"device\": { \"appstore_ver\": \"4130\", \"bootmark\": \"7b6f7214-0b2e-401d-b288-2779234f68c3\", \"carrier\": 46000, \"connectiontype\": 2, \"devicetype\": 1, \"did\": \"866032025851425\", \"didmd5\": \"6eb00f69069b6896c0a7ec3ad364b2e8\", \"dip\": 2, \"dpid\": \"76b685e39d73c2fe\", \"dpidmd5\": \"632f2b4757e966eb23a107bd465f5926\", \"geo\": { \"city\": \"\", \"country\": \"\", \"lat\": 35, \"lon\": 116, \"region\": \"\", \"type\": 0 }, \"h\": 1280, \"imsi\": \"\", \"ip\": \"39.85.141.130\", \"mac\": \"0c:1d:af:f3:f9:95\", \"macmd5\": \"8be9725a4e908f68a4057c9335d40ed8\", \"make\": \"Xiaomi\", \"model\": \"HM-NOTE-1LTE\", \"oaidmd5\": \"d41d8cd98f00b204e9800998ecf8427e\", \"orientation\": 1, \"os\": \"ANDROID\", \"osl\": 25, \"osv\": \"7.1.1\", \"ppi\": 2, \"ua\": \"Mozilla/5.0 (Linux; U; Android 7.1.1; zh-CN; HM NOTE 1LTE Build/KTU84P) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/53.0.2785.146 Mobile Safari/537.36\", \"updatemark\": \"1612579454.709283317\", \"userId\": \"866032025851425\", \"w\": 720 }, \"dividedinto\": false, \"fixedPrice\": false, \"flagLog\": false, \"id\": \"d2821fb4ce90404edf8aaf3e913ecc7a235fe34e\", \"imp\": [ { \"banner\": { \"h\": 320, \"w\": 640 }, \"dplink\": 1, \"h\": 320, \"id\": \"d2821fb4ce90404edf8aaf3e913ecc7a235fe34e\", \"bidfloor\": 200, \"tagid\":  9184001, \"type\": 4, \"w\": 640 } ], \"reqStartTime\": 1653361206855, \"test\": 1, \"userId\": \"866032025851425\" }", AllianceBidReq.class);

        System.out.println(JSON.toJSONString(bidRequest));

        for (int i = 0 ; i <= 3000; i++){
            String content = NetUtil.httpPost(null,"http://123.56.162.212:8085/alliance/bid", bidRequest, header);
            System.out.println(content);
        }

//        NetUtil.httpClient;
//        System.out.println(NetUtil.manager.getTotalStats().getLeased());
//        PrometheusComponent.getInstance().poolReqGauge().labels("核心线程数").set(threadPoolExecutor.getCorePoolSize());
//        PrometheusComponent.getInstance().poolReqGauge().labels("活跃线程数").set(threadPoolExecutor.getActiveCount());

//        Double aa = 123.32D;
//        Long bb = aa.longValue();
//
//        System.out.println(bb);


//        List<Integer> aaa = new ArrayList<>();
//        Map<String, List<Integer>> aa = new HashMap<>();
//        aa.put("q", Collections.singletonList(1));
//        System.out.println(aa.get("q"));
//
//        aaa.addAll(aa.get("q"));
//        aaa.add(2);
//        System.out.println(aaa);

//        List<Long> averageTimes = new ArrayList<>();
//        averageTimes.add(500L);
//        System.out.println(Double.valueOf(averageTimes.stream().mapToLong(Long::longValue).average().orElse(0)).longValue());
    }
}
