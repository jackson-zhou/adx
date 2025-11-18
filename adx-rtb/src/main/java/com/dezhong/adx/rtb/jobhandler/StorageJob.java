package com.dezhong.adx.rtb.jobhandler;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.*;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.constant.DatePatternExpand;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.dao.entity.ReportRule;
import com.dezhong.adx.rtb.index.impl.DauConfigIndex;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.service.ReportService;
import com.dezhong.adx.rtb.service.helper.AdWidthHighServiceHelper;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.StringUtil;
import com.dezhong.adx.rtb.util.SysNetworkUtil;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import io.lettuce.core.RedisCommandTimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 数据存储
 *
 * @author by cjf on 2021/04/11.
 */
@Component
public class StorageJob implements DisposableBean {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final Logger elog = LoggerFactory.getLogger("error");

    private static final Logger otherlog = LoggerFactory.getLogger("other");

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private ReportService reportService;
    @Value("${spring.profiles.active}")
    private String active;
    @Value("${bid.job.thread}")
    private Integer REPORT_SHOW_BUCKET;
    @Resource
    private SlotIndex slotIndex;

    @Resource
    private DauConfigIndex dauIndex;

    @Resource
    private AdWidthHighServiceHelper adWidthHighService;


    /**
     * 点击展示统计
     */
    @XxlJob("consumeReport")
    public void consumeReport() {
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{consumeReport}";
        String inet4Address = SysNetworkUtil.getInet4Address();
        log.info("StorageTask consumeReport get inet4Address:{}", inet4Address);
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, inet4Address, 15, TimeUnit.MINUTES);

