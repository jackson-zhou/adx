package com.dezhong.adx.rtb.support;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.csp.sentinel.slots.block.degrade.DegradeRuleManager;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.*;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.dao.entity.ReportRule;
import com.dezhong.adx.rtb.index.IndexDataLoader;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.util.ApplicationUtil;
import com.dezhong.adx.rtb.util.IpAnalyseUtil;
import com.xxl.job.core.context.XxlJobHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.util.CollectionUtils;

import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * RTB 内存模型
 *
 * @author by cjf on 2021/4/5.
 */
@Component
@DependsOn("applicationUtil")
public class SystemMemory implements CommandLineRunner {


    private static final Logger otherlog = LoggerFactory.getLogger("other");
    private static final Logger logger = LoggerFactory.getLogger(SystemMemory.class);
    private static StringRedisTemplate redis;
    private static IndexDataLoader indexDataLoader;
    final static transient ReentrantLock USER_INFO_LOCK = new ReentrantLock();
    // 用户请求日志记录开关，val = slotId_dspSlotId
    public volatile static Set<String> USER_LOG_SWITCH = new HashSet<>();
    // 广告位流量限制，存在表示限制 val= slotId_dspSlotId
    public volatile static Set<String> SLOT_SWITCH = new HashSet<>();
    // 广告白名单用户
    public volatile static Set<String> USER_WHITE = new HashSet<>();
    // DSP广告位流量限制，存在表示限制 val= dspSlotId
    public volatile static Set<Integer> SLOT_DSP_SWITCH = new HashSet<>();
    // 广告请求量统计 key = channleid_dspid_slotId_dspSlotId
    public static Counter<String> REQUEST_VOLUME = new Counter<>();
    // 渠道广告位请求量统计 key = slotId_dspSlotId
    public static Counter<String> REQUEST_SLOT_VOLUME = new Counter<>();
    // DSP广告请求量统计 key = dspSlotId
    public static Counter<Integer> REQUEST_DSP_SLOT_VOLUME = new Counter<>();
    // 广告填充量统计 key = channleid_dspid_slotId_dspSlotId
    public static Counter<String> FILLING_VOLUME = new Counter<>();
    // 用户请求有填充
    public static int FILLING_USER_INIT_SIZE = 20000;
    public static List<CounterFillUser> FILLING_USER = new ArrayList<>(FILLING_USER_INIT_SIZE);
    final static transient ReentrantLock FILLING_USER_LOCK = new ReentrantLock();
    // 用户请求无填充
    public static int NOT_FILLING_USER_INIT_SIZE = 60000;
    public static List<CounterFillUser> NOT_FILLING_USER = new ArrayList<>(NOT_FILLING_USER_INIT_SIZE);

