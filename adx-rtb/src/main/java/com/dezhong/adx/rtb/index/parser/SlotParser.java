package com.dezhong.adx.rtb.index.parser;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.dao.entity.BrandModel;
import com.dezhong.adx.rtb.dao.mapper.BrandModelMapper;
import com.dezhong.adx.rtb.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.rtb.index.Parser;
import com.dezhong.adx.rtb.index.impl.SlotIndex;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author by cjf on 2021/06/28.
 */
@Slf4j
@Component
@DependsOn("systemMemory")
public class SlotParser extends Parser {

    @Resource
    private SlotIndex slotIndex;
    @Resource
    private SlotFlowMapper slotFlowMapper;
    @Resource
    private BrandModelMapper brandModelMapper;
    @Resource
    private StringRedisTemplate redis;

    @Override
    public void initParser() {
        log.info("initSlot start");
        slotIndex.clear();
        List<Slot> slotList = slotFlowMapper.selectAllSlotInfo();
        List<BrandModel> brandModels = brandModelMapper.selectList(new LambdaQueryWrapper<BrandModel>().eq(BrandModel::getPId, 0));
        if (CollectionUtil.isNotEmpty(slotList)) {
            slotList.forEach(slot -> {
                parserSlotAppVer(slot);
                parserSlotTimeRange(slot);
                parserSlotFlowLimit(slot);
                parseRouteAddress(slot);
                parserGroupLocation(slot);
                parserSlotPrimaryDomainName(slot);
                parserPhoneBrand(slot, brandModels);
                slotIndex.add(slot.getSlotId() + "_" + slot.getDspSlotId(), slot);
                // 加载广告位限制
                SystemMemory.loadSlotSwitch(slot);
            });
        }
        log.info("initSlot end");

    }

    /**
     * 解析广告位手机品牌投放
     *
     * @param slot 广告位信息
     */
    private void parserPhoneBrand(Slot slot, List<BrandModel> brandModels) {
        if (StringUtils.hasText(slot.getPhoneBrand()) && !"0".equals(slot.getPhoneBrand())) {
            StringJoiner joiner = new StringJoiner("|");
            brandModels.forEach(item -> {
                if (slot.getPhoneBrand().contains(item.getId().toString())) {
                    joiner.add(item.getAlias());
                }
            });
            slot.setPhoneBrand(joiner.toString());
        }
    }

    /**
     * 解析广告位投放时间段
     *
     * @param slot 广告位信息
     */
    private void parserSlotTimeRange(Slot slot) {
        String timeRange = slot.getPutTime();
        if (StringUtils.hasText(timeRange)) {
            Pattern pattern = Pattern.compile(timeRange);
            int[] timeArray = new int[7];// index 表示星期几，value表示时段设定
            for (int w = 0; w < 7; w++) {
                for (int h = 0; h < 24; h++) {
                    String str = w + "" + (h > 9 ? h : "0" + h);
                    Matcher matcher = pattern.matcher(str);
                    if (!StringUtils.hasText(timeRange) || timeRange.equals("0")) {
                        timeArray[w] = timeArray[w] | (1 << h);
                    } else if (matcher.find()) {
                        timeArray[w] = timeArray[w] | (1 << h);
                    }
                }
            }
            slot.setTimeArray(timeArray);
        }
    }

    /**
     * 解析广告位指定区域限制
     *
     * @param slot Slot
     */
    public void parserGroupLocation(Slot slot) {
        Map<String, Set<String>> locationMap = new HashMap<>();
        if (!(!StringUtils.hasText(slot.getSpecificArea()) || slot.getSpecificArea().equals("0"))) {
            for (String str : slot.getSpecificArea().split(",")) {
                String[] splitForProvince = str.trim().split(":");
                Set<String> setTemp = new HashSet<>();
                for (String city : splitForProvince[1].split("\\|")) {
                    setTemp.add(city.trim());
                }
                locationMap.put(splitForProvince[0].trim(), setTemp);
            }
        }
        slot.setSpecificAreas(locationMap);
    }

    /**
     * 解析路由地址
     *
     * @param slot 广告位信息
     */
    public void parseRouteAddress(Slot slot) {
        if (StringUtils.hasText(slot.getRouteAddress())) {
            slot.setRouteAddressList(Arrays.asList(slot.getRouteAddress().split(",")));
        }
    }

    /**
     * 解析广告位匀速投放
     *
     * @param slot 广告位信息
     */
    public void parserSlotFlowLimit(Slot slot) {
        if (slot.getIsEvenly()) {
            Long flowImpCountTotal;
            String key = slot.getSlotId() + "_" + slot.getDspSlotId();
            Object flowImpTotalCount = redis.opsForHash().get(RedisConstants.SLOT_FLOW_TOTAL, key);
            if (flowImpTotalCount == null) {
                flowImpCountTotal = redis.opsForHash().increment(RedisConstants.SLOT_FLOW_TOTAL, key, 1);
            } else {
                flowImpCountTotal = Long.valueOf(flowImpTotalCount.toString());
            }
            // 每 5 分钟
            int nowTime = DateUtil.calHour(new Date());
            int result = (int) ((slot.getFlowSizeTotal() - flowImpCountTotal) / (24 - nowTime) / 12);
            slot.setFlowSize(result);
        }
    }

    public void parserSlotAppVer(Slot slot) {
        if (StringUtils.hasText(slot.getAppVer())) {
            slot.setAppVers(Arrays.asList(slot.getAppVer().split(",")));
        }
    }

    public void parserSlotPrimaryDomainName(Slot slot) {
        if (StringUtils.hasText(slot.getPrimaryDomainName())) {
            slot.setPrimaryDomainNames(Arrays.asList(slot.getPrimaryDomainName().split(",")));
        }
    }

}