        if (ObjectUtils.isNotEmpty(check) && !check) {
            XxlJobHelper.handleSuccess("notGetLock");
            return;
        }
        XxlJobHelper.log("consumeReport begin");
        try {
            long handleSize = StringUtils.hasText(XxlJobHelper.getJobParam()) ? Long.parseLong(XxlJobHelper.getJobParam()) : 5000L;
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.DATA_REPROT);
                    if (!"dev".equals(active)) {
                        if (count == null || count < 500) {
                            break;
                        }
                    } else {
                        if (count == null || count < 1) {
                            break;
                        }
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REPROT, 0, handleSize);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }
                    XxlJobHelper.log("get redis r:da:report count:{} , handle jsons size:{}", count, jsons.size());

                    List<LogData> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> {
                        if (p.contains("\\u") || p.contains("\\x")) {
                            return;
                        }
                        LogData item = JSON.parseObject(p, LogData.class);
                        datas.add(item);
                    });
                    if (!CollectionUtils.isEmpty(datas)) {
                        long beginTime = System.currentTimeMillis();
                        try {
                            reportService.addReport(datas);
                        } catch (Exception e) {
                            elog.error("consumeReport：redis error:{}", e.getMessage(), e);
                            XxlJobHelper.log("consumeReport data:{}", JSON.toJSONString(datas));
                            XxlJobHelper.log(e);
                            XxlJobHelper.handleFail(e.getMessage());
                        }
                        long endTime = System.currentTimeMillis();
                        XxlJobHelper.log("data save time:{} ms", endTime - beginTime);
                        redis.opsForList().trim(RedisConstants.DATA_REPROT, jsons.size(), -1);
                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeReport：redis error:{}", e.getMessage(), e);
                    XxlJobHelper.log(e);
                    XxlJobHelper.handleFail(e.getMessage());

                }
            }
        } catch (Exception e) {
            elog.error("consumeReport：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("consumeReport end");
        }
    }

    @XxlJob("consumeReportWin")
    public void consumeReportWin() {
        String tempKey = "";
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{consumeReportWin";
        String inet4Address = SysNetworkUtil.getInet4Address();
        log.info("StorageTask consumeReportWin get inet4Address:{}", inet4Address);

        Integer slot = null;
        for (int i = 0; i < REPORT_SHOW_BUCKET; i++) {
            tempKey = lockKey + i + "}";
            Boolean check = redis.opsForValue().setIfAbsent(tempKey, inet4Address, 15, TimeUnit.MINUTES);
            if (!ObjectUtils.isNotEmpty(check) || check) {
                slot = i;
                break;
            }
        }
        if (slot == null) {
            XxlJobHelper.handleSuccess("notGetLock");
            return;
        }
        XxlJobHelper.log("consumeReportWin begin" + slot);
        try {
            long handleSize = StringUtils.hasText(XxlJobHelper.getJobParam()) ? Long.parseLong(XxlJobHelper.getJobParam()) : 5000L;
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.DATA_REPROT_WIN + slot);
                    if (!"dev".equals(active)) {
                        if (count == null || count < 500) {
                            break;
                        }
                    } else {
                        if (count == null || count < 1) {
                            break;
                        }
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REPROT_WIN + slot, 0, handleSize);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }
                    XxlJobHelper.log("get redis r:da:report:win}, count:{} , handle jsons size:{}", slot, count, jsons.size());

                    List<LogData> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> {
                        if (p.contains("\\u") || p.contains("\\x")) {
                            return;
                        }
                        LogData item = JSON.parseObject(p, LogData.class);
                        datas.add(item);
                    });
                    if (!CollectionUtils.isEmpty(datas)) {
                        long beginTime = System.currentTimeMillis();
                        try {
                            reportService.addReport(datas);
                        } catch (Exception e) {
                            elog.error("consumeReportWin：{},redis error:{}", slot, e.getMessage(), e);
                            XxlJobHelper.log("consumeReportWin:{}, data:{}", slot, JSON.toJSONString(datas));
                            XxlJobHelper.log(e);
                            XxlJobHelper.handleFail(e.getMessage());
                        }
                        long endTime = System.currentTimeMillis();
                        XxlJobHelper.log("data save time:{} ms", endTime - beginTime);
                        redis.opsForList().trim(RedisConstants.DATA_REPROT_WIN + slot, jsons.size(), -1);
                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeReportWin：{},redis error:{}", slot, e.getMessage(), e);
                    XxlJobHelper.log(e);
                    XxlJobHelper.handleFail(e.getMessage());

                }
            }
        } catch (Exception e) {
            elog.error("consumeReportWin:{},error:{}", slot, e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            if (StringUtils.hasText(tempKey)) {
                redis.delete(tempKey);
            }
            XxlJobHelper.log("consumeReportWin end" + slot);
        }
    }

    @XxlJob("consumeReportShow")
    public void consumeReportShow() {
        String tempKey = "";
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{consumeReportShow";
        String inet4Address = SysNetworkUtil.getInet4Address();
        log.info("StorageTask consumeReportShow get inet4Address:{}", inet4Address);

        Integer slot = null;
        for (int i = 0; i < REPORT_SHOW_BUCKET; i++) {
            tempKey = lockKey + i + "}";
            Boolean check = redis.opsForValue().setIfAbsent(tempKey, inet4Address, 15, TimeUnit.MINUTES);
            if (!ObjectUtils.isNotEmpty(check) || check) {
                slot = i;
                break;
            }
        }
        if (slot == null) {
            XxlJobHelper.handleSuccess("notGetLock");
            return;
        }
        XxlJobHelper.log("consumeReportShow begin" + slot);
        try {
            long handleSize = StringUtils.hasText(XxlJobHelper.getJobParam()) ? Long.parseLong(XxlJobHelper.getJobParam()) : 5000L;
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.DATA_REPROT_SHOW + slot);
                    if (!"dev".equals(active)) {
                        if (count == null || count < 500) {
                            break;
                        }
                    } else {
                        if (count == null || count < 1) {
                            break;
                        }
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REPROT_SHOW + slot, 0, handleSize);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }
                    XxlJobHelper.log("get redis r:da:report:show:{}, count:{} , handle jsons size:{}", slot, count, jsons.size());

                    List<LogData> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> {
                        if (p.contains("\\u") || p.contains("\\x")) {
                            return;
                        }
                        LogData item = JSON.parseObject(p, LogData.class);
                        datas.add(item);
                    });
                    if (!CollectionUtils.isEmpty(datas)) {
                        long beginTime = System.currentTimeMillis();
                        try {
                            reportService.addReport(datas);
                        } catch (Exception e) {
                            elog.error("consumeReportShow：{},redis error:{}", slot, e.getMessage(), e);
                            XxlJobHelper.log("consumeReportShow:{}, data:{}", slot, JSON.toJSONString(datas));
                            XxlJobHelper.log(e);
                            XxlJobHelper.handleFail(e.getMessage());
                        }
                        long endTime = System.currentTimeMillis();
                        XxlJobHelper.log("data save time:{} ms", endTime - beginTime);
                        redis.opsForList().trim(RedisConstants.DATA_REPROT_SHOW + slot, jsons.size(), -1);
                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeReportShow：{},redis error:{}", slot, e.getMessage(), e);
                    XxlJobHelper.log(e);
                    XxlJobHelper.handleFail(e.getMessage());

                }
            }
        } catch (Exception e) {
            elog.error("consumeReportShow:{},error:{}", slot, e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            if (StringUtils.hasText(tempKey)) {
                redis.delete(tempKey);
            }
            XxlJobHelper.log("consumeReportShow end" + slot);
        }
    }


    @XxlJob("consumeReportClk")
    public void consumeReportClk() {
        // 不能放 try 里面，避免集群跑重复的
        String tempKey = "";
        String lockKey = "rtb{consumeReportClk";
        String inet4Address = SysNetworkUtil.getInet4Address();
        log.info("StorageTask consumeReportClk get inet4Address:{}", inet4Address);

        Integer slot = null;
        for (int i = 0; i < REPORT_SHOW_BUCKET; i++) {
            tempKey = lockKey + i + "}";
            Boolean check = redis.opsForValue().setIfAbsent(tempKey, inet4Address, 15, TimeUnit.MINUTES);
            if (!ObjectUtils.isNotEmpty(check) || check) {
                slot = i;
                break;
            }
        }
        if (slot == null) {
            XxlJobHelper.handleSuccess("notGetLock");
            return;
        }
        XxlJobHelper.log("consumeReportClk begin" + slot);
        try {
            long handleSize = StringUtils.hasText(XxlJobHelper.getJobParam()) ? Long.parseLong(XxlJobHelper.getJobParam()) : 5000L;
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.DATA_REPROT_CLK + slot);
                    if (!"dev".equals(active)) {
                        if (count == null || count < 10) {
                            break;
                        }
                    } else {
                        if (count == null || count < 1) {
                            break;
                        }
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REPROT_CLK + slot, 0, handleSize);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }
                    XxlJobHelper.log("get redis r:da:report:clk:{}, count:{} , handle jsons size:{}", slot, count, jsons.size());

                    List<LogData> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> {
                        if (p.contains("\\u") || p.contains("\\x")) {
                            return;
                        }
                        LogData item = JSON.parseObject(p, LogData.class);
                        datas.add(item);
                    });
                    if (!CollectionUtils.isEmpty(datas)) {
                        long beginTime = System.currentTimeMillis();
                        try {
                            reportService.addReport(datas);
                            reportService.addClkReport(datas);
                            adWidthHighService.saveErrorData(datas);
                        } catch (Exception e) {
                            elog.error("consumeReportClk：{},redis error:{}", slot, e.getMessage(), e);
                            XxlJobHelper.log("consumeReportClk:{}, data:{}", slot, JSON.toJSONString(datas));
                            XxlJobHelper.log(e);
                            XxlJobHelper.handleFail(e.getMessage());
                        }
                        long endTime = System.currentTimeMillis();
                        XxlJobHelper.log("data save time:{} ms", endTime - beginTime);
                        redis.opsForList().trim(RedisConstants.DATA_REPROT_CLK + slot, jsons.size(), -1);
                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeReportClk：{},redis error:{}", slot, e.getMessage(), e);
                    XxlJobHelper.log(e);
                    XxlJobHelper.handleFail(e.getMessage());

                }
            }
        } catch (Exception e) {
            elog.error("consumeReportClk:{},error:{}", slot, e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            if (StringUtils.hasText(tempKey)) {
                redis.delete(tempKey);
            }
            XxlJobHelper.log("consumeReportClk end" + slot);
        }
    }


    /**
     * 请求数统计
     */
    @XxlJob("consumeReqReport")
    public void consumeReqReport() {
        XxlJobHelper.log("consumeReqReport");
        Map<String, Integer> reqData = SystemMemory.REQUEST_VOLUME.getAll();
        SystemMemory.REQUEST_VOLUME.clear();
        XxlJobHelper.log("from memory get data size:{}", reqData.size());
        if (CollectionUtils.isEmpty(reqData)) {
            return;
        }
        try {
            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channleid_dspid_slotId_dspSlotId
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                LogData logData = LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .dspId(Integer.parseInt(keys[1]))
                        .slotId(Integer.parseInt(keys[2]))
                        .dspSlotId(Integer.parseInt(keys[3]))
                        .dauConfId(Integer.parseInt(keys[5]))
                        .reqSmt(val)
                        .build();
                if (Objects.nonNull(keys[4]) && !Objects.equals(keys[4], "null")) {
                    logData.setAppId(Integer.parseInt(keys[4]));
                }
                datas.add(logData);
            });
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("consumeReqReport：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.log("reqData json:{}", JSON.toJSONString(reqData));
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    // DAU请求:请求统计
    @XxlJob("dauDataSmt")
    public void dauDataSmt() {
        XxlJobHelper.log("dauDataSmt begin");
        int saveSize = 1000;
        if (!Objects.equals(active, "test") && SystemMemory.DAU_DATA_SMT.size() < saveSize) {
            return;
        }

        try {
            Set<String> dauSmtKeySet = new HashSet<>(SystemMemory.DAU_DATA_SMT.keySet());
            SystemMemory.DAU_DATA_SMT.clear();

            // 批量计数key拆成List
            List<DauData> dauDataList = new ArrayList<>(dauSmtKeySet.size());
            dauSmtKeySet.forEach(key -> {
                String[] keyArr = StringUtil.splitKey(key);
                dauDataList.add(new DauData(Integer.parseInt(keyArr[0]), Integer.parseInt(keyArr[1]), keyArr[2]));
            });
            otherlog.info("dauDataSmt dauDataList size:{}", dauDataList.size());

            // 获取当前日期
            String date = DateUtil.format(new Date(), DatePatternExpand.PURE_DATE_PATTERN);

            // DAU 批量新增 slot
            Map<Integer, Set<String>> slotMap = dauDataList.stream().collect(Collectors.groupingBy(DauData::getSlotId, Collectors.mapping(DauData::getUserId, Collectors.toSet())));
            slotMap.forEach((slotId, userIds) -> {
                String[] userIdArr = new String[userIds.size()];
                redis.opsForHyperLogLog().add(RedisConstants.DAU_SLOT_TOTAL + slotId + "_" + date, userIds.toArray(userIdArr));
            });

            // DAU 批量新增 dspslot
            Map<Integer, Set<String>> dspSlotMap = dauDataList.stream().collect(Collectors.groupingBy(DauData::getDspSlotId, Collectors.mapping(DauData::getUserId, Collectors.toSet())));
            dspSlotMap.forEach((dspSlotId, userIds) -> {
                String[] userIdArr = new String[userIds.size()];
                redis.opsForHyperLogLog().add(RedisConstants.DAU_DSP_SLOT_TOTAL + dspSlotId + "_" + date, userIds.toArray(userIdArr));
            });

            // DAU 批量新增 slotdspslot
            Map<String, Set<String>> slotDspSlotMap = dauDataList.stream().collect(Collectors.groupingBy(dau -> dau.getSlotId() + "_" + dau.getDspSlotId(), Collectors.mapping(DauData::getUserId, Collectors.toSet())));
            slotDspSlotMap.forEach((slotDspSlotId, userIds) -> {
                String[] userIdArr = new String[userIds.size()];
                redis.opsForHyperLogLog().add(RedisConstants.DAU_SLOT_DSP_SLOT_TOTAL + slotDspSlotId + "_" + date, userIds.toArray(userIdArr));
            });

        } catch (Exception e) {
            elog.error("dauDataSmt error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("dauDataSmt end");
        }

    }


    @XxlJob("dauDataSmtBySlotDspSlot")
    public void dauDataSmtBySlotDspSlot() {
        String lockKey = "rtb{dauDataSmtBySlotDspSlot}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);

        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("dauDataSmtBySlotDspSlot begin");
            String date = DateUtil.format(new Date(), DatePatternExpand.PURE_DATE_PATTERN);
            Map<String, Slot> slotDspSlotMap = slotIndex.getAll();

            List<LogData> datas = new ArrayList<>(slotDspSlotMap.size());
            String datetime = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);

            slotDspSlotMap.forEach((k, v) -> {
                String key = RedisConstants.DAU_SLOT_DSP_SLOT_TOTAL + k + "_" + date;
                Long slotDspSlotTotal = redis.opsForHyperLogLog().size(key);

                int lastTotal = 0;
                String lastSmtKey = RedisConstants.DAU_LAST_SMT_SLOT_DSP_SLOT + k + "_" + date;
                String lastSmtNum = redis.opsForValue().get(lastSmtKey);
                if (Objects.nonNull(lastSmtNum)) {
                    lastTotal = Integer.parseInt(lastSmtNum);
                }

                if (slotDspSlotTotal.intValue() - lastTotal > 0) {
                    // 下次记录做比较
                    redis.opsForValue().set(lastSmtKey, slotDspSlotTotal.toString());
                    // dau 配置
                    Integer dauId = 0;
                    DspDauConfig dspDauConfig = dauIndex.get(v.getDspSlotId());
                    if (Objects.nonNull(dspDauConfig)) {
                        dauId = dspDauConfig.getDauId();
                    }
                    datas.add(LogData.builder()
                            .timeKeyReq(datetime)
                            .timeKeyRes(datetime)
                            .channelId(v.getChannelId())
                            .dspId(v.getDspId())
                            .slotId(v.getSlotId())
                            .dspSlotId(v.getDspSlotId())
                            .appId(v.getAppId())
                            .dauConfId(dauId)
                            .dauReqSmt(slotDspSlotTotal.intValue() - lastTotal)
                            .build());
                }
            });

            // 新增数据
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("dauDataSmtBySlotDspSlot error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dauDataSmtBySlotDspSlot end");
        }
    }

    @XxlJob("dauDataSmtByDspSlot")
    public void dauDataSmtByDspSlot() {
        String lockKey = "rtb{dauDataSmtByDspSlot}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);

        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("dauDataSmtByDspSlot begin");

            String date = DateUtil.format(new Date(), DatePatternExpand.PURE_DATE_PATTERN);
            Set<Slot> slotSet = new HashSet<>(slotIndex.getAll().values());

            List<LogData> datas = new ArrayList<>(slotSet.size());
            String datetime = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);

            for (Slot slot : slotSet) {
                String key = RedisConstants.DAU_DSP_SLOT_TOTAL + slot.getDspSlotId() + "_" + date;
                Long dspSlotTotal = redis.opsForHyperLogLog().size(key);

                int lastTotal = 0;
                String lastSmtKey = RedisConstants.DAU_LAST_SMT_DSP_SLOT + slot.getDspSlotId() + "_" + date;
                String lastSmtNum = redis.opsForValue().get(lastSmtKey);
                if (Objects.nonNull(lastSmtNum)) {
                    lastTotal = Integer.parseInt(lastSmtNum);
                }
                if (dspSlotTotal.intValue() - lastTotal > 0) {
                    // 下次记录做比较
                    redis.opsForValue().set(lastSmtKey, dspSlotTotal.toString());
                    // dau 配置
                    Integer dauId = 0;
                    DspDauConfig dspDauConfig = dauIndex.get(slot.getDspSlotId());
                    if (Objects.nonNull(dspDauConfig)) {
                        dauId = dspDauConfig.getDauId();
                    }
                    datas.add(LogData.builder()
                            .timeKeyReq(datetime)
                            .timeKeyRes(datetime)
                            .channelId(0)
                            .dspId(slot.getDspId())
                            .slotId(0)
                            .dspSlotId(slot.getDspSlotId())
                            .appId(slot.getAppId())
                            .dauConfId(dauId)
                            .dauDspSlotReqSmt(dspSlotTotal.intValue() - lastTotal)
                            .build());
                }
            }

            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("dauDataSmtByDspSlot error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dauDataSmtByDspSlot end");
        }
    }


    @XxlJob("dauDataSmtBySlot")
    public void dauDataSmtBySlot() {
        String lockKey = "rtb{dauDataSmtBySlot}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);

        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            XxlJobHelper.log("dauDataSmtBySlot begin");
            String date = DateUtil.format(new Date(), DatePatternExpand.PURE_DATE_PATTERN);
            Set<Slot> slotSet = new HashSet<>(slotIndex.getAll().values());
            List<LogData> datas = new ArrayList<>(slotSet.size());
            String datetime = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);

            for (Slot slot : slotSet) {
                String key = RedisConstants.DAU_SLOT_TOTAL + slot.getSlotId() + "_" + date;
                Long slotTotal = redis.opsForHyperLogLog().size(key);

                int lastTotal = 0;
                String lastSmtKey = RedisConstants.DAU_LAST_SMT_SLOT + slot.getSlotId() + "_" + date;
                String lastSmtNum = redis.opsForValue().get(lastSmtKey);
                if (Objects.nonNull(lastSmtNum)) {
                    lastTotal = Integer.parseInt(lastSmtNum);
                }

                if (slotTotal.intValue() - lastTotal > 0) {
                    // 下次记录做比较
                    redis.opsForValue().set(lastSmtKey, slotTotal.toString());
                    // dau 配置
                    Integer dauId = 0;
                    DspDauConfig dspDauConfig = dauIndex.get(slot.getDspSlotId());
                    if (Objects.nonNull(dspDauConfig)) {
                        dauId = dspDauConfig.getDauId();
                    }
                    datas.add(LogData.builder()
                            .timeKeyReq(datetime)
                            .timeKeyRes(datetime)
                            .channelId(slot.getChannelId())
                            .dspId(0)
                            .slotId(slot.getSlotId())
                            .dspSlotId(0)
                            .appId(slot.getAppId())
                            .dauConfId(dauId)
                            .dauSlotReqSmt(slotTotal.intValue() - lastTotal)
                            .build());
                }
            }

            // 新增数据
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("dauDataSmtBySlot error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dauDataSmtBySlot end");
        }
    }

    /**
     * 计算小时DAU
     */
    @XxlJob("dauDataCalcHourDau")
    @Deprecated
    public void dauDataCalcHourDau() {
        String lockKey = "rtb{dauDataCalcHourDau}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            log.info("dauDataCalcHourDau begin");
            //dauConfigService.calcHourDau();
            log.info("dauDataCalcHourDau end");
        } catch (Exception e) {
            elog.error("dauDataCalcHourDau error:{}", e.getMessage(), e);
        } finally {
            redis.delete(lockKey);
        }
    }


    /**
     * 填充数统计
     */
    @XxlJob("consumeRepReport")
    public void consumeRepReport() {
        XxlJobHelper.log("consumeRepReport begin");
        Map<String, Integer> reqData = SystemMemory.FILLING_VOLUME.getAll();
        SystemMemory.FILLING_VOLUME.clear();
        XxlJobHelper.log("from memory data size:{}", reqData.size());
        if (CollectionUtils.isEmpty(reqData)) {
            return;
        }
        try {
            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channleid_dspid_slotId_dspSlotId
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .dspId(Integer.parseInt(keys[1]))
                        .slotId(Integer.parseInt(keys[2]))
                        .dspSlotId(Integer.parseInt(keys[3]))
                        .appId(Integer.parseInt(keys[4]))
                        .dauConfId(Integer.parseInt(keys[5]))
                        .resSmt(val)
                        .build()
                );
            });
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.log("reqData json:{}", JSON.toJSONString(reqData));
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("consumeRepReport end");
        }
    }


    /**
     * 过滤后填充数统计       （ 填充的DSP价格  > 媒体价格+利润 ） 的个数。
     */
    // @Scheduled(cron = "0 0/1 * * * ?")
    @XxlJob("effectiveResSmt")
    public void consumeEffectiveResSmtReport() {
        try {
            XxlJobHelper.log("consumeEffectiveResSmtReport begin");
            Map<String, Integer> reqData = SystemMemory.GREATER_BASE_PRICE.getAll();
            SystemMemory.GREATER_BASE_PRICE.clear();
            if (CollectionUtils.isEmpty(reqData)) {
                return;
            }

            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channelId_dspId_slotId_dspSlotId_appId_dauConfId
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .dspId(Integer.parseInt(keys[1]))
                        .slotId(Integer.parseInt(keys[2]))
                        .dspSlotId(Integer.parseInt(keys[3]))
                        .appId(Integer.parseInt(keys[4]))
                        .dauConfId(Integer.parseInt(keys[5]))
                        .effectiveResSmt(val)
                        .build()
                );
            });
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
            elog.error("consumeEffectiveResSmtReport：error:{}", e.getMessage(), e);
        } finally {
            XxlJobHelper.log("consumeEffectiveResSmtReport end");
        }
    }

    /**
     * 填充时长统计
     */
    @XxlJob("consumeResDurationReport")
    public void consumeResDurationReport() {
        XxlJobHelper.log("consumeResDurationReport");
        Map<String, Integer> reqData = SystemMemory.DURATION_VOLUME.getAll();
        SystemMemory.DURATION_VOLUME.clear();
        XxlJobHelper.log("from memory get data size:{}", reqData.size());
        if (CollectionUtils.isEmpty(reqData)) {
            return;
        }
        try {
            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channleid_dspid_slotId_dspSlotId_time
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .dspId(Integer.parseInt(keys[1]))
                        .slotId(Integer.parseInt(keys[2]))
                        .dspSlotId(Integer.parseInt(keys[3]))
                        .appId(Integer.parseInt(keys[4]))
                        .dauConfId(Integer.parseInt(keys[5]))
                        .reqDuration(val)
                        .build()
                );
            });
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("consumeResDurationReport：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.log("reqData json:{}", JSON.toJSONString(reqData));
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    /**
     * 超时统计
     */
    @XxlJob("timeoutReport")
    public void timeoutReport() {
        try {
            XxlJobHelper.log("timeoutReport begin");
            Map<String, Integer> reqData = SystemMemory.TIME_VOLUME.getAll();
            SystemMemory.TIME_VOLUME.clear();
            XxlJobHelper.log("from memory get data size:{}", reqData.size());
            if (CollectionUtils.isEmpty(reqData)) {
                return;
            }

            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channleid_dspid_slotId_dspSlotId_time
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .dspId(Integer.parseInt(keys[1]))
                        .slotId(Integer.parseInt(keys[2]))
                        .dspSlotId(Integer.parseInt(keys[3]))
                        .appId(Integer.parseInt(keys[4]))
                        .dauConfId(Integer.parseInt(keys[5]))
                        .timeoutNumber(val)
                        .build()
                );
            });

            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addBaseReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("timeoutReport：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("timeoutReport end");
        }
    }

    /**
     * dp连接统计
     */
    @XxlJob("deeplinkCountReport")
    public void deeplinkCountReport() {
        XxlJobHelper.log("deeplinkCountReport begin");
        Map<String, Integer> reqData = SystemMemory.DEEPLINK_VOLUME.getAll();
        SystemMemory.DEEPLINK_VOLUME.clear();
        XxlJobHelper.log("from memory get data size:{}", reqData.size());
        if (CollectionUtils.isEmpty(reqData)) {
            return;
        }
        try {
            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channleid_dspid_slotId_dspSlotId_time
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .dspId(Integer.parseInt(keys[1]))
                        .slotId(Integer.parseInt(keys[2]))
                        .dspSlotId(Integer.parseInt(keys[3]))
                        .appId(Integer.parseInt(keys[4]))
                        .dauConfId(Integer.parseInt(keys[5]))
                        .deeplinkNumber(val)
                        .build()
                );
            });

            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addBaseReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("deeplinkCountReport：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.log("reqData json:{}", JSON.toJSONString(reqData));
            XxlJobHelper.handleFail(e.getMessage());
        }
    }

    /**
     * 渠道广告位请求数统计。
     */
    @XxlJob("consumeChannelSlotReqCount")
    public void consumeChannelSlotReqCount() {
        try {
            XxlJobHelper.log("consumeChannelSlotReqCount");
            Map<String, Integer> reqData = SystemMemory.CHANNEL_REQ.getAll();
            SystemMemory.CHANNEL_REQ.clear();
            XxlJobHelper.log("from memory get data size:{}", reqData.size());
            if (CollectionUtils.isEmpty(reqData)) {
                return;
            }
            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channelId_slotId
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .slotId(Integer.parseInt(keys[1]))
                        .realReq(val)
                        .build()
                );
            });
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addChannelRealReqReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("consumeChannelSlotReqCount：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        }
    }


    @XxlJob("consumeRule")
    public void consumeRule() {

        try {
            XxlJobHelper.log("consumeRule begin");
            XxlJobHelper.log("from memory get data size:{}", SystemMemory.gdtRule.size());
            Map<String, ReportRule> ruleMap;
            synchronized (SystemMemory.gdtRule) {
                ruleMap = new HashMap<>(SystemMemory.gdtRule);
                SystemMemory.gdtRule.clear();
            }
            //            Map<String, ReportRule> ruleMap = JSON.parseObject(JSON.toJSONString(SystemMemory.gdtRule), Map.class);
//                SystemMemory.gdtRule.clear();
            if (CollectionUtil.isEmpty(ruleMap)) {
                return;
            }
            Integer time = Integer.parseInt(LocalDateTimeUtil.format(LocalDateTime.now(), DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
            List<ReportRule> reportRules = new ArrayList<>();
            ruleMap.forEach((key, val) -> {
                String[] keys = key.split("[_]");
                val.setTimeHour(time);
                val.setChannelId(Integer.parseInt(keys[0]));
                val.setSlotId(Integer.parseInt(keys[1]));
                val.setDspId(Integer.parseInt(keys[2]));
                val.setDspSlotId(Integer.parseInt(keys[3]));

                reportRules.add(val);
            });
            if (CollectionUtil.isNotEmpty(reportRules)) {
                reportService.addReportRule(reportRules);
            }
            XxlJobHelper.log("save data size:{}", reportRules.size());
        } catch (Exception e) {
            elog.error("consumeRule：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("consumeRule end");
        }
    }

    /**
     * 渠道广告位响应数统计
     */

    @XxlJob("consumeChannelSlotResCount")
    public void consumeChannelSlotResCount() {
        try {
            XxlJobHelper.log("consumeChannelSlotResCount begin");
            Map<String, Integer> reqData = SystemMemory.CHANNEL_RES.getAll();
            SystemMemory.CHANNEL_RES.clear();
            XxlJobHelper.log("from memory get data size:{}", reqData.size());
            if (CollectionUtils.isEmpty(reqData)) {
                return;
            }
            String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);
            List<LogData> datas = new ArrayList<>(reqData.size());
            //key = channelId_slotId
            reqData.forEach((key, val) -> {
                String[] keys = key.split("_");
                datas.add(LogData.builder()
                        .timeKeyReq(date)
                        .timeKeyRes(date)
                        .channelId(Integer.parseInt(keys[0]))
                        .slotId(Integer.parseInt(keys[1]))
                        .realRes(val)
                        .build()
                );
            });
            if (!CollectionUtils.isEmpty(datas)) {
                reportService.addChannelRealReqReport(datas);
            }
            XxlJobHelper.log("save data size:{}", datas.size());
        } catch (Exception e) {
            elog.error("consumeChannelSlotResCount：error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("consumeChannelSlotResCount end");
        }
    }

    @Override
    public void destroy() {

        String key = "rtb{consumeReport}";
        String redisVal = redis.opsForValue().get(key);
        String serverIp = SysNetworkUtil.getInet4Address();
        log.info("redis get ip:{},server get ip:{}", redisVal, serverIp);

        if (Objects.equals(serverIp, redisVal)) {
            Boolean delete = redis.delete(key);
            log.info("call StorageTask destroy delete result:{}", delete);
        }

    }

    @XxlJob("consumeCounterUserInfo")
    public void consumeCounterUserInfo() {
        try {
            log.info("consumeCounterUserInfo start");
            List<CounterUserInfo> reqData = SystemMemory.getUserInfoVolume();
            if (CollectionUtils.isEmpty(reqData)) {
                return;
            }
            reportService.addUserInfo(reqData);
            log.info("consumeCounterUserInfo size:{} end", reqData.size());
        } catch (Exception e) {
            elog.error("consumeCounterUserInfo：error:{}", e.getMessage(), e);
        }
    }

    @XxlJob("consumeFeedback")
    public void consumeFeedback() {
        String tempKey = "";
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{consumeFeedback";
        String inet4Address = SysNetworkUtil.getInet4Address();
        Integer slot = null;
        for (int i = 0; i < REPORT_SHOW_BUCKET; i++) {
            tempKey = lockKey + i + "}";
            Boolean check = redis.opsForValue().setIfAbsent(tempKey, inet4Address, 10, TimeUnit.MINUTES);
            if (!ObjectUtils.isNotEmpty(check) || check) {
                slot = i;
                break;
            }
        }
        if (slot == null) {
            otherlog.info("consumeFeedback  notGetLock");
            return;
        }
        otherlog.info("consumeFeedback begin" + slot);
        try {
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.DATA_REPROT_CAP + slot);
                    if (count == null || count < 1) {
                        break;
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REPROT_CAP + slot, 0, 1000);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }

                    List<CpaLogData> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> {
                        if (p.contains("\\u") || p.contains("\\x")) {
                            return;
                        }
                        CpaLogData item = JSON.parseObject(p, CpaLogData.class);
                        datas.add(item);
                    });
                    if (!CollectionUtils.isEmpty(datas)) {
                        try {
                            reportService.addFeedback(datas);
                            redis.opsForList().trim(RedisConstants.DATA_REPROT_CAP + slot, jsons.size(), -1);
                        } catch (Exception e) {
                            elog.error("consumeFeedback：addFeedback error:{},data:{}", e.getMessage(), JSON.toJSONString(datas), e);
                        }

                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeFeedback：{},redis error:{}", slot, e.getMessage(), e);
                }
            }
        } catch (Exception e) {
            elog.error("consumeFeedback：error:{}", e.getMessage(), e);
        } finally {
            if (StringUtils.hasText(tempKey)) {
                redis.delete(tempKey);
            }
        }
    }


    @XxlJob("consumeCallback")
    public void consumeCallback() {
        String tempKey = "";
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{consumeCallback";
        String inet4Address = SysNetworkUtil.getInet4Address();
        Integer slot = null;
        for (int i = 0; i < REPORT_SHOW_BUCKET; i++) {
            tempKey = lockKey + i + "}";
            Boolean check = redis.opsForValue().setIfAbsent(tempKey, inet4Address, 10, TimeUnit.MINUTES);
            if (!ObjectUtils.isNotEmpty(check) || check) {
                slot = i;
                break;
            }
        }
        if (slot == null) {
            otherlog.info("consumeCallback notGetLock");
            return;
        }
        otherlog.info("consumeCallback begin" + slot);
        try {
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.DATA_REPROT_CB + slot);
                    if (count == null || count < 1) {
                        break;
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.DATA_REPROT_CB + slot, 0, 1000);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }

                    List<CpaLogData> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> {
                        if (p.contains("\\u") || p.contains("\\x")) {
                            return;
                        }
                        CpaLogData item = JSON.parseObject(p, CpaLogData.class);
                        datas.add(item);
                    });
                    if (!CollectionUtils.isEmpty(datas)) {
                        try {
                            reportService.addCallback(datas);
                            redis.opsForList().trim(RedisConstants.DATA_REPROT_CB + slot, jsons.size(), -1);
                        } catch (Exception e) {
                            elog.error("consumeCallback：addFeedback error:{},data:{}", e.getMessage(), JSON.toJSONString(datas), e);
                        }

                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeCallback：{},redis error:{}", slot, e.getMessage(), e);
                }
            }
        } catch (Exception e) {
            elog.error("consumeCallback：error:{}", e.getMessage(), e);
        } finally {
            if (StringUtils.hasText(tempKey)) {
                redis.delete(tempKey);
            }
        }
    }

    @XxlJob("consumeClkBehavior")
    public void consumeClkBehavior() {
        // 不能放 try 里面，避免集群跑重复的
        String lockKey = "rtb{consumeClkBehavior}";
        String inet4Address = SysNetworkUtil.getInet4Address();
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, inet4Address, 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        XxlJobHelper.log("consumeClkBehavior begin");
        try {
            long handleSize = StringUtils.hasText(XxlJobHelper.getJobParam()) ? Long.parseLong(XxlJobHelper.getJobParam()) : 5000L;
            while (true) {
                try {
                    Long count = redis.opsForList().size(RedisConstants.CLK_BEHAVIOR);
                    if (!"dev".equals(active)) {
                        if (count == null || count < 500) {
                            break;
                        }
                    } else {
                        if (count == null || count < 1) {
                            break;
                        }
                    }
                    List<String> jsons = redis.opsForList().range(RedisConstants.CLK_BEHAVIOR, 0, handleSize);
                    if (CollectionUtils.isEmpty(jsons)) {
                        return;
                    }
                    XxlJobHelper.log("get redis consumeClkBehavior count:{} , handle jsons size:{}", count, jsons.size());
                    List<ClkBehavior> datas = new ArrayList<>(jsons.size());
                    jsons.forEach(p -> datas.add(JSON.parseObject(p, ClkBehavior.class)));
                    if (!CollectionUtils.isEmpty(datas)) {
                        reportService.addClkBehavior(datas);
                        redis.opsForList().trim(RedisConstants.CLK_BEHAVIOR, jsons.size(), -1);
                    }
                } catch (RedisCommandTimeoutException e) {
                    elog.error("consumeClkBehavior error:{}", e.getMessage(), e);
                    XxlJobHelper.log(e);
                    XxlJobHelper.handleFail(e.getMessage());
                }
            }
        } catch (Exception e) {
            elog.error("consumeClkBehavior error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("consumeClkBehavior end");
        }
    }
}

