package com.adx.rtb.domain.slot.index.parser;

import com.adx.rtb.domain.slot.index.IndexDataLoader;
import com.adx.rtb.domain.slot.index.Parser;
import com.adx.rtb.domain.slot.index.impl.SlotIndex;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 广告位索引解析器
 * 迁移自旧代码的 SlotParser
 */
@Slf4j
@Component
public class SlotParser extends Parser {

    private final SlotIndex slotIndex;
    private final JdbcTemplate jdbcTemplate;
    private final StringRedisTemplate redis;

    public SlotParser(SlotIndex slotIndex, JdbcTemplate jdbcTemplate, StringRedisTemplate redis) {
        this.slotIndex = slotIndex;
        this.jdbcTemplate = jdbcTemplate;
        this.redis = redis;
    }

    @Override
    public void initParser() {
        log.info("initSlot start");
        slotIndex.clear();
        
        // 从数据库加载 Slot 数据
        String sql = """
            SELECT 
                wsf.slot_id,
                wsf.dsp_slot_id,
                wud.dsp_id,
                wud.dsp_name,
                wsd.dsp_slot_code,
                wsd.dsp_slot_ext,
                wsd.settlement_type AS dsp_settlement_type,
                wsi.channel_id,
                wsi.app_id,
                wsi.slot_type_id,
                wsf.slot_order,
                wsi.low_price AS channel_bidfloor,
                wsd.cpm_price AS dsp_bid_floor,
                wsf.profit_rate,
                wsf.auto_price,
                wsd.max_qps AS qps,
                wsi.is_test,
                wsf.is_evenly,
                wsf.put_time,
                wsf.phone_brand,
                wsf.specific_area,
                wsf.keyword,
                wsf.rta_status,
                wsf.frequency_control_status,
                wsf.second_hand_size,
                wsi.slot_name AS app_name,
                wsi.app_bundle,
                wsi.app_ver,
                wsf.flow_size,
                wsf.flow_type,
                wsf.flow_size_total,
                wud.bid_url AS route_address,
                wud.ekey,
                wud.price_macro,
                wsf.replace_domain_status,
                wsf.primary_domain_name
            FROM web_slot_flow AS wsf
            INNER JOIN web_slot_info AS wsi ON wsf.slot_id = wsi.slot_id
            INNER JOIN web_slot_dsp AS wsd ON wsf.dsp_slot_id = wsd.dsp_slot_id
            INNER JOIN web_user_dsp AS wud ON wsd.dsp_id = wud.dsp_id
            WHERE wsf.delivery_status = 0 
                AND wud.is_enable = 0 
                AND wsi.is_deleted = 0 
                AND wsd.is_enable = 0
            """;
        
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
        
        if (rows != null && !rows.isEmpty()) {
            rows.forEach(row -> {
                BiddingSlot slot = mapToBiddingSlot(row);
                if (slot != null) {
                    // 解析各种字段
                    parserSlotAppVer(slot);
                    parserSlotTimeRange(slot);
                    parserSlotFlowLimit(slot);
                    parseRouteAddress(slot);
                    parserGroupLocation(slot);
                    parserSlotPrimaryDomainName(slot);
                    
                    // 添加到索引
                    String key = slot.getSlotId() + "_" + slot.getDspSlotId();
                    slotIndex.add(key, slot);
                }
            });
        }
        
        log.info("initSlot end, loaded {} slots", slotIndex.getAll().size());
    }

    private BiddingSlot mapToBiddingSlot(Map<String, Object> row) {
        try {
            return BiddingSlot.builder()
                .slotId(getInt(row, "slot_id"))
                .dspSlotId(getInt(row, "dsp_slot_id"))
                .dspId(getInt(row, "dsp_id"))
                .dspName(getString(row, "dsp_name"))
                .dspSlotCode(getString(row, "dsp_slot_code"))
                .dspSlotExt(getString(row, "dsp_slot_ext"))
                .dspSettlementType(getInt(row, "dsp_settlement_type"))
                .channelId(getInt(row, "channel_id"))
                .appId(getInt(row, "app_id"))
                .slotTypeId(getInt(row, "slot_type_id"))
                .slotOrder(getInt(row, "slot_order"))
                .channelBidfloor(getInt(row, "channel_bidfloor"))
                .dspBidFloor(getInt(row, "dsp_bid_floor"))
                .profitRate(getInt(row, "profit_rate"))
                .autoPrice(getInt(row, "auto_price"))
                .qps(getInt(row, "qps"))
                .isTest(getInt(row, "is_test") != null && getInt(row, "is_test") == 1)
                .isEvenly(getInt(row, "is_evenly") != null && getInt(row, "is_evenly") == 1)
                .putTime(getString(row, "put_time"))
                .phoneBrand(getString(row, "phone_brand"))
                .specificArea(getString(row, "specific_area"))
                .keyword(getString(row, "keyword"))
                .rtaStatus(getInt(row, "rta_status") != null && getInt(row, "rta_status") == 1)
                .frequencyControlStatus(getInt(row, "frequency_control_status") != null && getInt(row, "frequency_control_status") == 1)
                .secondHandSize(getInt(row, "second_hand_size"))
                .appName(getString(row, "app_name"))
                .appBundle(getString(row, "app_bundle"))
                .appVer(getString(row, "app_ver"))
                .flowSize(getInt(row, "flow_size"))
                .flowType(getInt(row, "flow_type"))
                .flowSizeTotal(getInt(row, "flow_size_total"))
                .routeAddress(getString(row, "route_address"))
                .ekey(getString(row, "ekey"))
                .priceMacro(getString(row, "price_macro"))
                .replaceDomainStatus(getInt(row, "replace_domain_status") != null && getInt(row, "replace_domain_status") == 1)
                .primaryDomainName(getString(row, "primary_domain_name"))
                .build();
        } catch (Exception e) {
            log.error("Failed to map row to BiddingSlot", e);
            return null;
        }
    }

