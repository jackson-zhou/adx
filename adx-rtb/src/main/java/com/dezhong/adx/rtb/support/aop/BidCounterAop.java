package com.dezhong.adx.rtb.support.aop;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.CounterFillUser;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.config.properties.BidConfig;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.dao.entity.ReportRule;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.service.helper.RedisServiceHelper;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.MonitorUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 竞价计数器统计
 *
 * @author by cjf on 2020/10/13.
 */
@Slf4j
@Aspect
@Component
@DependsOn("applicationUtil")
public class BidCounterAop {

    @Value("${business.req-limit}")
    private boolean reqLimitFlag;
    @Resource
    private BidConfig bidConfig;


    @Resource
    private SlotIndex slotIndex;
    @Resource
    private RedisServiceHelper redisService;

    @Value("${domain.replace.url}")
    private String DOMAIN_URL;
    @Value("${domain.replace.material.url}")
    private String MATERIAL_DOMAIN_URL;

    @After(value = "execution(*  com.dezhong.adx.rtb.manager.RequestService.bidding (..)) && args(bidRequest,slot)", argNames = "bidRequest,slot")
    public void afterMethod(BidRequest bidRequest, Slot slot) {
        SystemMemory.REQUEST_VOLUME.add(slot.getChannelId() + "_" + slot.getDspId() + "_" + slot.getSlotId() + "_" + slot.getDspSlotId() + "_" + slot.getAppId() + "_" + bidRequest.getDauConfigId());
        SystemMemory.DAU_DATA_SMT.put(Objects.requireNonNull(StringUtil.jointKey(slot.getSlotId(), slot.getDspSlotId(), bidRequest.getUserIdMd5())), 1);
        SystemMemory.REQUEST_DSP_SLOT_VOLUME.add(slot.getDspSlotId());

        //拦截 slot实体，统计qps
        MonitorUtil.monitorQps(slot);
    }


    //  前置拦截: 拦截渠道请求光刚过来的状态。
    @Around(value = "execution(*  com.dezhong.adx.rtb.service.impl.BiddingServiceImpl.bidding (..)) && args(request)", argNames = "pdj,request")
    public BidResponse before(ProceedingJoinPoint pdj, BidRequest request) {
        if (CollectionUtil.isEmpty(request.getImp())) {
            return null;
        }
        // 记录渠道广告位请求数。
        Integer channelId = slotIndex.getChannelBySlotId(request.getImp().get(0).getTagid());
        if (channelId != null) {
            SystemMemory.CHANNEL_REQ.add(channelId + "_" + request.getImp().get(0).getTagid());
        }

        BidResponse bidResponse = null;

        try {
            bidResponse = (BidResponse) pdj.proceed();

            if (bidResponse != null) {
                // 记录渠道广告位响应数据。
                if (channelId != null) {
                    SystemMemory.CHANNEL_RES.add(channelId + "_" + request.getImp().get(0).getTagid());
                    // 替换域名
                    if (bidResponse.getSlot().getReplaceDomainStatus()) {
                        domainNameReplace(bidResponse);
                    }
                }
            }
        } catch (Throwable e) {
            log.error("BiddingServiceImpl.bidding Around error:{}", e.getMessage(), e);
        }
        return bidResponse;
    }

