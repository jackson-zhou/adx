package com.dezhong.adx.rtb.match;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.SlotDspRule;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.index.impl.DauConfigIndex;
import com.dezhong.adx.rtb.index.impl.SlotDspIndex;
import com.dezhong.adx.rtb.service.DauConfigService;
import com.dezhong.adx.rtb.service.LogService;
import com.dezhong.adx.rtb.service.helper.RedisServiceHelper;
import com.dezhong.adx.rtb.service.helper.RtaServiceHelper;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.DateUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 广告位基本匹配
 *
 * @author by cjf on 2020/04/26.
 */
@Slf4j
@Component
public class SlotMatch {

    private final Logger temp = LoggerFactory.getLogger("temp");

    @Resource
    private LogService logService;

    @Resource
    private SlotDspIndex slotDspIndex;
    @Resource
    private RedisServiceHelper redisServiceHelper;
    @Resource
    private RtaServiceHelper rtaServiceHelper;
    @Resource
    private StringRedisTemplate redis;
    @Resource
    private DauConfigIndex dauConfigIndex;
    @Resource
    private DauConfigService dauConfigService;

    /**
     * 广告位配置匹配
     *
     * @param slot 广告位信息
     * @return false 表示已经不通过
     */
    public boolean baseSlotMatching(Slot slot, BidRequest request) {
        String key = slot.getSlotId() + "_" + slot.getDspSlotId();
        if (!passAdSlotLimit(slot, request, key)) {
            return false;
        }

        // 后续改这个逻辑要留意，正式环境有可能有人传 test = 1
        if (request.getTest() == 1 && slot.getIsTest()) {
            log.info("渠道 qps slotId：{}", slot.getSlotId());
            return true;
        }
        // 顺序不能乱，会影响业务逻辑
        boolean flag = passTimeMatching(slot, request, key)
                && passPhoneBrand(slot, request, key)
                && checkCity(slot.getSpecificAreas(), request.getProvince(), request.getCity())
                && passUserSwitch(slot, request)
                && passRatUserRule(slot, request, key)
                && passChannelSlotQps(slot, request, key)
                && passDspSlotQps(slot, request, key)
                && dauConfigCheck(slot, request, key);
        // 如果是 false， 校验下是否需要记录请求参数日志，aop 没拦截这块
        if (!flag) {
            logService.headerReqLog(slot, request, null);
        }
        return flag;
    }