    private Integer getInt(Map<String, Object> row, String key) {
        Object value = row.get(key);
        if (value == null) return null;
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return null;
    }

    private String getString(Map<String, Object> row, String key) {
        Object value = row.get(key);
        return value != null ? value.toString() : null;
    }

    /**
     * 解析应用版本
     */
    private void parserSlotAppVer(BiddingSlot slot) {
        if (slot.getAppVer() != null && !slot.getAppVer().isEmpty()) {
            slot.setAppVers(Arrays.asList(slot.getAppVer().split(",")));
        }
    }

    /**
     * 解析投放时间段
     */
    private void parserSlotTimeRange(BiddingSlot slot) {
        String timeRange = slot.getPutTime();
        if (timeRange != null && !timeRange.isEmpty() && !"0".equals(timeRange)) {
            Pattern pattern = Pattern.compile(timeRange);
            int[] timeArray = new int[7]; // index 表示星期几，value表示时段设定
            for (int w = 0; w < 7; w++) {
                for (int h = 0; h < 24; h++) {
                    String str = w + "" + (h > 9 ? h : "0" + h);
                    Matcher matcher = pattern.matcher(str);
                    if (matcher.find()) {
                        timeArray[w] = timeArray[w] | (1 << h);
                    }
                }
            }
            slot.setTimeArray(timeArray);
        } else {
            // 如果没有限制，设置所有时间段
            int[] timeArray = new int[7];
            for (int w = 0; w < 7; w++) {
                for (int h = 0; h < 24; h++) {
                    timeArray[w] = timeArray[w] | (1 << h);
                }
            }
            slot.setTimeArray(timeArray);
        }
    }

    /**
     * 解析广告位匀速投放
     */
    private void parserSlotFlowLimit(BiddingSlot slot) {
        if (slot.getIsEvenly() != null && slot.getIsEvenly()) {
            String key = slot.getSlotId() + "_" + slot.getDspSlotId();
            String flowTotalKey = "slot:flow:total:" + key;
            
            Long flowImpCountTotal = redis.opsForHash().increment("slot:flow:total", key, 0);
            if (flowImpCountTotal == null) {
                flowImpCountTotal = 0L;
            }
            
            // 计算剩余流量分配（简化实现）
            int nowHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
            int remainingHours = 24 - nowHour;
            if (remainingHours > 0 && slot.getFlowSizeTotal() != null) {
                int result = (int) ((slot.getFlowSizeTotal() - flowImpCountTotal) / remainingHours / 12);
                slot.setFlowSize(Math.max(result, 0));
            }
        }
    }

    /**
     * 解析路由地址
     */
    private void parseRouteAddress(BiddingSlot slot) {
        if (slot.getRouteAddress() != null && !slot.getRouteAddress().isEmpty()) {
            slot.setRouteAddressList(Arrays.asList(slot.getRouteAddress().split(",")));
        }
    }

    /**
     * 解析指定区域限制
     */
    private void parserGroupLocation(BiddingSlot slot) {
        Map<String, Set<String>> locationMap = new HashMap<>();
        String specificArea = slot.getSpecificArea();
        if (specificArea != null && !specificArea.isEmpty() && !"0".equals(specificArea)) {
            for (String str : specificArea.split(",")) {
                String[] splitForProvince = str.trim().split(":");
                if (splitForProvince.length == 2) {
                    Set<String> setTemp = new HashSet<>();
                    for (String city : splitForProvince[1].split("\\|")) {
                        setTemp.add(city.trim());
                    }
                    locationMap.put(splitForProvince[0].trim(), setTemp);
                }
            }
        }
        slot.setSpecificAreas(locationMap);
    }

    /**
     * 解析主域名
     */
    private void parserSlotPrimaryDomainName(BiddingSlot slot) {
        if (slot.getPrimaryDomainName() != null && !slot.getPrimaryDomainName().isEmpty()) {
            slot.setPrimaryDomainNames(Arrays.asList(slot.getPrimaryDomainName().split(",")));
        }
    }
}