    @AfterReturning(value = "execution(*  com.dezhong.adx.rtb.manager.RequestService.bidding (..)) && args(bidRequest,slot)",
            returning = "result", argNames = "bidRequest,slot,result")
    public void afterReturning(BidRequest bidRequest, Slot slot, List<BidResponse> result) {

        if (ObjectUtil.isNotEmpty(bidRequest) && ObjectUtil.isNotEmpty(bidRequest.getDevice()) && bidRequest.getDevice().getOs().equals(OsTypeEnum.IOS)) {
            incrementValues(slot.getChannelId() + "_" + slot.getSlotId() + "_" + slot.getDspId() + "_" + slot.getDspSlotId(), getReportRule(bidRequest.getDevice()));
        }

        if (CollectionUtil.isNotEmpty(result)) {
            String key = slot.getChannelId() + "_" + slot.getDspId() + "_" + slot.getSlotId() + "_" + slot.getDspSlotId() + "_" + slot.getAppId() + "_" + bidRequest.getDauConfigId();
            SystemMemory.FILLING_VOLUME.add(key);
            int time = (int) (System.currentTimeMillis() - bidRequest.getReqStartTime());

            if (time > bidConfig.getBuried().getTimeout()) {
                //这里不给毫秒，如果超时了就添加1，后面才能以这个字段值计算超时率
                SystemMemory.TIME_VOLUME.add(key, 1);
            }
            SystemMemory.DURATION_VOLUME.add(key, time);
            int deeplinkNumber = 0;
            for (BidResponse bidResponse : result) {
                if (ObjectUtils.isNotEmpty(bidResponse.getCreative())) {
                    if (StringUtils.hasText(bidResponse.getCreative().getDeeplink())) {
                        deeplinkNumber++;
                    }
                }
            }
            SystemMemory.DEEPLINK_VOLUME.add(key, deeplinkNumber);
            MonitorUtil.monitorDspIsRes(slot.getDspName(), true);

            if (reqLimitFlag && Objects.equals(slot.getDspId(), 2030)) {
                SystemMemory.setFillUser(new CounterFillUser(slot.getDspId(), slot.getDspSlotId(), bidRequest.getUserId()));
            }
        } else {
            MonitorUtil.monitorDspIsRes(slot.getDspName(), false);
            if (reqLimitFlag && Objects.equals(slot.getDspId(), 2030)) {
                SystemMemory.setNotFillUser(new CounterFillUser(slot.getDspId(), slot.getDspSlotId(), bidRequest.getUserId()));
            }
        }
    }


    /**
     * 计数器
     *
     * @param key        Integer
     * @param reportRule ReportRule
     */
    private static void incrementValues(String key, ReportRule reportRule) {
        ReportRule mapReportRule = SystemMemory.gdtRule.get(key);
        if (ObjectUtil.isNotEmpty(mapReportRule)) {
            mapReportRule.setReqSum(mapReportRule.getReqSum() + reportRule.getReqSum());
            mapReportRule.setDeviceStartSec(mapReportRule.getDeviceStartSec() + reportRule.getDeviceStartSec());
            mapReportRule.setDeviceNameMd5(mapReportRule.getDeviceNameMd5() + reportRule.getDeviceNameMd5());
            mapReportRule.setHardwareMachine(mapReportRule.getHardwareMachine() + reportRule.getHardwareMachine());
            mapReportRule.setPhysicalMemoryByte(mapReportRule.getPhysicalMemoryByte() + reportRule.getPhysicalMemoryByte());
            mapReportRule.setHarddiskSizeByte(mapReportRule.getHarddiskSizeByte() + reportRule.getHarddiskSizeByte());
            mapReportRule.setSystemUpdateSec(mapReportRule.getSystemUpdateSec() + reportRule.getSystemUpdateSec());
            mapReportRule.setHardwareModel(mapReportRule.getHardwareModel() + reportRule.getHardwareModel());
            mapReportRule.setLanguage(mapReportRule.getLanguage() + reportRule.getLanguage());
            mapReportRule.setCountry(mapReportRule.getCountry() + reportRule.getCountry());
            mapReportRule.setTimeZone(mapReportRule.getTimeZone() + reportRule.getTimeZone());
            mapReportRule.setMangoIdfv(mapReportRule.getMangoIdfv() + reportRule.getMangoIdfv());
            mapReportRule.setMangoCpuNum(mapReportRule.getMangoCpuNum() + reportRule.getMangoCpuNum());
        } else {
            SystemMemory.gdtRule.put(key, reportRule);
        }
    }