    final static transient ReentrantLock NOT_FILLING_USER_LOCK = new ReentrantLock();
    // 广告响应统计 key = channleid_dspid_slotId_dspSlotId_time
    public static Counter<String> DURATION_VOLUME = new Counter<>();
    // DSP出价大于（媒体底价+利润）的填充数
    public static Counter<String> GREATER_BASE_PRICE = new Counter<>();
    // 统计dp比例
    public static Counter<String> DEEPLINK_VOLUME = new Counter<>();
    // 统计时长比例
    public static Counter<String> TIME_VOLUME = new Counter<>();
    // 用户信息统计 val = appid_userid_mark_model_ip TODO 需要考虑 List 扩容带来性能能波动
    public static List<CounterUserInfo> USER_INFO_VOLUME = new ArrayList<>();
    // 广告位映射
    public static Map<Integer, Integer> DIDI_REQ_SLOT_MAP = new HashMap<>();
    // 是否开启参数过滤
    public volatile static Boolean FILTER_FLAG = false;
    // 是否开启参数录入
    public volatile static Boolean SAVE_DEVICE_FLAG = false;
    // 个推 token
    public volatile static String GETUI_TOKEN = "";
    public volatile static String GROSS_PROFIT = "";
    public volatile static String PROFIT_VALUE = "0.7";
    // 滴滴个推人群包映射
    private volatile static Map<Object, Object> DIDI_DMP_MAP = new HashMap<>();
    public static List<Integer> TEMP_ORIEN = new ArrayList<>();
    // DAU 数据统计 2的11次方 2048
    public static ConcurrentHashMap<String, Integer> DAU_DATA_SMT = new ConcurrentHashMap<>(1000);
    // 统计渠道广告位的请求个数。 （以广告位位单位。 一次请求请求可能有多个请求数。）  key=
    public static Counter<String> CHANNEL_REQ = new Counter<>();
    // 统计渠道广告位的响应个数。 （以广告位位单位。）
    public static Counter<String> CHANNEL_RES = new Counter<>();
    // 统计渠道广告位的请求过滤数
//    public static Counter<FilterCountInfo> CHANNEL_FILTER = new Counter<>();
    // 域名映射名称 key-> domainName val -> code
    public volatile static Map<String, String> DOMAIN_NAME_MAP = new HashMap<>();
    // code映射域名 key-> code val -> domainName
    public volatile static Map<String, String> DOMAIN_NAME_CODE_MAP = new HashMap<>();
    // 统计广点通 十个 ios 必填参数统计
    public static final Map<String, ReportRule> gdtRule = new HashMap<>();

    @Override
    public void run(String... args) {
        redis = ApplicationUtil.getBean(StringRedisTemplate.class);
        indexDataLoader = ApplicationUtil.getBean(IndexDataLoader.class);
        DegradeRuleManager.loadRules(RequestService.degradeRuleList);
        init();
    }

    public static void init() {
        logger.info("SystemMemory load ......");
        try {
            String ipFilePath = Objects.requireNonNull(ApplicationUtil.getPropertie("ip.file.path", String.class));
            Resource resource = new DefaultResourceLoader().getResource(ipFilePath);
            Path ipPath;
            if (resource.isFile()) {
                ipPath = resource.getFile().toPath();
            } else {
                Path temp = Files.createTempFile("qqwry_", ".dat");
                try (InputStream inputStream = resource.getInputStream()) {
                    Files.copy(inputStream, temp, StandardCopyOption.REPLACE_EXISTING);
                }
                ipPath = temp;
            }
            IpAnalyseUtil.load(ipPath);
        } catch (Exception e) {
            logger.error("init error:{}", e.getMessage(), e);
        }
        loadRedisData();
        indexDataLoader.init();
        logger.info("SystemMemory load end ......");
    }

    private static void loadRedisData() {
        FILTER_FLAG = redis.hasKey(RedisConstants.USER_FILTER);
        SAVE_DEVICE_FLAG = redis.hasKey(RedisConstants.SAVE_DEVICE_FLAG);
        GETUI_TOKEN = redis.opsForValue().get(RedisConstants.GETUI_TOKEN);
        GETUI_TOKEN = redis.opsForValue().get(RedisConstants.GETUI_TOKEN);
        GROSS_PROFIT = redis.opsForValue().get(RedisConstants.GROSS_PROFIT);
        DIDI_DMP_MAP = redis.opsForHash().entries(RedisConstants.DIDI_DMP_MAP);
        DIDI_REQ_SLOT_MAP = getDidiReqSlotMap();
        USER_WHITE = redis.opsForSet().members(RedisConstants.USER_WHITE);
        PROFIT_VALUE = redis.opsForValue().get(RedisConstants.PROFIT_VALUE);
    }