    /**
     * DAU 配置校验
     *
     * @return false 表示已经不通过
     */
    private boolean dauConfigCheck(Slot slot, BidRequest request, String key) {
        DspDauConfig dspDauConfig = dauConfigIndex.get(slot.getDspSlotId());
        if (Objects.isNull(dspDauConfig)) {
            return true;
        }

        String userId = request.getUserIdMd5();
        String dauId = "#" + dspDauConfig.getDauId() + "#";
        String hashBucketKey = dauConfigService.calcHashKey(userId);
        Object dauIdList = redis.opsForHash().get(hashBucketKey, userId);
        request.setDauConfigId(dspDauConfig.getDauId());

        // 用户请求过 直接放行
        boolean userExist = !Objects.isNull(dauIdList) && dauIdList.toString().contains(dauId);
        if (userExist) {
            return true;
        }

        //判断是否特殊配置操作
        if (dspDauConfig.getDauProportionSet() != null && dspDauConfig.getDauProportionSet() > 0) {
            //共享比例设置判断是否达量
            if (dspDauConfig.getDauProportionSet() == 1) {
                String dauProportionNum = redis.opsForValue().get(RedisConstants.DAU_PROPORTION_NUM + dspDauConfig.getDauId() + dspDauConfig.getDspSlotId());
                if (ObjectUtil.isNotEmpty(dauProportionNum) && Long.parseLong(dauProportionNum) >= dspDauConfig.getDauProportionNum()) {
                    request.setCheckInfo("DAU 配置共享比例达限");
                    return false;
                }

                if (calcDauHour(request, dauProportionNum, RedisConstants.DAU_PROPORTION_HOUR_NUM + dspDauConfig.getDauId() + dspDauConfig.getDspSlotId())) {
                    return false;
                }
                redis.opsForValue().increment(RedisConstants.DAU_PROPORTION_NUM + dspDauConfig.getDauId() + dspDauConfig.getDspSlotId(), 1);
            } else if (dspDauConfig.getDauProportionSet() == 2) {
                String dauProportionTotal = redis.opsForValue().get(RedisConstants.DAU_PROPORTION_TOTAL + dspDauConfig.getDauId());
                if (ObjectUtil.isNotEmpty(dauProportionTotal) && Long.parseLong(dauProportionTotal) >= dspDauConfig.getDauProportionNum()) {
                    request.setCheckInfo("DAU 配置共享总合达限");
                    return false;
                } else if (ObjectUtil.isEmpty(dauProportionTotal)) {
                    // 切换风格的时候，初始化数值，不然跑超
                    String dauTotal = redis.opsForValue().get(RedisConstants.DAU_TOTAL + dspDauConfig.getDauId());
                    if (dauTotal != null) {
                        redis.opsForValue().set(RedisConstants.DAU_PROPORTION_TOTAL + dspDauConfig.getDauId(), dauTotal);
                    }
                }

                if (calcDauHour(request, dauProportionTotal, RedisConstants.DAU_PROPORTION_HOUR_TOTAL + dspDauConfig.getDauId().toString())) {
                    return false;
                }
                redis.opsForValue().increment(RedisConstants.DAU_PROPORTION_TOTAL + dspDauConfig.getDauId(), 1);
            }
        } else {
            // 总量已达量
            String dauTotal = redis.opsForValue().get(RedisConstants.DAU_TOTAL + dspDauConfig.getDauId());
            if (dauTotal != null && Long.parseLong(dauTotal) >= dspDauConfig.getDauNum()) {
                request.setCheckInfo("DAU 配置限制");
                return false;
            }

            // 匀速投放小时dau总量
            if (calcDauHour(request, dauTotal, RedisConstants.DAU_HOUR_TOTAL + dspDauConfig.getDauId().toString())) {
                return false;
            }
        }

        // 总请求数
        redis.opsForValue().increment(RedisConstants.DAU_TOTAL + dspDauConfig.getDauId().toString(), 1);
        // 记录用户请求
        if (Objects.isNull(dauIdList)) {
            // 新增用户 dau 配置
            redis.opsForHash().put(hashBucketKey, userId, dauId);
        } else if (!dauIdList.toString().contains(dauId)) {
            // 追加用户 dau 配置
            redis.opsForHash().put(hashBucketKey, userId, dauIdList + "_" + dauId);
        }
        return true;
    }


    private boolean calcDauHour(BidRequest request, String dauTotalNum, String hourDauKey) {
        Object configTotal = redis.opsForHash().get(hourDauKey, DateUtil.thisHour(true) + "_" + DateUtil.thisMinute());
        if (configTotal != null) {
            long hourTotal = Long.parseLong(configTotal.toString());
            // 小时dau总量达量
            if (Objects.nonNull(dauTotalNum) && Long.parseLong(dauTotalNum) >= hourTotal) {
                request.setCheckInfo("DAU 匀速投放限制 hourTotal=" + hourTotal);
                return true;
            }
        }
        return false;
    }

    /**
     * 用户限制判断
     *
     * @return false 表示已经不通过
     */
    public boolean passUserSwitch(Slot slot, BidRequest request) {
        if (slot.getFrequencyControlStatus()) {
            return true;
        }
        if (Boolean.TRUE.equals(redis.opsForSet().isMember(RedisConstants.USER_SWITCH + StringUtil.hashModulo(request.getUserId() + slot.getDspId(),
                SystemConstants.USER_SWITCH_BUCKET), request.getUserId() + slot.getDspId()))) {
            request.setCheckInfo("用户频次控制");
            return false;
        }
        return true;
    }


