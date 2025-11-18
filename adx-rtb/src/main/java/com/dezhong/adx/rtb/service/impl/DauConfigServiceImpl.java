package com.dezhong.adx.rtb.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.index.DspDauConfig;
import com.dezhong.adx.rtb.bean.index.DspDauProportionConfig;
import com.dezhong.adx.rtb.bean.index.UniformPutDauConfig;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.dao.mapper.DauConfigMapper;
import com.dezhong.adx.rtb.service.DauConfigService;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author by wenfang.shen on 2022/12/7
 */
@Slf4j
@Service
public class DauConfigServiceImpl implements DauConfigService {

    @Resource
    private DauConfigMapper dauConfigMapper;
    @Resource
    private StringRedisTemplate redis;

    private static final List<BigDecimal> DAU_HOUR_SCALE = Arrays.asList(new BigDecimal("0.03"), new BigDecimal("0.026"),
            new BigDecimal("0.022"), new BigDecimal("0.021"), new BigDecimal("0.016"), new BigDecimal("0.012"),
            new BigDecimal("0.012"), new BigDecimal("0.046"), new BigDecimal("0.058"), new BigDecimal("0.067"),
            new BigDecimal("0.07"), new BigDecimal("0.05"), new BigDecimal("0.05"), new BigDecimal("0.05"),
            new BigDecimal("0.05"), new BigDecimal("0.05"), new BigDecimal("0.05"), new BigDecimal("0.05"),
            new BigDecimal("0.048"), new BigDecimal("0.048"), new BigDecimal("0.054"), new BigDecimal("0.0456"),
            new BigDecimal("0.0396"), new BigDecimal("0.0348"));


    @Override
    public String calcHashKey(String userId) {
        return bucketPrefix() + StringUtil.hashModulo(userId, SystemConstants.DAU_USER_BUCKET);
    }

    @Override
    public String bucketPrefix() {
        return RedisConstants.DAU_DSP_USER + LocalDate.now().getDayOfMonth() + ":";
    }

    @Override
    public void calcProportionDau() {
        //思路1：查询所有adu 是否拥有一些adu有区分共享百分比。
        //思路2：取出有空想百分比的adu，然后计算出彼此总数，包括剩余没有共享百分比的id计算出除了共享比例后的总数，还剩余的总数给未共享的id
        List<DspDauProportionConfig> dauProportionConfigs = dauConfigMapper.selectDauProportionConfig();
        if (CollectionUtil.isEmpty(dauProportionConfigs)){
            return;
        }
        for (DspDauProportionConfig dauProportionConfig : dauProportionConfigs){
            //删除当前小时以及之后小时的DAU,重新计算小时DAU
            String hourDauKey;
            if (dauProportionConfig.getDauProportionSet() == 1){
                hourDauKey = RedisConstants.DAU_PROPORTION_HOUR_NUM + dauProportionConfig.getDauId() + dauProportionConfig.getDspSlotId();
            }else {
                hourDauKey = RedisConstants.DAU_PROPORTION_HOUR_TOTAL + dauProportionConfig.getDauId();
            }
            if (Boolean.TRUE.equals(redis.hasKey(hourDauKey))) {
                redis.delete(hourDauKey);
            }
            BigDecimal sum = new BigDecimal(0);
            Map<String, String> hashVal = new HashMap<>();
            for (int hour = 0; hour < 24; hour++) {
                BigDecimal num = new BigDecimal(0);
                BigDecimal dauProportionNum = new BigDecimal(dauProportionConfig.getDauProportionNum());
                BigDecimal total = dauProportionNum.multiply(DAU_HOUR_SCALE.get(hour)).setScale(0, RoundingMode.HALF_DOWN);
                for (int minute = 1; minute <= 60; minute++) {
                    BigDecimal current = total.multiply(new BigDecimal(minute)).divide(new BigDecimal(60), 0, RoundingMode.HALF_DOWN);
                    sum = sum.add(current.subtract(num));
                    num = current;
                    hashVal.put(hour + "_" + (minute - 1), sum.toString());
                }
            }
            redis.opsForHash().putAll(hourDauKey, hashVal);
        }
    }

    /**
     * 计算小时Dau
     */
    @Override
    public void calcHourDau() {
        // 查询
        List<UniformPutDauConfig> uniformPutDauConfigList = selectUniformPut(0);
        if (CollectionUtil.isEmpty(uniformPutDauConfigList)) {
            return;
        }

        for (UniformPutDauConfig dauConfig : uniformPutDauConfigList) {
            //删除当前小时以及之后小时的DAU,重新计算小时DAU
            String hourDauKey = RedisConstants.DAU_HOUR_TOTAL + dauConfig.getDauId();
            if (Boolean.TRUE.equals(redis.hasKey(hourDauKey))) {
                redis.delete(hourDauKey);
            }

            BigDecimal sum = new BigDecimal(0);
            Map<String, String> hashVal = new HashMap<>();
            for (int hour = 0; hour < 24; hour++) {
                BigDecimal num = new BigDecimal(0);
                BigDecimal dauSum = new BigDecimal(dauConfig.getDauNum());
                BigDecimal  total = dauSum.multiply(DAU_HOUR_SCALE.get(hour)).setScale(0, RoundingMode.HALF_DOWN);
                for (int minute = 1; minute <= 60; minute++) {
                    BigDecimal current = total.multiply(new BigDecimal(minute)).divide(new BigDecimal(60), 0, RoundingMode.HALF_DOWN);
                    sum = sum.add(current.subtract(num));
                    num = current;
                    hashVal.put(hour + "_" + (minute - 1), sum.toString());
                }
            }
            redis.opsForHash().putAll(hourDauKey, hashVal);
        }
    }

    @Override
    public List<DspDauConfig> selectDauConfig() {
        return dauConfigMapper.selectDauConfig();
    }

    @Override
    public List<UniformPutDauConfig> selectUniformPut(Integer uniformPut) {
        return dauConfigMapper.selectUniformPut(uniformPut);
    }
}