    /**
     * 程序加载广告位限制
     *
     * @param slot 广告位信息
     */
    public static void loadSlotSwitch(Slot slot) {
        String key = slot.getSlotId() + "_" + slot.getDspSlotId();
        Object flowImpCount = redis.opsForHash().get(RedisConstants.SLOT_FLOW, key);
        Object flowImpTotalCount = redis.opsForHash().get(RedisConstants.SLOT_FLOW_TOTAL, key);
        if (flowImpCount != null && slot.getIsEvenly() && slot.getFlowSize() <= Integer.parseInt(flowImpCount.toString())) {
            SLOT_SWITCH.add(key);
        } else if (flowImpTotalCount != null && slot.getFlowSizeTotal() <= Integer.parseInt(flowImpTotalCount.toString())) {
            SLOT_SWITCH.add(key);
        } else {
            SLOT_SWITCH.remove(key);
        }
    }

    /**
     * 程序加载DSP广告位限制
     * 判断redis中请求或展示总数是否达到限制。达到就限制此广告位。 否则不限制。
     *
     * @param slotDspRule DSP广告位信息
     */
    public static void loadSlotDspSwitch(SlotDspRule slotDspRule) {
        if (slotDspRule.getFlowType() != 0) {
            Object dspSlotTotalCount = redis.opsForHash().get(RedisConstants.SLOT_DSP_TOTAL, slotDspRule.getDspSlotId().toString());
            if (dspSlotTotalCount != null && slotDspRule.getFlowSize() <= Integer.parseInt(dspSlotTotalCount.toString())) {
                SLOT_DSP_SWITCH.add(slotDspRule.getDspSlotId());
            } else {
                SLOT_DSP_SWITCH.remove(slotDspRule.getDspSlotId());
            }
        } else {
            SLOT_DSP_SWITCH.remove(slotDspRule.getDspSlotId());
        }
    }

    /**
     * 检查广告位是否限制
     *
     * @param slotId    广告位id
     * @param dspSlotId dsp 广告位id
     * @return flase 表示已经限制
     */
    public static boolean checkSlotFlow(Integer slotId, Integer dspSlotId) {
        return !SLOT_SWITCH.contains(slotId + "_" + dspSlotId) && !SLOT_DSP_SWITCH.contains(dspSlotId);
    }

    /**
     * 检查是否需要记录请求日志
     *
     * @param slotId    广告位id
     * @param dspSlotId dsp 广告位id
     * @return flase 表示已经限制
     */
    public static boolean checkUserLog(Integer slotId, Integer dspSlotId, String type) {
        return !USER_LOG_SWITCH.contains(slotId + "_" + dspSlotId + type);
    }

    public static List<CounterUserInfo> getUserInfoVolume() {
        USER_INFO_LOCK.lock();
        try {
            if (CollectionUtils.isEmpty(SystemMemory.USER_INFO_VOLUME)) {
                return null;
            }
            //String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATE_PATTERN);
            //List<CounterUserInfo> data = new ArrayList<>(SystemMemory.USER_INFO_VOLUME.size());
            //for (CounterUserInfo item : SystemMemory.USER_INFO_VOLUME) {
            //    if (ObjectUtil.isNotEmpty(item)) {
            //        CounterUserInfo to = new CounterUserInfo();
            //        USERINFO_COPIER.copy(item, to, null);
            //        to.setDate(date);
            //        data.add(to);
            //    }
            //}
            logger.info("consumeCounterUserInfo OriginalSize：{}", SystemMemory.USER_INFO_VOLUME.size());
            List<CounterUserInfo> data = new ArrayList<>(SystemMemory.USER_INFO_VOLUME);
            SystemMemory.USER_INFO_VOLUME.clear();
            return data;
        } catch (Exception e) {
            logger.error("consumeCounterUserInfo error:{}", e.getMessage(), e);
            throw e;
        } finally {
            USER_INFO_LOCK.unlock();
        }
    }


    public static void setUserInfoVolume(CounterUserInfo userInfoVolume) {
        if (!USER_INFO_LOCK.isLocked()) {
            SystemMemory.USER_INFO_VOLUME.add(userInfoVolume);
        }
    }

