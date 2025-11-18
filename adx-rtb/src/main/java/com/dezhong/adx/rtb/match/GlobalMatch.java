package com.dezhong.adx.rtb.match;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.util.IPZone;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.support.factory.ObjectPoolFactory;
import com.dezhong.adx.rtb.util.IpAnalyseUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import nl.basjes.parse.useragent.UserAgent;
import nl.basjes.parse.useragent.UserAgentAnalyzer;
import org.apache.commons.pool2.impl.GenericObjectPool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * @author by cjf on 2022/02/12.
 */
@Slf4j
@Component
public class GlobalMatch {
    @Resource
    private StringRedisTemplate redis;
    @Value("${spring.profiles.active}")
    private String active;


    private static final GenericObjectPool<UserAgentAnalyzer> uaPool;

    static {
        uaPool = new GenericObjectPool<>(new ObjectPoolFactory());
        uaPool.setMinIdle(3);
        uaPool.setMaxTotal(3);
    }


    private final List<String> whitelist = Arrays.asList("移动", "电信", "联通", "移动数据上网公共出口", "电信数据上网公共出口", "广电", "广电网", "广电宽带", "广电网络");

    public boolean matchRules(BidRequest request) {
        return matchBlackRules(request);
    }

    /**
     * 匹配黑名单数据规制
     *
     * @param request BidRequest
     * @return true 表示命重规制
     */
    public boolean matchBlackRules(BidRequest request) {
        if (!"dev".equals(active) && !"test".equals(active) ) {
            request.setTest(0);
        }

        if (StringUtils.hasText(request.getDevice().getDid())) {
            try {
                long l = Long.parseLong(request.getDevice().getDid());
                if (l > 870000000000000L || l < 850000000000000L) {
                    if (request.isFlagLog()) {
                        log.info("imei 规格异常。");
                    }
                    return true;
                }
            } catch (NumberFormatException e) {
                log.info("imei 规格异常。");
                return true;
            }
        }

        if (SystemMemory.USER_WHITE.contains(request.getUserId())) {
            request.setTest(1);
        }
        if (request.getTest() == 1) {
            return false;
        }
        // ------------------ 过滤冷数据，重复展示 ------------------
        if (!StringUtils.hasText(request.getUserId())) {
            return true;
        }

        if(request.getNocheck() == 0){
            if (Boolean.TRUE.equals(redis.opsForHash().hasKey(RedisConstants.USER_BLACK + StringUtil.hashModulo(request.getUserId(),
                    SystemConstants.USER_BLACK_BUCKET), request.getUserId()))) {
                if (request.isFlagLog()) {
                    log.info("黑名单过滤slot_id：{}, key：{}, userId:{}", request.getImp().get(0).getTagid(), RedisConstants.USER_BLACK + StringUtil.hashModulo(request.getUserId(), SystemConstants.USER_BLACK_BUCKET), request.getUserId());
                }
                return true;
            }

//            if (idcMatching(request)) {
//                if (request.isFlagLog()) {
//                    log.info("ip black:{}", request.getDevice().getIp());
//                }
//                return true;
//            }
        }

        return checkUaOsv(request);
    }

    /**
     * 判断是否 IDC 机房ip
     *
     * @param request BidRequest
     * @return true 表示命重
     */
    public boolean idcMatching(BidRequest request) {
        String ip = request.getDevice().getIp();
        Integer slotId = request.getImp().get(0).getTagid();
        if (!StringUtils.hasText(request.getDevice().getIp())) {
            return true;
        }
        if (ip.length() == 39) {
            return false;
        } else if (ip.length() > 16) {
            return true;
        }
        IPZone ipZone = IpAnalyseUtil.findIP(ip.trim());
        request.setCity(ipZone.getCity());
        request.setProvince(ipZone.getProvince());
        if (StringUtils.hasText(ipZone.getSubInfo()) && whitelist.contains(ipZone.getSubInfo())) {
            return Boolean.TRUE.equals(redis.opsForHash().hasKey(RedisConstants.USER_BLACK_IP + StringUtil.hashModulo(ip,
                    SystemConstants.USER_BLACK_IP_BUCKET), ip));
        } else {
            if (request.isFlagLog()) {
                log.info("ip 数据异常,slot:{},{}", slotId, JSON.toJSONString(ipZone));
            }
            return true;
        }
    }


    /**
     * 判断UA和osv是否一致
     *
     * @param request BidRequest
     * @return true 表示命重
     */
    public boolean checkUaOsv(BidRequest request) {
        String osv = request.getDevice().getOsv();
        String ua = request.getDevice().getUa();
        if (!StringUtils.hasText(ua) || !StringUtils.hasText(osv)) {
            if (request.isFlagLog()) {
                log.info("ua/osv 为空");
            }
            return true;
        }

        UserAgentAnalyzer obj = null;
        try {
            // 从对象池中获取对象
            obj = uaPool.borrowObject();
            UserAgent parse = obj.parse(ua);
            String uaosv = parse.getValue(UserAgent.OPERATING_SYSTEM_VERSION);

            if (!StringUtils.hasText(uaosv)) {
                log.info("uaosv null or deviceName null");
                return true;
            }
            if (!osv.equals(uaosv) && !(uaosv + ".0").equals(osv) && !(uaosv + ".0.0").equals(osv)) {
                log.info("uaosv != osv, uaosv:{},osv:{},slot:{},ua:{}", uaosv, osv, request.getImp().get(0).getTagid(), request.getDevice().getUa());
                return true;
            }

        } catch (Exception e) {
            log.error("checkUaOsv error:{}", e.getMessage(), e);
        } finally {
            if (obj != null) {
                // 将对象返回到对象池中
                uaPool.returnObject(obj);
            }
        }
        return false;

    }

    /**
     * 过滤请求系统类型与广告位设定类型不一致的问题。
     *
     * @param request BidRequest
     * @return Boolean
     */
//    public Boolean modelFiltration(BidRequest request) {
//        for (Imp imp : request.getImp()) {
//            Set<Slot> slots = slotIndex.getSlotListBySlotId(imp.getTagid());
//            for (Slot slot : slots) {
//                if (slot.getAppType() == 1 && request.getDevice().getOs().equals(OsTypeEnum.ANDROID)) {
//                    templog.info("正常机型匹配通过");
//                    return false;
//                } else if (slot.getAppType() == 2 && request.getDevice().getOs().equals(OsTypeEnum.IOS)) {
//                    templog.info("正常机型匹配通过");
//                    return false;
//                } else {
//                    // 还有 鸿蒙 其他 等类型，因请求需求只android 和 ios 所以上处暂时只处理此两种类型做处理。
//                }
//            }
//        }
//        templog.info("异常机型匹配通过");
//        return true;
//    }
}