    /**
     * 判断是否在指定城市
     *
     * @param tempSelect Map<String, Set<String>>
     * @param region     String
     * @param city       String
     * @return boolean
     */
    private static boolean checkCity(Map<String, Set<String>> tempSelect, String region, String city) {
        if (!CollectionUtil.isNotEmpty(tempSelect)) {
            return true;
        }
        if (CollectionUtil.isNotEmpty(tempSelect.get("0"))) {
            return true;
        }
        AtomicReference<Set<String>> citysSelected = new AtomicReference<>();
        tempSelect.forEach((key, value) -> {
            if (key.contains(region)) {
                citysSelected.set(value);
            }
        });

        // 如果 省份为null,或者省份不匹配,则不通过匹配
        if (!StringUtils.hasText(region) || !StringUtils.hasText(city) || citysSelected.get() == null) {
            return false;
        }
        // 全选该省的 市 或 市级匹配成功，则通过匹配
        return (citysSelected.get().contains("0") || JSON.toJSONString(citysSelected).contains(city.trim()));
    }


    /**
     * 广告位流量限制匹配
     *
     * @param slot 广告位信息
     * @return false 表示已经限制
     */
    private boolean passAdSlotLimit(Slot slot, BidRequest request, String key) {
        if (SystemMemory.checkSlotFlow(slot.getSlotId(), slot.getDspSlotId())) {
            return true;
        } else {
            request.setCheckInfo("广告位限流");
            if (request.isFlagLog()) {
                log.info("广告位限流：{}", key);
            }
            return false;
        }
    }

    /**
     * 广告位时间限制匹配
     *
     * @param slot 广告位信息
     * @return false 表示未到投放时间
     */
    private boolean passTimeMatching(Slot slot, BidRequest request, String key) {
        // 空表示无限制
        if (slot.getTimeArray() == null) {
            return true;
        }
        if (!DateUtil.compareStartTimeAndPutTimeForNow(slot.getTimeArray())) {
            request.setCheckInfo("广告位未到投放时间");
            if (request.isFlagLog()) {
                log.info("广告位未到投放时间：{}", key);
            }
            return false;
        } else {
            return true;
        }
    }

    /**
     * 广告位手机品牌匹配
     *
     * @param slot 广告位信息
     * @return false 表示未通过
     */
    private boolean passPhoneBrand(Slot slot, BidRequest request, String key) {
        // 空表示无限制
        if (!StringUtils.hasText(slot.getPhoneBrand()) || "0".equals(slot.getPhoneBrand())) {
            return true;
        }
        if (!slot.getPhoneBrand().contains(request.getDevice().getMake().toUpperCase(Locale.ROOT))) {
            request.setCheckInfo("广告位手机品牌匹配未匹配");
            if (request.isFlagLog()) {
                log.info("广告位手机品牌匹配未匹配：{}", key);
            }
            return false;
        } else {
            return true;
        }
    }

    /**
     * DSP广告位QPS限制
     *
     * @param slot 广告位信息
     * @return false 表示未通过
     */
    private boolean passDspSlotQps(Slot slot, BidRequest request, String key) {
        SlotDspRule slotDspRule = slotDspIndex.get(slot.getDspSlotId());
        if (slotDspRule == null) {
            return false;
        }
        if (slotDspRule.getMaxQps() > 0) {
            DspDauConfig dspDauConfig = dauConfigIndex.get(slot.getDspSlotId());
            if (!Objects.isNull(dspDauConfig) && dspDauConfig.getIgnoreQps() == 0 && dauIsInStorage(request, slot)) {
                return true;
            }
            boolean flag = redisServiceHelper.qpsLimit(RedisConstants.DSP_SLOT_FLOW_LIMIT + slotDspRule.getDspSlotId(),
                    slotDspRule.getMaxQps(), 1);
            if (!flag) {
                request.setCheckInfo("DSP 广告位QPS限制");
                if (request.isFlagLog()) {
                    log.info("DSP 广告位QPS限制：{}", key);
                }
            }
            return flag;
        }
        return true;
    }