    /**
     * 获取滴滴跟个推DMP人群包映射关系
     *
     * @param taskids 个推任务id
     * @return 映射id
     */
    public static List<String> getDidiDmpMap(List<String> taskids) {
        List<String> target = new ArrayList<>();
        if (CollectionUtils.isEmpty(taskids)) {
            return target;
        }
        taskids.forEach(taskid -> {
            Object val = DIDI_DMP_MAP.get(taskid);
            if (val != null) {
                target.add(val.toString());
            }
        });
        return target;
    }


    private static Map<Integer, Integer> getDidiReqSlotMap() {
        DIDI_REQ_SLOT_MAP.clear();
        Map<Integer, Integer> slotMap = new HashMap<>();
        Map<Object, Object> target = redis.opsForHash().entries(RedisConstants.DIDI_SLOT_MAP);
        if (!CollectionUtils.isEmpty(target)) {
            target.forEach((slot, map) -> {
                slotMap.put(Integer.parseInt(slot.toString()), Integer.parseInt(map.toString()));
            });
        }
        return slotMap;
    }

    /**
     * 获取DSP用户填充
     */
    public static List<DspUserReqData> getFillUserList() {
        FILLING_USER_LOCK.lock();
        List<DspUserReqData> userList = new ArrayList<>(FILLING_USER_INIT_SIZE);
        try {
            XxlJobHelper.log("from memory get data size:{}", SystemMemory.FILLING_USER.size());
            if (CollectionUtils.isEmpty(SystemMemory.FILLING_USER)) {
                return userList;
            }
            String nowTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
            SystemMemory.FILLING_USER.forEach(fillUser -> {
                userList.add(DspUserReqData.builder()
                        .reqTime(nowTime)
                        .dspId(fillUser.getDspId())
                        .dspSlotId(fillUser.getDspSlotId())
                        .userId(fillUser.getUserId())
                        .isFill(1)
                        .reqCount(1)
                        .build());
            });
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.log("exception data:{}", JSON.toJSONString(SystemMemory.FILLING_USER));
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            SystemMemory.FILLING_USER.clear();
            FILLING_USER_LOCK.unlock();
        }
        return userList;
    }

    public static void setFillUser(CounterFillUser counterFillUser) {
        if (FILLING_USER_LOCK.isLocked()) {
            otherlog.info("fillUser lose");
            return;
        }
        SystemMemory.FILLING_USER.add(counterFillUser);
    }

    /**
     * 获取DSP用户填充
     */
    public static List<DspUserReqData> getNotFillUserList() {
        NOT_FILLING_USER_LOCK.lock();
        List<DspUserReqData> userList = new ArrayList<>(NOT_FILLING_USER_INIT_SIZE);
        try {
            logger.info("dspUserReqSmtNotFill memory size:{}", SystemMemory.NOT_FILLING_USER.size());
            XxlJobHelper.log("from memory get data size:{}", SystemMemory.NOT_FILLING_USER.size());
            if (CollectionUtils.isEmpty(SystemMemory.NOT_FILLING_USER)) {
                return userList;
            }
            String nowTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
            SystemMemory.NOT_FILLING_USER.forEach(fillUser -> {
                userList.add(DspUserReqData.builder()
                        .reqTime(nowTime)
                        .dspId(fillUser.getDspId())
                        .dspSlotId(fillUser.getDspSlotId())
                        .userId(fillUser.getUserId())
                        .isFill(0)
                        .reqCount(1)
                        .build());
            });
        } catch (Exception e) {
            XxlJobHelper.log(e);
            XxlJobHelper.log("exception data:{}", JSON.toJSONString(SystemMemory.NOT_FILLING_USER));
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            SystemMemory.NOT_FILLING_USER.clear();
            NOT_FILLING_USER_LOCK.unlock();
        }
        return userList;
    }

    public static void setNotFillUser(CounterFillUser counterFillUser) {
        if (NOT_FILLING_USER_LOCK.isLocked()) {
            otherlog.info("notFillUser lose");
            return;
        }
        SystemMemory.NOT_FILLING_USER.add(counterFillUser);
    }

}