    /**
     * 判断是否支持某些参数（广点通） mangoIdfv、mangoCpuNum 是芒果参数统计
     *
     * @param device Device
     * @return ReportRule
     */
    public static ReportRule getReportRule(Device device) {
        return ReportRule.builder()
                .reqSum(1)
                .deviceStartSec(StringUtils.hasText(device.getDevice_start_sec()) ? 1 : 0)
                .deviceNameMd5(StringUtils.hasText(device.getDevice_name_md5()) ? 1 : 0)
                .hardwareMachine(StringUtils.hasText(device.getHardware_machine()) ? 1 : 0)
                .physicalMemoryByte(ObjectUtil.isNotEmpty(device.getMem_total()) ? 1 : 0)
                .harddiskSizeByte(ObjectUtil.isNotEmpty(device.getDisk_total()) ? 1 : 0)
                .systemUpdateSec(StringUtils.hasText(device.getSystem_update_sec()) ? 1 : 0)
                .hardwareModel(StringUtils.hasText(device.getHardware_model()) ? 1 : 0)
                .country(StringUtils.hasText(device.getCountry()) ? 1 : 0)
                .language(StringUtils.hasText(device.getLanguage()) ? 1 : 0)
                .timeZone(StringUtils.hasText(device.getTime_zone()) ? 1 : 0)
                .mangoIdfv(StringUtils.hasText(device.getIdfv()) ? 1 : 0)
                .mangoCpuNum(ObjectUtil.isNotEmpty(device.getCpu_num()) ? 1 : 0)
                .mark(0)
                .build();

    }

    /**
     * 替换上报和素材域名，改为我方域名
     *
     * @param bidResponse BidResponse
     */
    public void domainNameReplace(BidResponse bidResponse) {
        // 替换上报链接域名
        Slot slot = bidResponse.getSlot();
        List<Track> tracking = bidResponse.getTracking();
        tracking.forEach(track -> track.setUrls(matcherDomain(track.getUrls(), slot.getPrimaryDomainNames(), DOMAIN_URL)));
        Creative creative = bidResponse.getCreative();
        creative.setClickUrl(matcherDomain(creative.getClickUrl(), slot.getPrimaryDomainNames(), MATERIAL_DOMAIN_URL));
        creative.setVideoUrl(matcherDomain(creative.getVideoUrl(), slot.getPrimaryDomainNames(), MATERIAL_DOMAIN_URL));
        creative.setLogoUrl(matcherDomain(creative.getLogoUrl(), slot.getPrimaryDomainNames(), MATERIAL_DOMAIN_URL));
        creative.setAppIconUrl(matcherDomain(creative.getAppIconUrl(), slot.getPrimaryDomainNames(), MATERIAL_DOMAIN_URL));
        creative.setImgUrl(matcherDomain(creative.getImgUrl(), slot.getPrimaryDomainNames(), MATERIAL_DOMAIN_URL));
    }

    /**
     * 匹配域名
     *
     * @param oldUrl    链接
     * @param oldDomain 原域名
     * @param newDomain 替换域名
     * @return 替换结果url
     */
    private String matcherDomain(String oldUrl, List<String> oldDomain, String newDomain) {
        if (StringUtil.isEmpty(oldUrl) || CollectionUtil.isEmpty(oldDomain)) {
            return oldUrl;
        }
        String hitDomain = null;
        for (String item : oldDomain) {
            if (oldUrl.contains(item)) {
                hitDomain = item;
            }
        }
        if (!StringUtils.hasText(hitDomain)) {
            return oldUrl;
        }

        Matcher matcher = Pattern.compile("(\\w+)://([^/:]*)" + hitDomain + "?").matcher(oldUrl);
        if (matcher.find()) {
            String budgetDomain = matcher.group();
            String domainCode = redisService.getDomainCodeMap(budgetDomain);
            return matcher.replaceFirst(newDomain + domainCode);
        }
        return oldUrl;
    }

    /**
     * 匹配域名 集合
     *
     * @param oldUrls   链接
     * @param oldDomain 原域名
     * @param newDomain 替换域名
     * @return 替换结果url
     */
    private List<String> matcherDomain(List<String> oldUrls, List<String> oldDomain, String newDomain) {
        if (CollectionUtil.isEmpty(oldUrls)) {
            return oldUrls;
        }
        List<String> newUrl = new ArrayList<>(oldUrls.size());
        oldUrls.forEach(item -> newUrl.add(matcherDomain(item, oldDomain, newDomain)));
        return newUrl;
    }

}