    /**
     * 渠道广告位QPS限制
     *
     * @param slot 广告位信息
     * @return false 表示未通过
     */
    private boolean passChannelSlotQps(Slot slot, BidRequest request, String key) {
        if (slot.getQps() != 0) {
            DspDauConfig dspDauConfig = dauConfigIndex.get(slot.getDspSlotId());
            if (!Objects.isNull(dspDauConfig) && dspDauConfig.getIgnoreQps() == 0 && dauIsInStorage(request, slot)) {
                return true;
            }
            boolean flag = redisServiceHelper.qpsLimit(RedisConstants.CHANNEL_SLOT_FLOW_LIMIT + slot.getSlotId() + ":" + slot.getDspSlotId(),
                    slot.getQps(), 1);
            if (!flag) {
                request.setCheckInfo("渠道 广告位QPS限制");
                if (request.isFlagLog()) {
                    log.info("渠道 广告位QPS限制：{}", key);
                }
            }
            return flag;
        }
        return true;
    }


    /**
     * Rta 秒针定向规则
     * <p>
     * TODO 前期先打印日志，后续待删除
     *
     * @param slot    广告位信息
     * @param request 请求信息
     * @param key     key
     * @return false 表示未通过
     */
    private boolean passRatUserRule(Slot slot, BidRequest request, String key) {

        if (slot.getRtaStatus() && !request.isRtaExecFlag()) {
            temp.info("prur req key:{},userId:{}", slot.getSlotId(), request.getUserIdMd5());
            boolean result = rtaServiceHelper.miaoZhenRtaAsk(request, slot);
            request.setRtaExecFlag(true);
            request.setRtaUserBlackFlag(!result);

            if (!result) {
                request.setCheckInfo("RTA定向限制");
                temp.info("prur balck key:{},userId:{}", slot.getSlotId(), request.getUserIdMd5());
                redis.opsForHash().increment(RedisConstants.SECOND_HAND_RATIO, slot.getChannelId() + "_" + slot.getSlotId() + "_" + slot.getDspId() + "_" + slot.getDspSlotId(), 1);
            } else {
                redis.opsForHash().increment(RedisConstants.SECOND_HAND_RATIO_NO, slot.getChannelId() + "_" + slot.getSlotId() + "_" + slot.getDspId() + "_" + slot.getDspSlotId(), 1);
            }
            return result;
        } else if (slot.getRtaStatus() && request.isRtaExecFlag()) {
            return !request.isRtaUserBlackFlag();
        }
        return true;
    }

    /**
     * 判断 dau 是否在库里
     *
     * @return true 在库
     */
    public boolean dauIsInStorage(BidRequest request, Slot slot) {
        DspDauConfig dspDauConfig = dauConfigIndex.get(slot.getDspSlotId());
        if (Objects.isNull(dspDauConfig)) {
            return false;
        }
        if (request.getDauStorageFlag() != null) {
            return request.getDauStorageFlag();
        }

        String userId = request.getUserIdMd5();
        String dauId = "#" + dspDauConfig.getDauId() + "#";
        String hashBucketKey = dauConfigService.calcHashKey(userId);
        Object dauIdList = redis.opsForHash().get(hashBucketKey, userId);
        request.setDauConfigId(dspDauConfig.getDauId());

        // 用户请求过 直接放行
        boolean flag = !Objects.isNull(dauIdList) && dauIdList.toString().contains(dauId);
        request.setDauStorageFlag(flag);
        return flag;


    }
}
